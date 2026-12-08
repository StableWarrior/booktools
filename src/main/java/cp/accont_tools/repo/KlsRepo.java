package cp.accont_tools.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cp.accont_tools.entity.Kls;

@Repository
public interface KlsRepo extends JpaRepository<Kls, Integer>{
	
	List<Kls> findByIdent(String ident);
	List<Kls> findByIntvalue(Integer intvalue, String ident);
	Kls findByValue(String value, String ident);
	List<Kls> findByIntvalueGroup(String ident);
	List<Kls> findByidentSort(String ident);

}
