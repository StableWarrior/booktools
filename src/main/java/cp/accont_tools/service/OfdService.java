package cp.accont_tools.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cp.accont_tools.utils.Give;
import cp.accont_tools.entity.InputDoc;
import cp.accont_tools.entity.Kls;
import cp.accont_tools.entity.Ofdmod;
import cp.accont_tools.entity.OfdmodT;
import cp.accont_tools.entity.Ofdturn;
import cp.accont_tools.repo.OfdRepository;
import cp.accont_tools.repo.OfdturnRepository;

@Service
public class OfdService {

	@Autowired
	OfdRepository ofdRepository;
	@Autowired
	OfdturnRepository ofdturnRepository;

	private static Give give = new Give();

	public List<InputDoc> getAll() {
		return ofdRepository.findAll();
	}

	public List<InputDoc> getByDate(Date date) {
		return ofdRepository.findByDate(date);
	}

	public List<InputDoc> getFermByDate(Date date) {
		return ofdRepository.findFermByDate(date);
	}

	public List<InputDoc> getAstralByDate(Date date) {
		return ofdRepository.findAstralByDate(date);
	}

	public List<InputDoc> getAllByPeriod(Date fdate, Date ldate) {
		return ofdRepository.findAllByPeriod(fdate, ldate);
	}

	public List<Ofdturn> getAllTurn() {
		return ofdturnRepository.findAllTrans().stream().sorted(Comparator.comparing(Ofdturn::getTdate).reversed())
				.collect(Collectors.toList());
	}

	public List<Ofdturn> getTranByPeriod(Date first, Date last) {
		return ofdturnRepository.findTranByPeriod(first, last).stream()
				.sorted(Comparator.comparing(Ofdturn::getTdate).reversed()).collect(Collectors.toList());
	}

	public List<Ofdturn> getAllTotals() {
		return ofdturnRepository.findAllTurn();
	}

	public List<InputDoc> getAllGroupByDate() {

		List<InputDoc> list = ofdRepository.findAll();

		Map<Date, Double> grouped = list.stream()
				.collect(Collectors.groupingBy(InputDoc::getCdate, Collectors.summingDouble(InputDoc::getRevenue)));

		System.out.println(grouped.size());

		List<InputDoc> summary = new ArrayList<InputDoc>();

		for (Map.Entry<Date, Double> item : grouped.entrySet()) {
			InputDoc input = new InputDoc();
			input.setCdate(item.getKey());
			input.setRevenue(item.getValue());
			input.setStrDate(new Give().strDate(item.getKey()));
			summary.add(input);
		}

		List<InputDoc> sorted = summary.stream().sorted(Comparator.comparing(InputDoc::getCdate).reversed())
				.collect(Collectors.toList());

		sorted.forEach(s -> {
			System.out.println(s.getStrDate() + " " + s.getRevenue());
		});

		return sorted;
	}
	
	
	public void saveInput(List<InputDoc> list, int var) {

		Map<String, Object> period = getPeriod(list);

		Date first = (Date) period.get("first");
		Date last = (Date) period.get("last");
		int count = (int) period.get("count");

		if (count == 1) {
			Date onedat = last;
			if (var == 0) {
				ofdRepository.deleteAll(ofdRepository.findFermByDate(onedat));
			} else if(var==1) {
				ofdRepository.deleteAll(ofdRepository.findAstralByDate(onedat));
			}
		} else if (count > 1) {
			if(var==0) {
				ofdRepository.deleteAll(ofdRepository.findFermByPeriod(first, last));
			}else if(var==1) {
				ofdRepository.deleteAll(ofdRepository.findAstralByPeriod(first, last));
			}
		}
		
		
		ofdRepository.saveAllAndFlush(list);
		saveTotals(list, var);
	}

