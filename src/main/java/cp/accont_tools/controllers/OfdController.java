package cp.accont_tools.controllers;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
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
import cp.accont_tools.entity.InputDoc;
import cp.accont_tools.entity.Ofdmod;
import cp.accont_tools.entity.OfdmodT;
import cp.accont_tools.entity.Ofdturn;
import cp.accont_tools.ofd.DocSelector;
import cp.accont_tools.ofd.GroupDocs;
import cp.accont_tools.ofd.OfdIntegra;
import cp.accont_tools.ofd.OutFile;
import cp.accont_tools.repo.KlsRepo;
import cp.accont_tools.repo.OfdRepository;
import cp.accont_tools.repo.OfdturnRepository;
import cp.accont_tools.service.OfdService;
import cp.accont_tools.utils.CheckSourceFile;
import cp.accont_tools.utils.Give;

@Controller
@RequestMapping("/ofd")
public class OfdController {

	@Autowired
	OfdService ofdService;
	@Autowired
	KlsRepo klsRepo;
	@Autowired
	OfdturnRepository ofdturnRepository;
	@Autowired
	OfdRepository ofdRepository;
	@Autowired
	OfdIntegra ofdIntegra;

	Give give = new Give();
	// private Month month;
	private YearMonth ym;
	private Date first;
	private Date last;

	@GetMapping()
	public String ofd(Model m) {

		if (last == null || first == null) {
			ym = YearMonth.from(LocalDate.now());
			first = asDate(ym.atDay(1));
			last = asDate(ym.atEndOfMonth());
		}

		System.out.println(first + "--" + last);
		Ofdmod mod = ofdService.getDayTotals(first, last);
		OfdmodT modt = ofdService.getMonthTotals(first, last);
		m.addAttribute("period", "Период: " + give.getDateTime(last, 5));
		m.addAttribute("dates", ofdService.getTranByPeriod(first, last));
		m.addAttribute("totals1", ofdturnRepository.findPlatformByPeriod(first, last, 1));
		m.addAttribute("totals2", ofdturnRepository.findPlatformByPeriod(first, last, 2));
		m.addAttribute("mod", mod);
		m.addAttribute("modt", modt);
		m.addAttribute("firstDate", first);
		m.addAttribute("lastDate", last);
		return "ofd";
	}

	@GetMapping("/from-api")
	public String getFromApi(@RequestParam String from, @RequestParam String to) throws IOException {
		try {
			System.out.println(from + " " + to);
			ofdIntegra.getToken();
			List<InputDoc> fromApi = ofdIntegra.getReceipts(from, to);
			System.out.println(fromApi.size());
			fromApi.forEach(f -> {
				System.out.println(f.getStrDate() + " " + f.getCdate()+" "+f.getMerchand());
			});
			 ofdService.saveInput(fromApi, 0);
		} catch (Exception ex) {
			System.out.println(ex.getMessage());
		}

		return "redirect:/ofd";
	}

	@PostMapping("/upofd")
	public String uploadOfd(@RequestParam("file") MultipartFile file, Model m) throws IOException {
		String fileName = file.getOriginalFilename();
		byte[] bytes = file.getBytes();
		Path path = Paths.get("ofd.xlsx");
		Files.write(path, bytes);
		String normpath = path.normalize().toString();

		int var = new CheckSourceFile().check(fileName);
		List<InputDoc> forSave = new DocSelector().selectVariant(normpath, var);
		ofdService.saveInput(forSave, var);
		m.addAttribute("message", "success");
		return "redirect:/ofd";
	}

	@GetMapping("/ecototal")
	public String ecoReport(@RequestParam("month") String strmonth) {
		if (strmonth != "") {
			ym = YearMonth.parse(strmonth);
		} else {
			ym = YearMonth.from(LocalDate.now());
		}
		first = asDate(ym.atDay(1));
		last = asDate(ym.atEndOfMonth());
		System.out.println(first + " " + last);

		List<InputDoc> plist = ofdService.getAllByPeriod(first, last);
		ofdService.createTotalPreport(plist, klsRepo.findByIdent("OFDAP"), last);

		return "redirect:/ofd";
	}

	@GetMapping("/delday")
	public String delDay(@RequestParam("dayid") Integer id, @RequestParam("tdate") String strdate,
			@RequestParam("var") Integer var) throws ParseException {
		System.out.println(id + " " + var + " " + strdate);
		Date tdate = give.convertToDate(strdate, 2);

		Ofdturn forDelet = ofdturnRepository.findByIdOne(id);
		if (var == 1) {
			forDelet.setOfd(0.0);
		} else if (var == 2) {
			forDelet.setAstral(0.0);
		}
		ofdturnRepository.save(forDelet);
		ofdRepository.deleteAll(ofdRepository.findByDate(tdate));

		return "redirect:/ofd";
	}

	@GetMapping("/downofd")
	public ResponseEntity<Resource> downOfd(@RequestParam("name") String name, @RequestParam("var") int var,
			@RequestParam("tdate") String tdate) throws IOException, ParseException {
		System.out.println(name + var + tdate);
		List<InputDoc> inputList = new ArrayList<InputDoc>();
		GroupDocs group = new GroupDocs();
		OutFile out = new OutFile();
		Give give = new Give();

		Date cdate = give.convertToDate(tdate, 2);
		if (var == 0) {
			inputList = ofdService.getFermByDate(cdate);
		} else if (var == 1) {
			inputList = ofdService.getAstralByDate(cdate);
		}
		System.out.println("size " + inputList.size());

		out.createFile(group.groupIndoc(inputList), name);

		File file = new File(name);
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

	public static Date asDate(LocalDate localDate) {
		return Date.from(localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
	}

}
