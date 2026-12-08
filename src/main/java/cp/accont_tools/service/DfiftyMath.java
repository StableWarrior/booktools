package cp.accont_tools.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cp.accont_tools.entity.Doc;
import cp.accont_tools.entity.RealInput;
import cp.accont_tools.entity.Realization;

@Service
public class DfiftyMath {
	
	@Autowired
	KlsService klsService;
	
	
	public List<RealInput> totalReal(List<RealInput> list) {
		
		List<RealInput> totals = new ArrayList<>();
		
		Map<String, List<RealInput>> real = list.stream()
				.collect(Collectors.groupingBy(RealInput :: getCarrier));

		for (Map.Entry<String, List<RealInput>> comp : real.entrySet()) {
			RealInput ti = new RealInput();
			ti.setBank_summ(0.00);
			ti.setBank_count(0.00);
			ti.setCash_summ(0.00);
			ti.setCash_count(0.00);
			ti.setCprent(0.00);
			for (RealInput input : comp.getValue()) {
				ti.setCarrier(input.getCarrier());
				ti.setBank_summ(ti.getBank_summ() + input.getBank_summ());
				ti.setBank_count(ti.getBank_count() + input.getBank_count());
				if (input.getCash_count() != null) {
					ti.setCash_count(ti.getCash_count() + input.getCash_count());
					ti.setCash_summ(ti.getCash_summ() + input.getCash_summ());
				}
				ti.setRtype(ti.getRtype());
				//ti.setCprent(ti.getBank_summ());
			}
			totals.add(ti);
		}

		return totals;
	}

	public List<Realization> realList(List<RealInput> list, int card,  Doc doc) {
		
		List<Realization> reals = new ArrayList<>();
		

		for (RealInput ri : list) {
			Realization rz = new Realization();
			rz.setMonth(doc.getPeriod());
			rz.setDocid(doc);
			rz.setCarrier(ri.getCarrier());
			rz.setCash_count(ri.getCash_count());
			rz.setCash_sum(ri.getCash_summ());
			rz.setBank_count(ri.getBank_count());
			rz.setBank_summ(ri.getBank_summ());
			rz.setRtype(card);
			if (card == 0) {
				rz.setCash_cprent(ri.getCash_summ() *  klsService.getPercent("CASH_CPRENT"));//proc.CASH_CPRENT);
				rz.setCash_sbtrent(ri.getCash_summ() * klsService.getPercent("CASH_SBRENT"));//proc.CASH_SBRENT);
				rz.setBank_cprent(ri.getBank_summ() * klsService.getPercent("BANK_CPRENT"));//proc.BANK_CPRENT);
				rz.setBank_sbtrent(ri.getBank_summ() * klsService.getPercent("BANK_SBTRENT"));//proc.BANK_SBTRENT);
				rz.setBank_sbrent(ri.getBank_summ() * klsService.getPercent("BANK_SBRENT"));//proc.BANK_SBRENT);
				rz.setBank_ecvrent(ri.getBank_summ() * klsService.getPercent("BANK_ECVRENT"));//proc.BANK_ECVRENT);
			} else if(card==4) {
				rz.setBank_cprent(ri.getBank_summ() * klsService.getPercent("BANK_CPRENT1"));//proc.BANK_CPRENT1);
				rz.setBank_sbtrent(ri.getBank_summ() * klsService.getPercent("BANK_SBTRENT1"));//proc.BANK_SBTRENT1);
				rz.setBank_ecvrent(ri.getBank_summ() * klsService.getPercent("BANK_ECVRENT1"));//proc.BANK_ECVRENT1);
			} else {
				rz.setBank_cprent(ri.getBank_summ() * klsService.getPercent("BANK_CPRENT2"));//proc.BANK_CPRENT2);
				rz.setBank_sbtrent(ri.getBank_summ() * klsService.getPercent("BANK_SBTRENT2"));//proc.BANK_SBTRENT2);
				rz.setBank_ecvrent(ri.getBank_summ() * klsService.getPercent("BANK_SBRENT2"));//proc.BANK_SBRENT2);				
			}
			if(rz.getCash_cprent()==null) {
				rz.setCash_cprent(0.00);
				rz.setCprent(rz.getBank_cprent());				
			}else {
				rz.setCprent(rz.getBank_cprent()+rz.getCash_cprent());
			}
			reals.add(rz);
		}
		return reals;
	}
	

}