	public void saveTotals(List<InputDoc> list, int var) {

		Map<Date, Double> totals = list.stream()
				.collect(Collectors.groupingBy(InputDoc::getCdate, Collectors.summingDouble(InputDoc::getRevenue)));

		for (Map.Entry<Date, Double> total : totals.entrySet()) {
			if (ofdturnRepository.findByDateOne(total.getKey()) != null) {
				Ofdturn turn = ofdturnRepository.findByDateOne(total.getKey());
				if (var == 0) {
					turn.setOfd(total.getValue());
				} else if (var == 1) {
					turn.setAstral(total.getValue());
				}
				turn.setLoga(true);
				ofdturnRepository.save(turn);
			} else {
				Ofdturn turn = new Ofdturn();
				turn.setTdate(total.getKey());
				turn.setStrdate(new Give().strDate(total.getKey()));
				if (var == 0) {
					turn.setOfd(total.getValue());
				} else if (var == 1) {
					turn.setAstral(total.getValue());
				}
				turn.setLoga(true);
				ofdturnRepository.save(turn);
			}
		}
	}

	public List<Ofdturn> createTotalPreport(List<InputDoc> inlist, List<Kls> items, Date last) {

		List<Ofdturn> ofdturns = new ArrayList<Ofdturn>();

		if (ofdturnRepository.findByDateTurn(last).size() > 0)
			ofdturnRepository.deleteAll(ofdturnRepository.findByDateTurn(last));

		System.out.println(ofdturnRepository.findByDateTurn(last).size());

		items.forEach(i -> {

			String phraze = i.getName();

			List<InputDoc> filtered = inlist.stream().filter(f -> f.getMerchfull().contains(phraze))
					.collect(Collectors.toList());

			Map<String, Double> total = filtered.stream()
					.collect(Collectors.groupingBy(InputDoc::getMerchand, Collectors.summingDouble(InputDoc::getBank)));

			for (Map.Entry<String, Double> t : total.entrySet()) {
				System.out.println(t.getKey() + " " + i.getDescr() + " $-->" + t.getValue());
				Ofdturn ot = new Ofdturn();
				ot.setTdate(last);
				ot.setStrdate(give.strMonth(last));
				ot.setTotal(t.getValue());
				ot.setDescr(i.getDescr());
				ot.setLogb(true);
				ot.setPlatform(i.getIntvalue());
				ofdturnRepository.save(ot);
			}

		});
		return ofdturns;
	}

	public Map<String, Object> getPeriod(List<InputDoc> list) {

		Map<String, Object> period = new HashMap<String, Object>();

		Map<Date, Long> grouped = list.stream()
				.collect(Collectors.groupingBy(InputDoc::getCdate, Collectors.counting()));

		Date first = Collections.min(grouped.entrySet(), Map.Entry.comparingByKey()).getKey();
		Date last = Collections.max(grouped.entrySet(), Map.Entry.comparingByKey()).getKey();
		int count = grouped.size();

		period.put("last", last);
		period.put("first", first);
		period.put("count", count);

		return period;
	}
	
	public Ofdmod getDayTotals(Date first, Date last) {
		List<Ofdturn> list = getTranByPeriod(first, last);
		Ofdmod mod = new Ofdmod();
		
		Double ofd = list.stream()
				.mapToDouble(Ofdturn::getOfd)
				.sum();
		Double astral = list.stream()
				.mapToDouble(Ofdturn::getAstral)
				.sum();
		mod.setSum1(ofd);
		mod.setSum2(astral);
		mod.setSum3(astral+ofd);
		
		return mod;
	}
	
	public OfdmodT getMonthTotals(Date first, Date last) {
		
		List<Ofdturn> list1 = ofdturnRepository.findPlatformByPeriod(first, last, 1);
		List<Ofdturn> list2 = ofdturnRepository.findPlatformByPeriod(first, last, 2);
		OfdmodT modt = new  OfdmodT();
		
		Double total1 = list1.stream()
				.mapToDouble(Ofdturn::getTotal)
				.sum();
		Double total2 = list2.stream()
				.mapToDouble(Ofdturn::getTotal)
				.sum();
		modt.setSum1(total1);
		modt.setSum2(total2);
		modt.setSum3(total2+total1);
		
		return modt;
	}

}
