package cp.accont_tools.controllers;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import cp.accont_tools.entity.Company;
import cp.accont_tools.entity.Realization;
import cp.accont_tools.entity.RentReport;
import cp.accont_tools.entity.RentReportTotals;
import cp.accont_tools.handlers.DocCreator;
import cp.accont_tools.repo.RealizationsRepository;
import cp.accont_tools.service.CompanyService;
import cp.accont_tools.service.DocService;
import cp.accont_tools.service.RealizationService;
import cp.accont_tools.utils.Give;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class DocController {

	@Autowired
	RealizationService realzService;
	@Autowired
	DocService docService;
	@Autowired
	RealizationsRepository realizationRepo;
	@Autowired
	CompanyService companyService;

	Give give = new Give();
	Date first;
	Date last;

	List<Realization> reallist;
	List<Company> carriers;
	List<String> months;
	List<RentReport> rent;
	List<RentReportTotals> ptotals;

	@GetMapping("/dcontent")
	public String getDocContent(@RequestParam(value = "docid", required = false) Integer docid, Model m) {
		// System.out.println("id "+docid);
		m.addAttribute("rents", realzService.getByDoc(realzService.getDocById(docid)));
		return "doc-report";
	}

	@GetMapping("/deldoc")
	public String delDoc(@RequestParam("docid") Integer docid, Model m) {

		realzService.delRealByDoc(realzService.getByDoc(docService.getDocById(docid)));
		docService.delDocById(docid);
		m.addAttribute("docs", docService.allDocDesc());
		return "upload";
	}

	@GetMapping("report-rent")
	public String reportRent() {
		return "report-rent";
	}

	@GetMapping("/rent-period")
	public String rentByPeriod(@RequestParam String from, @RequestParam String to, Model m) {
		System.out.println("=== rentByPeriod called: from=" + from + " to=" + to);
		List<String> periods;
		if (to == null || to.isEmpty()) {
			periods = List.of(from);
		} else {
			YearMonth start = YearMonth.parse(from);
			YearMonth end = YearMonth.parse(to);
			periods = new ArrayList<>();
			for (YearMonth ym = start; !ym.isAfter(end); ym = ym.plusMonths(1)) {
				periods.add(ym.toString());
			}
		}

		reallist = realizationRepo.findByPeriodIn(periods);
		System.out.println("Periods: " + periods + " | Count: " + reallist.size());
		carriers = new ArrayList<Company>();
		months = new ArrayList<String>();
		rent = new ArrayList<RentReport>();
		ptotals = new ArrayList<RentReportTotals>();
		
		List<Realization> forDebug = reallist.stream()
				.filter(n->n.getCarrierid()==null)
				.collect(Collectors.toList());
		if(forDebug.size()>0) {			
			Map<String, List<Realization>> grouped = forDebug.stream()
					.collect(Collectors.groupingBy(Realization::getCarrier));
			for(Map.Entry<String, List<Realization>> ent :grouped.entrySet() ) {
				
				ent.getValue().forEach(e->{
					Company c = new Company();
					System.out.println(e.getCarrier()+" "+e.getId());
					c.setFullname(e.getCarrier());
					c.setShortname(e.getCarrier().toLowerCase());
					c.setLogb(true);
					Company adcomp = companyService.saveComp(c);
					realizationRepo.updateById(adcomp.getId(), e.getId());
					System.out.println(adcomp.getId());					 
				});
			}
		}		
		
		reallist = realizationRepo.findByPeriod(first, last);

		

		Map<String, Map<Company, Double>> grouped = reallist.stream()
				.collect(Collectors.groupingBy(Realization::getMonth,					
					Collectors.groupingBy(Realization::getCarrierid, 
						Collectors.summingDouble(Realization::getCprent))));

		for (Map.Entry<String, Map<Company, Double>> grmonth : grouped.entrySet()) {
			months.add(grmonth.getKey());			
			Map<Company, Double> grByComp = grmonth.getValue();
			for (Map.Entry<Company, Double> byCarrier : grByComp.entrySet()) {
				rent.add(new RentReport(byCarrier.getKey(), grmonth.getKey(), byCarrier.getValue(), 0.00));				
			}
		}

		Map<Company, List<RentReport>> grComp = rent.stream().collect(Collectors.groupingBy(RentReport::getCarrier));
		for (Entry<Company, List<RentReport>> cargroup : grComp.entrySet()) {
			carriers.add(cargroup.getKey());
		}
		
		Map<String, Double> totalByPeriod = rent.stream()
				.collect(Collectors.groupingBy(RentReport::getMonth,
						Collectors.summingDouble(RentReport::getCprent)));		
		
		for(Entry<String, Double> totals : totalByPeriod.entrySet()) {
			ptotals.add(new RentReportTotals(totals.getKey(), totals.getValue()));
		}

		months = months.stream().sorted().collect(Collectors.toList());
		ptotals.sort(Comparator.comparing(RentReportTotals::getPeriod));


		m.addAttribute("carriers", carriers);
		m.addAttribute("months", months);
		m.addAttribute("rent", rent);
		m.addAttribute("ptotals", ptotals);
		
		return "report-rent";
	}
	
	@GetMapping("/rent-chart")
	public void renderRealizationChart(HttpServletResponse response) {
		List<Realization> realizations = realizationRepo.findByPeriod(first, last);
		ptotals = new ArrayList<RentReportTotals>();
		Map<String, Double> grouped = realizations.stream()
				.collect(Collectors.groupingBy(Realization::getMonth, Collectors.summingDouble(Realization::getCprent)));
		for(Entry<String, Double> totals : grouped.entrySet()) {
			ptotals.add(new RentReportTotals(totals.getKey(), totals.getValue()));
		}
		
		try {
			ptotals.sort(Comparator.comparing(RentReportTotals::getPeriod));
			byte[] imageDytes = docService.rentChart(ptotals);
			response.setContentType("image/png");
			response.getOutputStream().write(imageDytes);
			
		}catch (Exception e) {
			throw new RuntimeException();
		}		
	}


	@GetMapping("/incdoc")
	public ResponseEntity<Resource> downFile(@RequestParam("rentid") Integer id) throws IOException {
		Realization realz = realzService.realizationById(id);
		String name = new DocCreator().cashInvoice(realz);
		File file = new File(name);
		Path path = Paths.get(file.getAbsolutePath());
		System.out.println(path);
		ByteArrayResource resource = new ByteArrayResource(Files.readAllBytes(path));

		return ResponseEntity.ok().headers(this.headers(name)).contentLength(file.length())
				.contentType(MediaType.parseMediaType("application/octet-stream")).body(resource);

	}

	private HttpHeaders headers(String name) {

		HttpHeaders header = new HttpHeaders();
		header.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + name);
		header.add("Cache-Control", "no-cache, no-store," + " must-revalidate");
		header.add("Pragma", "no-cache");
		header.add("Expires", "0");
		return header;

	}

}
