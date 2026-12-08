package cp.accont_tools.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cp.accont_tools.repo.KlsRepo;
import jakarta.transaction.Transactional;
import cp.accont_tools.entity.Kls;

@Service
public class KlsService {
	
	@Autowired
	KlsRepo klsRepo;
	
	public Kls getById(Integer id) {
		return klsRepo.getReferenceById(id);
	}
	
	public List<Kls> getByIdent(String ident){
		return klsRepo.findByidentSort(ident);
		
	}
	
	public List<Kls> getByIntvalue(Integer intvalue, String ident){
		return klsRepo.findByIntvalue(intvalue, ident);
	}
	

	
	public Kls getByValue(String value) {		
		
		return klsRepo.findByValue(value, "PERCENT");
	}
	
	
	public Double getPercent(String value) {
		return klsRepo.findByValue(value, "PERCENT").getProcent();
	}
	
	
	@Transactional
	public Kls saveKls(Kls kls) {
		System.out.println(kls.getName()+" "+kls.getProcent());
		klsRepo.save(kls);
		return kls;
	}

}
