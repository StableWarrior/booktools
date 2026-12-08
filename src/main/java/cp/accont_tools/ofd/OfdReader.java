package cp.accont_tools.ofd;



import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import cp.accont_tools.entity.InputDoc;
import cp.accont_tools.utils.Logout;
import cp.accont_tools.utils.Give;

public class OfdReader {
	
	

    public List<InputDoc> convertxls(String path) {
        File file = new File(path);
        List<InputDoc> inlist = new ArrayList<>();
        Give give=new Give();

        try {
            FileInputStream fis = new FileInputStream(file);
            Workbook book = new XSSFWorkbook(fis);
            

            Sheet sheet = (Sheet) book.getSheetAt(0);
            System.out.println("rows " + sheet.getPhysicalNumberOfRows());
            
            // Читаем заголовки из строки 6 (индекс 6)
            Row headerRow = sheet.getRow(6);
            Map<String, Integer> colIndex = new HashMap<>();
            if (headerRow != null) {
                for (int i = 0; i < headerRow.getLastCellNum(); i++) {
                    Cell cell = headerRow.getCell(i);
                    if (cell != null) {
                        String header = cell.getStringCellValue().trim();
                        colIndex.put(header, i);
                    }
                }
            }
            
            // Находим индексы нужных столбцов
            int idxMerch = colIndex.getOrDefault("Номенклатура", 0);
            int idxQuantity = colIndex.getOrDefault("Количество", 1);
            int idxRevsum = colIndex.getOrDefault("Сумма прихода", 2);
            int idxReturnquant = colIndex.getOrDefault("Количество возвратов", 3);
            int idxReturnsum = colIndex.getOrDefault("Сумма возврата", 4);
            int idxCash = colIndex.getOrDefault("Выручка наличные", 9);
            int idxBank = colIndex.getOrDefault("Выручка безналичные", 10);
            int idxDate = colIndex.getOrDefault("Дата последней продажи за период", 19);
            
            System.out.println("Найдены столбцы: merch=" + idxMerch + " qty=" + idxQuantity + " revsum=" + idxRevsum + " cash=" + idxCash + " bank=" + idxBank + " date=" + idxDate);
            
            Iterator<Row> rowIterator = sheet.iterator();
            //Cell cell;
            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                InputDoc input = new InputDoc();
                //System.out.println("cells in row "+row.getPhysicalNumberOfCells());
                //System.out.println(row.getRowNum());
                if (row.getRowNum() > 6 && row.getPhysicalNumberOfCells() > Math.max(idxDate, 10)) {                 
                    Cell cell_0 = row.getCell(idxMerch);
                    String merchand = cell_0 != null ? cell_0.getStringCellValue() : "";
                    //String token =  new StringHandler().getToken(merchand);
                    String token = give.getMerchToken(merchand);
                    input.setMerchand(token);
                    input.setMerchfull(merchand);
                    //System.out.println(token);

                    Cell cell_1 = row.getCell(idxQuantity);
                    Double quantity = cell_1 != null ? cell_1.getNumericCellValue() : 0.0;
                    input.setQuantity(quantity);
                    //System.out.println("quant "+quantity);

                    Cell cell_2 = row.getCell(idxRevsum);
                    Double sum = cell_2 != null ? cell_2.getNumericCellValue() : 0.0;
                    input.setRevsum(sum);
                    //System.out.println("summ "+sum);

                    Cell cell_3 = row.getCell(idxReturnquant);
                    Double returnquant = cell_3 != null ? cell_3.getNumericCellValue() : 0.0;
                    input.setReturnquant(returnquant);
                    //System.out.println("retquant "+returnquant);

                    Cell cell_4 = row.getCell(idxReturnsum);
                    Double returnsum = cell_4 != null ? cell_4.getNumericCellValue() : 0.0;
                    input.setReturnsum(returnsum);
                    //System.out.println("retsum "+returnsum);

                    Cell cell_9 = row.getCell(idxCash);
                    Double cash = cell_9 != null ? cell_9.getNumericCellValue() : 0.0;
                    input.setCash(cash);
                    //System.out.println(cash);

                    Cell cell_10 = row.getCell(idxBank);
                    Double bank = cell_10 != null ? cell_10.getNumericCellValue() : 0.0;
                    input.setBank(bank);
                    //System.out.println(bank);
                    
                    Double revenue = cash + bank;
                    input.setRevenue(revenue);
                    

                    Cell cell_12 = row.getCell(idxDate);
                    Double lastdate = cell_12 != null ? cell_12.getNumericCellValue() : 0.0;
                    input.setLastdate(lastdate);
                    //System.out.println(lastdate);
                    
                    Date javaDate = DateUtil.getJavaDate(lastdate);
                    String strDate = new SimpleDateFormat("dd.MM.yyyy").format(javaDate);
                    //System.out.println(strDate);
                    input.setStrDate(strDate);
                    input.setCdate(new Give().convertToDate(strDate,1));
                    
                    input.setRowNum(row.getRowNum()+1);
                    input.setLoga(true);
                    
                    
                    inlist.add(input);
                }
            }
            
            book.close();
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(OfdReader.class.getName()).log(Level.SEVERE, null, ex);
            new Logout().outLog(ex.getMessage());
        } catch (IOException ex) {
            Logger.getLogger(OfdReader.class.getName()).log(Level.SEVERE, null, ex);
            new Logout().outLog(ex.getMessage());
        } catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        return inlist;
    }

}
