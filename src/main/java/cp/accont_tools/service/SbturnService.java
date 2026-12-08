package cp.accont_tools.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cp.accont_tools.entity.Company;
import cp.accont_tools.entity.Doccontent;
import cp.accont_tools.entity.Sberturn;
import cp.accont_tools.repo.CompanyRepository;
import cp.accont_tools.repo.KlsRepo;
import cp.accont_tools.repo.SberturnRepository;

@Service
public class SbturnService {
	
	@Autowired
	CompanyRepository companyRepository;
	@Autowired
	KlsRepo klsRepo;
	@Autowired
	SberturnRepository sberturnRepo;
	
	
	public List<Sberturn> getSberTurn(List<Doccontent> cntList, Date first, Date last){
		List<Sberturn>  turnList = new ArrayList<Sberturn>();
		List<Company> comps = companyRepository.findByLoga();
		
		comps.forEach(c->{
			
			//String phraze = c.getShortname().toLowerCase();
			String acc = c.getAccount();
			Sberturn sbt = new Sberturn();
		
			List<Doccontent> filtered = cntList.stream()
					.filter(cnt->cnt.getDescr().toLowerCase().contains(acc))
					.collect(Collectors.toList());
					
			filtered.forEach(f->{
				f.setCompid(c);
				if(f.getSum1()==null)
					f.setSum1(0.0);
				if(f.getSum2()==null)
					f.setSum2(0.0);
				//System.out.println(f.getCompid()+" descr "+f.getDescr()+" "+f.getSum1()+" "+f.getSum2());
			});
			
			Double morder = filtered.stream()
					.mapToDouble(Doccontent :: getSum1).sum();
			Double transfer = filtered.stream()
					.mapToDouble(Doccontent::getSum2).sum();			
			//System.out.println("phraze "+phraze+" "+morder+" "+transfer+"c "+c.getId());
			sbt.setFirst(first);
			sbt.setLast(last);
			sbt.setCompid(c);
			sbt.setMorder(morder);
			sbt.setTransfer(transfer);
			sbt.setCprent(transfer*klsRepo.findByValue("BANK_CPRENT", "PERCENT").getProcent());
			sbt.setSberrent(transfer*klsRepo.findByValue("BANK_SBTRENT", "PERCENT").getProcent());
			sbt.setRcrent(transfer*klsRepo.findByValue("BANK_SBRENT", "PERCENT").getProcent());
			sbt.setAcquirent(transfer*klsRepo.findByValue("BANK_ECVRENT", "PERCENT").getProcent());
			sbt.setTotal(sbt.getCprent()+sbt.getSberrent()+sbt.getRcrent()+sbt.getAcquirent());
			sbt.setCompens(sbt.getSberrent()+sbt.getRcrent()+sbt.getAcquirent());
			sbt.setTransfer(sbt.getTransfer()+sbt.getTotal());
			turnList.add(sbt);
		});
		
		System.out.println(turnList.size());
		return turnList;
	}
	
	public Sberturn getSberTotals(Date first, Date last){
		Sberturn sbt = new Sberturn();
		List<Sberturn> turn = sberturnRepo.findByPeriod(first, last);

		sbt.setMorder(turn.stream().mapToDouble(Sberturn :: getMorder).sum());
		sbt.setTransfer(turn.stream().mapToDouble(Sberturn::getTransfer).sum());
		sbt.setCprent(turn.stream().mapToDouble(Sberturn::getCprent).sum());
		sbt.setSberrent(turn.stream().mapToDouble(Sberturn::getSberrent).sum());
		sbt.setRcrent(turn.stream().mapToDouble(Sberturn::getRcrent).sum());
		sbt.setAcquirent(turn.stream().mapToDouble(Sberturn::getAcquirent).sum());
		sbt.setTotal(turn.stream().mapToDouble(Sberturn::getTotal).sum());
		sbt.setCompens(turn.stream().mapToDouble(Sberturn::getCompens).sum());
		
		return sbt;
	}
	
/*	
	public void checkCompany(List<Company> readed) {
		List<Company> available = companyRepository.findByLoga();
		available.forEach(a->{
			String shname = a.getShortname().toLowerCase();
			readed.forEach(r->{
				if(r.getFullname().toLowerCase().contains(shname)) {
					companyRepository.updateAccount(a.getId(), r.getAccount());
				}
			});
			
		});
		
	}
	
/*	
	public List<Company> addNewCompanies(List<Company> readed) {
	List<Company> newCompanies = new ArrayList<Company>();
	
	List<Company> available = companyRepository.findByLoga();
		readed.forEach(r->{
			Company cmp = new Company();
			String fname = r.getFullname().toLowerCase();
			contained = false;
			available.forEach(a->{
				if(fname.contains(a.getShortname().toLowerCase())) {
					contained=true;
				}	
			});
			
			if(!contained) {
				System.out.println("----->"+fname);
							
				cmp.setFullname(r.getFullname());
				cmp.setShortname(fname);
				cmp.setLoga(true);
				//cmp.setLogb(true);
				companyRepository.save(cmp);
				newCompanies.add(cmp);
			}	
		});
		System.out.println(newCompanies.size());
		return newCompanies;
		
	}
	
	public void debugCompanies() {
		
	}
*/	

}
