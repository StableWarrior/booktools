package cp.accont_tools.controllers;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import cp.accont_tools.entity.Company;
import cp.accont_tools.repo.CompanyRepository;
import cp.accont_tools.repo.KlsRepo;
import cp.accont_tools.sber.SberReaders;
import cp.accont_tools.service.CompanyService;
import cp.accont_tools.service.KlsService;
import cp.accont_tools.service.OfdService;
import cp.accont_tools.service.RoleService;
import cp.accont_tools.service.SbturnService;
import cp.accont_tools.service.UserServiceImpl;
import cp.accont_tools.utils.Give;

@Controller
@RequestMapping("/test")
public class TestController {
	
	@Autowired
	KlsService klsService;
	@Autowired
	OfdService ofdService;
	@Autowired
	SberReaders sberReaders;
	@Autowired
	CompanyRepository companyRepository;
	@Autowired
	CompanyService companyService;
	@Autowired
	KlsRepo klsRepo;
	@Autowired
	SbturnService sbturnService;
	@Autowired
	UserServiceImpl userService;
	@Autowired
	RoleService roleService;
	@Autowired
	Give give;
	
	
	@GetMapping
	public String test() {
		return "test";
	}
	
	
	@GetMapping("/new")
	public String newComps() {
		List<Company> clist = sberReaders.getReadedCompanies("rbank.xlsx");
		companyService.addNewCompanies(clist);
		//System.out.println("clist size "+clist.size());
		return "test";
	}

	
	@GetMapping("/comp")
	public String updateAccounts(){
		List<Company> companies = companyRepository.findByLoga();
		List<Company> comps =sberReaders.getReadedCompanies("rbank.xlsx");
		//companyRepository.updateAccount(60, "12345678945");
		companies.forEach(c->{		
			String sname = c.getShortname().toLowerCase();
			//System.out.println(sname);
			comps.forEach(n->{
				String nname = n.getFullname().toLowerCase();
				if(nname.contains(sname)) {
					System.out.println(nname);
					Integer id = c.getId();
					String account = n.getAccount();
					companyRepository.updateAccount(id, account);
				}				
			});
		});
		
		return "test";
	}
	
	
	@GetMapping("/table")
	public String tableTest(Model m) {
		m.addAttribute("users", userService.getAll());
		return "test-table";
	}
	
	@GetMapping("/period")
	public String testPeriod() {
		Map<String, Date> dates = give.getPeriodSheet("d50.xlsx", 0, 1, 2);
		System.out.println("dates "+dates);
		return "test";
	}


}
