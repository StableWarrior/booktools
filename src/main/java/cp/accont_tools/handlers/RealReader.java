package cp.accont_tools.handlers;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Stream;

import org.dhatim.fastexcel.reader.ReadableWorkbook;
import org.dhatim.fastexcel.reader.Row;

import cp.accont_tools.entity.RealInput;
import cp.accont_tools.utils.Logout;

public class RealReader {

	int sum_position;
	int count_position;
	int cashsum_position;
	int cashcount_position;
	int resumm_position;
	int recount_position;
	int date_position = 1;

	public List<RealInput> readReal(String path, int shift, int reshift) {

		List<RealInput> list = new ArrayList<>();
		List<String> reList = new ArrayList<String>();

		try (InputStream is = new FileInputStream(path); ReadableWorkbook wb = new ReadableWorkbook(is)) {
			wb.getSheets().forEach(sheet -> {
				try (Stream<Row> rows = sheet.openStream()) {
					rows.skip(1).forEach(r -> {
						RealInput ri = new RealInput();
						if (r.getCell(0) != null) {

							if (r.getCellCount() == 30) {
								
								sum_position=2;
								count_position=3;
								cashsum_position=4;
								cashcount_position=5;
								resumm_position=18;
								recount_position=19;
								
							} else if(r.getCellCount() == 31) {
								
								sum_position=3;
								count_position=4;
								cashsum_position=5;
								cashcount_position=6;
								resumm_position=19;
								recount_position=20;
								
							} else if(r.getCellCount() == 32) {
								
								sum_position=4;
								count_position=5;
								cashsum_position=6;
								cashcount_position=7;
								resumm_position=20;
								recount_position=21;
								date_position=2;
								
							}

							Double recount = Double.valueOf(r.getCell(count_position + reshift).getText());
							Double resumm = Double.valueOf(r.getCell(sum_position + reshift).getText());
							if (resumm > 0) {
								reList.add(shift + " строка " + r.getRowNum() + " " + r.getCell(0).getText() + " "
										+ recount + " " + resumm);
							}
							ri.setCarrier(r.getCell(0).getText());
							ri.setRealdate(r.getCell(date_position).getText());
							ri.setBank_count(Double.valueOf(r.getCell(count_position + shift).getText()) - recount);
							ri.setBank_summ(Double.valueOf(r.getCell(sum_position + shift).getText()) - resumm);
							if (shift == 0) {
								ri.setCash_summ(Double.valueOf(r.getCell(cashsum_position).getText())
										- Double.valueOf(r.getCell(resumm_position).getText()));
								ri.setCash_count(Double.valueOf(r.getCell(cashcount_position).getText())
										- Double.valueOf(r.getCell(recount_position).getText()));
							}
							
							ri.setRtype(shift);
							list.add(ri);
						}
						
					
					});
					
					

				} catch (IOException ex) {
					new Logout().outLog(RealReader.class.getName() + " " + ex.getMessage());
					Logger.getLogger(RealReader.class.getName()).log(Level.SEVERE, null, ex);
				}
			});

		} catch (FileNotFoundException ex) {
			new Logout().outLog(RealReader.class.getName() + " " + ex.getMessage());
			Logger.getLogger(RealReader.class.getName()).log(Level.SEVERE, null, ex);
		} catch (IOException ex) {
			new Logout().outLog(RealReader.class.getName() + " " + ex.getMessage());
			Logger.getLogger(RealReader.class.getName()).log(Level.SEVERE, null, ex);
		}
		System.out.println("relist " + reList.size());
		new Logout().listWriter(reList, shift + "_cashback.txt");
		return list;
	}

}
