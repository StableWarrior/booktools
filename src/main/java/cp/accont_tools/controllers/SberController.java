package cp.accont_tools.controllers;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import cp.accont_tools.entity.Doccontent;
import cp.accont_tools.repo.CompanyRepository;
import cp.accont_tools.repo.SberturnRepository;
import cp.accont_tools.sber.SberReaders;
import cp.accont_tools.sber.SberWriter;
import cp.accont_tools.service.CompanyService;
import cp.accont_tools.service.SbturnService;
import cp.accont_tools.utils.Give;

@Controller
@RequestMapping("/sber")
public class SberController {
	
	@Autowired
	SberReaders sberReaders;	
	@Autowired
	CompanyRepository companyRepository;
	@Autowired
	CompanyService companyService;
	@Autowired
	SberturnRepository sberturnRepository;
	@Autowired
	SbturnService sbturnService;
	@Autowired
	SberWriter writer;
	@Autowired
	Give give;
	
	private Date month;	
	private Date first;
	private Date last;
	//private YearMonth ym;
	
	
	@GetMapping
	public String sberHome(Model m){
		if(month==null ) 
			month = new Date();	
		
		m.addAttribute("month", give.getDateTime(month, 4));
		m.addAttribute("sbturn", sberturnRepository.findByPeriod(first, last));
		m.addAttribute("totals", sbturnService.getSberTotals(first, last));
		return "sber";
	}

	@GetMapping("/extract")
	public ResponseEntity<Resource> excelFile() throws IOException {
		if(month==null) 
			month = new Date();		
		
		String backname="sbtreport.xlsx";
		
		writer.writeSberFile(sberturnRepository.findByPeriod(first, last),
				sbturnService.getSberTotals(first, last), backname);
		
		String name = give.getDateTime(month, 5)+"_transfer.xlsx";
		
		File file = new File(backname);
		Path path = Paths.get(file.getAbsolutePath());
		ByteArrayResource resource = new ByteArrayResource(Files.readAllBytes(path));
		
		return ResponseEntity.ok().headers(this.headers(name)).contentLength(file.length())
				.contentType(MediaType.parseMediaType("application/octet-strim")).body(resource);
		
	}
	
	private HttpHeaders headers(String name) {
		HttpHeaders header = new HttpHeaders();
		header.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + name);
		header.add("Cache-Control", "no-cache, no-store," + " must-revalidate");
		header.add("Pragma", "no-cache");
		header.add("Expires", "0");

		return header;
	}	

	@GetMapping("/period")
	public String changeMonth(@RequestParam("cmonth") String cmonth){		
		changeDate(cmonth);		
		return "redirect:/sber";		
	}
	
	@PostMapping("/upload")
	public String upload(@RequestParam("file") MultipartFile file, Model m) throws IOException {
		byte[] bytes = file.getBytes();
		Path path = Paths.get("rbank.xlsx");
		Files.write(path, bytes);
		String normpath = path.normalize().toString();
		
		List<Doccontent> docList = sberReaders.getTran(normpath);
		Map<String, Date> map = give.getPeriodSheet(normpath, 2, 2, 6);		
		first = map.get("first");
		last = map.get("last");
		month = last;
		
		companyService.checkNewCompanies(sberReaders.getReadedCompanies(normpath));
		
		if(!sberturnRepository.findByPeriod(first, last).isEmpty()) {
			sberturnRepository.deleteAll(sberturnRepository.findByPeriod(first, last));			
		}
		
		sberturnRepository.saveAll(sbturnService.getSberTurn(docList, first, last));
		
		return "redirect:/sber";
	}
	
	
	public void changeDate(String strMonth) {
		try {
			Map<String, Object> dates = give.dateHelper(strMonth);
			month=(Date) dates.get("month");
			first = (Date) dates.get("first");
			last = (Date) dates.get("last");
			System.out.println("last "+last);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
