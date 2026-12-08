package cp.accont_tools.controllers;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import cp.accont_tools.entity.Company;
import cp.accont_tools.entity.Doc;
import cp.accont_tools.entity.Kls;
import cp.accont_tools.entity.RealInput;
import cp.accont_tools.entity.Realization;
import cp.accont_tools.handlers.RealReader;
import cp.accont_tools.handlers.RealWriter;
import cp.accont_tools.service.CompanyService;
import cp.accont_tools.service.DfiftyMath;
import cp.accont_tools.service.DocService;
import cp.accont_tools.service.KlsService;
import cp.accont_tools.service.RealizationService;
import cp.accont_tools.utils.Give;



@Controller
public class UploadController {

	private Doc doc;
	private Date first;
	private Date last;
	private Date month;
	
	@Autowired
	RealizationService realService;
	@Autowired
	CompanyService compService;
	@Autowired
	KlsService klsService;
	@Autowired
	DocService docService;
	@Autowired
	Give give;
	@Autowired
	DfiftyMath dfiftyMath;
	
	
	@GetMapping("/upload")
	public String upload(Model m) {
		m.addAttribute("docs", docService.allDocDesc());
		//System.out.println(docService.allDocDesc().size());
		return "upload";
	}

	@PostMapping("/upfile")
	public String upFile(@RequestParam("file") MultipartFile file,
			Model m) throws IOException {
			byte[] bytes = file.getBytes();
			Path path = Paths.get("d50.xlsx");
			Files.write(path, bytes);
			String normal = path.normalize().toString();			
			
			List<Kls> cards = klsService.getByIdent("REPORT");			
			doc = new Doc();
			Map<String, Date> dates = give.getPeriodSheet(normal, 0, 1, 2);
			first = dates.get("first");
			last = dates.get("last");
			
			// Если разница больше месяца, берём даты из месяца last
			if (last.getTime() - first.getTime() > 31L * 24 * 60 * 60 * 1000) {
				Calendar cal = Calendar.getInstance();
				cal.setTime(last);
				cal.set(Calendar.DAY_OF_MONTH, 1);
				first = cal.getTime();
				cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
				last = cal.getTime();
			}
			
			if(month==null) {
				month = new Date();
			}else {
				month = last;
			}			
			
			doc.setDocdate(new Date());
			doc.setDescr(give.strDate(first)+"-"+give.strDate(last));
			//System.out.println("period "+first+" "+last);
			doc.setActdate(first);
			doc.setLastdate(last);
			doc.setPeriod(give.getDateTime(last, 4));
			doc = docService.saveDoc(doc);
			
			cards.forEach(card->{
				saveData(normal, card, doc);
			});						
			
			m.addAttribute("docs", docService.allDocDesc());
			m.addAttribute("message", "Успешно!");			
		
		return "upload";		
	}
	

	private List<Company> saveData(String normal, Kls card,  Doc doc) {
		
		RealReader reader = new RealReader();
		List<Company> companies = new ArrayList<Company>();
		
		List<RealInput> inputList = reader.readReal(normal, card.getIntvalue(), card.getIntvalue1());
		List<RealInput> totals =  dfiftyMath.totalReal(inputList);
		List<Realization> reals = dfiftyMath.realList(totals, card.getIntvalue(), doc);
		
		
		
		Map<String, Long> cmpMap = reals.stream()
				.collect(Collectors.groupingBy(Realization::getCarrier, Collectors.counting()));

		for(Map.Entry<String, Long> entry : cmpMap.entrySet()) {
			companies.add(new Company(entry.getKey()));
		}
		
		List<Company> newComps=compService.addNewCompanies(companies);
		realService.saveRealization(reals);
		//System.out.println("reals "+reals.size());
		
		return newComps;

	}
	

	
	
	@GetMapping("/reports")
	public String createReport(@RequestParam(value="docid",required=false) Integer docid, Model m) {
		
		List<Kls> reports = klsService.getByIdent("REPORT");
		RealWriter writer = new RealWriter();
		m.addAttribute("replist", reports);
		//System.out.println(reports.size());
		
		reports.forEach(r->{			
			List<Realization> dlist= realService.getByDocRtype(realService.getDocById(docid), r.getIntvalue());
			writer.outFile(dlist, r.getName());
			System.out.println(r.getName()+" "+r.getIntvalue()+" "+dlist.size());			
		});
				
		return "reports";
	}	
	
	
	public void saveRent() {
		
	}


}
