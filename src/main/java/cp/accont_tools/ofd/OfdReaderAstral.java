package cp.accont_tools.ofd;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;

import cp.accont_tools.entity.InputDoc;
import cp.accont_tools.utils.Give;

public class OfdReaderAstral {
	
	@Autowired
	Give give;

	public List<InputDoc> getAstralList(String path) {
		File file = new File(path);
		List<InputDoc> inputList = new ArrayList<>();

		try (Workbook book = new XSSFWorkbook(new FileInputStream(file))) {

			int scount = book.getNumberOfSheets();

			for (int i = 0; i < scount; i++) {

				Sheet sheet = book.getSheetAt(i);
				Iterator<Row> rowIterator = sheet.iterator();

				while (rowIterator.hasNext()) {
					Row row = rowIterator.next();
					InputDoc input = new InputDoc();

					if (row.getRowNum() > 0) {
						String merch = give.getMerchToken(row.getCell(0).getStringCellValue());
						input.setMerchand(merch);
						input.setMerchfull(row.getCell(0).getStringCellValue());
						input.setQuantity(row.getCell(1).getNumericCellValue());
						input.setRevsum(row.getCell(6).getNumericCellValue());
						input.setReturnquant(row.getCell(11).getNumericCellValue());
						input.setReturnsum(row.getCell(7).getNumericCellValue());
						// input.setRevenue(row.getCell(17).getNumericCellValue());
						input.setCash(row.getCell(18).getNumericCellValue());
						input.setBank(row.getCell(19).getNumericCellValue());
						input.setRevenue(row.getCell(18).getNumericCellValue() + row.getCell(19).getNumericCellValue());
						//input.setStrDate(row.getCell(22).getStringCellValue());
						//input.setCdate(new Give().convertToDate(row.getCell(22).getStringCellValue(), 1));
						input.setStrDate(sheet.getSheetName());
						input.setCdate(new Give().convertToDate(sheet.getSheetName(),1));
						input.setRowNum(row.getRowNum());
						input.setLogb(true);
						// System.out.println(merch+" "+" "+row.getCell(1).getNumericCellValue()+"
						// "+row.getCell(19).getNumericCellValue());
						inputList.add(input);
					}
				}
			}

		} catch (FileNotFoundException ex) {
			Logger.getLogger(OfdReaderAstral.class.getName()).log(Level.SEVERE, null, ex);
		} catch (IOException ex) {
			Logger.getLogger(OfdReaderAstral.class.getName()).log(Level.SEVERE, null, ex);
		} catch (Exception e) {
			Logger.getLogger(OfdReaderAstral.class.getName()).log(Level.SEVERE, null, e);
			e.printStackTrace();
		}

		return inputList;
	}

}
