package cp.accont_tools.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cp.accont_tools.entity.Company;
import cp.accont_tools.entity.Doc;
import cp.accont_tools.entity.Realization;
import cp.accont_tools.repo.CompanyRepository;
import cp.accont_tools.repo.DocRepository;
import cp.accont_tools.repo.RealizationsRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class RealizationService {
	
	@Autowired
	RealizationsRepository realizationRepo;
	@Autowired
	DocRepository docRepository;
	@Autowired
	CompanyRepository companyRepository;
	@Autowired
	CompanyService companyService;

	public List<Realization> getRealization(){
		//return realizationRepo.findAll();
		return realizationRepo.findNoEmpty();
	}
	
	public List<Realization> getByType(Integer type){
		return realizationRepo.findByRtype(type);
	}
	
	public Doc getDocById(Integer id) {
		return docRepository.getReferenceById(id);
	}
	
	public List<Realization> getByDoc(Doc doc){
		return realizationRepo.findByDoc(doc);
	}
	
	public List<Realization> getByDocRtype(Doc doc, Integer rtype){
		return realizationRepo.findByDocRtype(doc, rtype);
	}
	
	public List<Realization> saveRealization(List<Realization> list){		
		List<Company> compList = companyRepository.findByLogb();
		
		compList.forEach(comp->{
			String fname = comp.getFullname();
			list.forEach(l->{
				if(fname.contains(l.getCarrier()))
					l.setCarrierid(comp);
			});
			
			realizationRepo.saveAll(list);
			
		});
			
	return list;
	
	}

	public Realization realizationById(Integer id) {
		Realization r = realizationRepo.findById(id).orElseThrow(()->new EntityNotFoundException("not found"));
		return r;
	}
	
	public void delRealByDoc(List<Realization> list) {
		realizationRepo.deleteAll(list);
	}

}
