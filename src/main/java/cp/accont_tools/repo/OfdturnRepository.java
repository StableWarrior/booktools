package cp.accont_tools.repo;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cp.accont_tools.entity.Ofdturn;

@Repository
public interface OfdturnRepository extends JpaRepository<Ofdturn, Integer>{
	
	List<Ofdturn> findAllTrans();
	List<Ofdturn> findAllTurn();
	List<Ofdturn> findByDate(Date tdate);
	List<Ofdturn> findByDateTurn(Date tdate);
	List<Ofdturn> findByPeriod(Date first, Date last);
	List<Ofdturn> findPlatformByPeriod(Date first, Date last, int platform);
	List<Ofdturn> findTranByPeriod(Date first, Date last);
	
	Ofdturn findByIdOne(int id);
	Ofdturn findByDateOne(Date tdate);

}
