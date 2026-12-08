package cp.accont_tools.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import cp.accont_tools.entity.Company;
import cp.accont_tools.entity.Doccontent;
import cp.accont_tools.entity.Kls;
import cp.accont_tools.repo.CompanyRepository;
import cp.accont_tools.service.CompanyService;
import cp.accont_tools.service.DoccontentService;
import cp.accont_tools.service.KlsService;
import cp.accont_tools.service.RealizationService;

@Controller
public class DataController {
	@Autowired
	CompanyRepository companyRepository;
	@Autowired
	CompanyService companyService;
	@Autowired
	RealizationService realService;
	@Autowired
	DoccontentService doccontentService;
	@Autowired
	KlsService klsService;

	@GetMapping("/comp")
	public String companies(Model m) {
		m.addAttribute("companies", companyService.getCompanies());
		return "companies";
	}

	@GetMapping("/comp-new")
	public String newComp(Model m) {
		Company company = new Company();
		m.addAttribute("company", company);
		return "company";
	}

	@GetMapping("/comp-debug")
	public String debugCompany(Model m) {
		m.addAttribute("lcomps", companyRepository.findByLoga());
		m.addAttribute("ncomps", companyRepository.findByNotLoga());
		return "comp-debug";
	}

	@GetMapping("/comp-edit")
	public String compEdit(@RequestParam("compId") Integer id, Model m) {
		Company comp = companyService.compById(id);
		m.addAttribute("company", comp);
		System.out.println(comp.getShortname());
		return "company";
	}

	@PostMapping("/comp-save")
	public String saveComp(@ModelAttribute("company") Company company) {
		System.out.println(company.getId());
		try {
			companyService.saveComp(company);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		return "company";
	}

	@GetMapping("/comp-delet")
	public String compDelet(@RequestParam("compId") Integer id, @RequestParam("var") Integer var) {
		System.out.println("id=" + id + " var " + var);
		try {
			companyRepository.delete(companyRepository.findById(id).orElseThrow());
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
		if (var == 0) {
			return "redirect:comp";
		} else {
			return "redirect:/comp-debug";
		}
	}

	@GetMapping("/rent")
	public String rent(Model m) {
		m.addAttribute("rents", realService.getRealization());
		return "rent";
	}

	@GetMapping("/income")
	public String startPage() {
		return "index";
	}

	@GetMapping("trasp-all")
	public String transpAll(Model m) {
		m.addAttribute("transports", doccontentService.getAll());
		return "transports";
	}

	@GetMapping("/transp-new")
	public String transport(Model m) {
		Doccontent transport = new Doccontent();
		m.addAttribute("companies", companyService.getCompanies());
		m.addAttribute("transport", transport);
		return "transport";
	}

	@PostMapping("/transp-save")
	public String transpSave(@ModelAttribute("transport") Doccontent transport) {
		try {
			doccontentService.saveContent(transport);
			System.out.println(transport.getDescr());
		} catch (Exception ex) {
			System.out.println(ex.getMessage());
		}
		return "redirect:/trasp-all";
	}

	@GetMapping("/transp-edit")
	public String editTransport(@RequestParam("transpId") Integer id, Model m) {
		m.addAttribute("transport", doccontentService.getById(id));
		m.addAttribute("companies", companyService.getCompanies());
		return "transport";
	}

	@GetMapping("/transp-delete")
	public String delTransp(@RequestParam("transpId") Integer id) {
		System.out.println(id);
		return "redirect:/trasp-all";
	}

	@GetMapping("/percents")
	public String getPercents(Model m) {
		List<Kls> list = klsService.getByIdent("PERCENT");
		m.addAttribute("percents", list);
		return "percents";
	}

	@GetMapping("/percent-edit")
	public String persedit(@RequestParam("persid") Integer persid, Model m) {
		Kls perc = klsService.getById(persid);
		m.addAttribute("perc", perc);
		// System.out.println(persid);
		return "percent";
	}

	@PostMapping("/save-percent")
	public String savePercent(@ModelAttribute("perc") Kls perc) {
		System.out.println(perc.getName());
		klsService.saveKls(perc);
		return "redirect:/percents";
	}

}
