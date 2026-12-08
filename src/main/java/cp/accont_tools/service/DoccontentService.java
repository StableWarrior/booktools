package cp.accont_tools.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cp.accont_tools.entity.Doccontent;
import cp.accont_tools.repo.DoccontentRepository;
import jakarta.transaction.Transactional;

@Service
public class DoccontentService {
	
	@Autowired
	DoccontentRepository contentRepo;
	
	public List<Doccontent> getAll(){
		return contentRepo.findAll();
	}
	
	public Doccontent getById(Integer id) {
		return contentRepo.getReferenceById(id);	}
	
	@Transactional
	public void saveContent(Doccontent content) {
		contentRepo.saveAndFlush(content);
	}

}
