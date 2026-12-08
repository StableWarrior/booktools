package cp.accont_tools.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cp.accont_tools.entity.Company;
import cp.accont_tools.repo.CompanyRepository;
import cp.accont_tools.sber.SberReaders;
import cp.accont_tools.service.KlsService;
import cp.accont_tools.service.OfdService;

@RestController
@RequestMapping("/rest")
public class TestRest {
	
	@Autowired
	KlsService klsService;
	@Autowired
	OfdService ofdService;
	@Autowired
	SberReaders sberReaders;
	@Autowired
	CompanyRepository companyRepository;
	
	@GetMapping("/comp")
	public List<Company> getCompanyes(){
		//return sberReaders.getReadedCompanies("rbank.xlsx");
		return companyRepository.findAll();
	}	

}
