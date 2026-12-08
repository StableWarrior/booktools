package cp.accont_tools.repo;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import cp.accont_tools.entity.Doc;
import cp.accont_tools.entity.Realization;
import jakarta.transaction.Transactional;



@Repository
public interface RealizationsRepository extends JpaRepository<Realization, Integer>{
	
	@Modifying
	void updateCompanyId();
	@Modifying
	@Transactional
	void updateById(Integer carrierId, Integer realId);
	
	List<Realization> findByRtype(Integer rtype);
	List<Realization> findByDoc(Doc doc);
	List<Realization> findByDocRtype(Doc doc, Integer rtype);
	List<Realization> findNoEmpty();
	List<Realization> findByPeriod(Date first, Date last);
	@Query("SELECT r FROM Realization r JOIN r.docid d WHERE r.cash_sum+r.bank_summ>0.00 AND d.period IN :periods")
	List<Realization> findByPeriodIn(@Param("periods") List<String> periods);
	
	
}
