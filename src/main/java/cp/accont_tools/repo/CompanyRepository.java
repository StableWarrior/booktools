package cp.accont_tools.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import cp.accont_tools.entity.Company;
import jakarta.transaction.Transactional;


public interface CompanyRepository extends JpaRepository<Company, Integer>{
	
	List<Company> findByShortname(String shortname);
	Company findSincleByShortname(String shortname);
	List<Company> findByLoga();
	List<Company> findByLogb();
	List<Company> findByNotLoga();
	
	@Modifying
	@Transactional
	void updateAccount(Integer id, String account);
}
