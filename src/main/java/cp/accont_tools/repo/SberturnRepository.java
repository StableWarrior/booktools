package cp.accont_tools.repo;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cp.accont_tools.entity.Sberturn;

@Repository
public interface SberturnRepository extends JpaRepository<Sberturn, Integer>{

	List<Sberturn> findByPeriod(Date first, Date last);
	
}
