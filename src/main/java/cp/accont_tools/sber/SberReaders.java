package cp.accont_tools.sber;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.dhatim.fastexcel.reader.ReadableWorkbook;
import org.dhatim.fastexcel.reader.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cp.accont_tools.entity.Company;
import cp.accont_tools.entity.Doccontent;
import cp.accont_tools.utils.Give;
import cp.accont_tools.utils.Logout;

@Service
public class SberReaders {
	
	private String error;

	@Autowired
	Give give;
	@Autowired
	Logout logout;

	public List<Doccontent> getTran(String path) {
		List<Doccontent> cntList = new ArrayList<Doccontent>();
		
		try(InputStream is = new FileInputStream(path); ReadableWorkbook wb = new ReadableWorkbook(is)){
			wb.getSheets().forEach(sheet->{
				try(Stream<Row> rows = sheet.openStream()){
					
					if(sheet.getIndex()==0) {
						rows.skip(6).forEach(r->{
							Doccontent dc = new Doccontent();
							if(/*r.getCell(16)!=null && !r.getCell(16).getText().isEmpty() &&*/ r.getCell(5)!=null && !r.getCell(5).getText().isEmpty()) {
								dc.setSum2(Double.valueOf(r.getCell(5).getText()));
								dc.setDescr(r.getCellText(16));
								error = "sheer 0 "+r.getRowNum();
								cntList.add(dc);
								//System.out.println(dc.getDescr()+" "+dc.getSum2());
							}
						});
					}else if(sheet.getIndex()==2) {
						rows.skip(2).forEach(r->{
							Doccontent dc = new Doccontent();
							dc.setDescr(r.getCellText(3));
							dc.setSum1(Double.valueOf(r.getCell(4).getText()));
							//System.out.println(dc.getDescr()+" "+dc.getSum1());
							error="sheet 2 "+r.getRowNum();
							cntList.add(dc);
						});
					}
					
				} catch (IOException e) {
					logout.outLog(error);
					e.printStackTrace();
				}
			});
		} catch (IOException e) {
			logout.outLog(error);
			e.printStackTrace();
		}
		System.out.println("dc "+cntList.size());
		return cntList;
	}
	

	
	//Проверка контрагентов 
	public List<Company> getReadedCompanies(String path) {
		List<Company> companies = new ArrayList<Company>();
		try (InputStream is = new FileInputStream(path); ReadableWorkbook wb = new ReadableWorkbook(is)) {
			wb.getSheets().forEach(sheet -> {
				try (Stream<Row> rows = sheet.openStream()) {
					if (sheet.getIndex() == 2) {

						rows.skip(6).forEach(row -> {
							Company company = new Company();
							company.setId(row.getRowNum());
							company.setFullname(row.getCellText(2));
							company.setAccount(row.getCellText(3));
							companies.add(company);

						});
					}

				} catch (IOException e) {
					e.printStackTrace();
				}
			});

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		List<Company> newList = new ArrayList<Company>();
		Map<String, List<Company>> group = companies.stream().collect(Collectors.groupingBy(Company::getAccount));
		for (Map.Entry<String, List<Company>> item : group.entrySet()) {
			Company comp = new Company();
			comp.setAccount(item.getKey());
			comp.setFullname(item.getValue().get(0).getFullname());
			comp.setShortname(item.getValue().get(0).getFullname());
			newList.add(comp);

		}

		return newList;
	}

}
