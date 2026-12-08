package cp.accont_tools.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cp.accont_tools.entity.InputDoc;
import java.util.Date;
import java.util.List;

@Repository
public interface OfdRepository extends JpaRepository<InputDoc, Integer>{
	
	List<InputDoc> findByDate(Date cdate);
	List<InputDoc> findFermByDate(Date cdate);
	List<InputDoc> findAstralByDate(Date cdate);
	List<InputDoc> findAllByPeriod(Date fdate, Date ldate);
	List<InputDoc> findFermByPeriod(Date fdate, Date ldate);
	List<InputDoc> findAstralByPeriod(Date fdate, Date ldate);	
}
