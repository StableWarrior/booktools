package cp.accont_tools.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cp.accont_tools.entity.Company;
import cp.accont_tools.entity.Realization;
import cp.accont_tools.repo.CompanyRepository;
import cp.accont_tools.repo.RealizationsRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;


@Service
public class CompanyService {
	
	@Autowired
	CompanyRepository companyRepo;
	@Autowired
	RealizationsRepository realizationRepo;
	
	private Boolean contained; 
	
	public List<Company> getCompanies(){
		return companyRepo.findAll();
	}
	

	@Transactional
	public Company compById(Integer id) {		
		Company c = companyRepo.findById(id).orElseThrow(()->new EntityNotFoundException());
		return c;
	}


	//обработка и добавление контрагентов по трансферам СБЕР
	public void checkNewCompanies(List<Company> readed) {
		List<Company> availab = companyRepo.findByLoga();
		readed.forEach(r->{
			//System.out.println(r.getFullname()+" "+r.getAccount());
			contained = false;
			availab.forEach(a->{
				if(r.getAccount().contains(a.getAccount()))
					contained=true;
			});
			
			if(!contained) {
				r.setLoga(true);
				companyRepo.save(r);
			}
			
			
		});
	}
	
	//Добавление новых компаний при формировании выручки
	@Transactional
	public void companyDebugger(List<Realization>  notAvai) {
		/*
		forDebug.forEach(f->{
			Integer fid = f.getId();
			Company c = new Company();
			System.out.println(forDebug.size()+" "+ fid);
			//System.out.println(c.getId());
			c.setFullname(f.getCarrier());
			c=saveComp(c);
			realizationRepo.updateById(c.getId(), fid);
			
		});
		 */		
	}
	
	//обработка и добавление контрагентов по Д50
	public List<Company> addNewCompanies(List<Company> readed) {
		
	List<Company> newCompanies = new ArrayList<Company>();
	
	List<Company> available = companyRepo.findByLogb();
	
		readed.forEach(r->{
			Company cmp = new Company();
			String fname = r.getFullname().toLowerCase();
			contained = false;
			available.forEach(a->{
				if(a.getShortname()!=null && fname.contains(a.getShortname().toLowerCase())) {
					contained=true;
				}	
			});
			
			if(!contained) {
				System.out.println("----->"+fname+" "+contained);
							
				cmp.setFullname(r.getFullname());
				cmp.setShortname(fname);
				System.out.println(fname);
				cmp.setLogb(true);
				companyRepo.save(cmp);
				newCompanies.add(cmp);
			}	
		});
		System.out.println("new "+newCompanies.size());
		return newCompanies;		
	}
	
	
	@Transactional
	public Company saveComp(Company company) {
		companyRepo.saveAndFlush(company);
		return company;
	}
	

}
