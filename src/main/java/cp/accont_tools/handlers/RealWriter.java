package cp.accont_tools.handlers;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.poi.ss.usermodel.ExcelStyleDateFormatter;
import org.dhatim.fastexcel.Workbook;
import org.dhatim.fastexcel.Worksheet;

import cp.accont_tools.entity.Realization;
import cp.accont_tools.utils.Logout;
/**
 *
 * @author Дильбази Урфан
 */
public class RealWriter {

    SimpleDateFormat df = new ExcelStyleDateFormatter("yyyyMMdd");
    
    public void outFile(List<Realization> list, String path){        
            
        try {
        	OutputStream os = new FileOutputStream(path);
            Workbook wb = new Workbook(os, "DemoExcel", "1.0");
            Worksheet ws = wb.newWorksheet("Реализация");
            
            
            int n=0;
            int k = 3;
            for(int i=0; i<list.size(); i++){
                n=i+k;
                Realization rm = list.get(i);
                ws.value(n, 0, i+1);
                ws.value(n, 1, rm.getCarrier());
                ws.value(n, 2, rm.getCarrierid().getInn());
                ws.value(n, 3, rm.getCash_count());
                ws.value(n, 4, rm.getCash_sum());
                ws.value(n, 5, rm.getCash_cprent());
                ws.value(n, 6, rm.getCash_sbtrent());
                ws.value(n, 7, rm.getBank_count());
                ws.value(n, 8, rm.getBank_summ());
                ws.value(n, 9, rm.getBank_cprent());
                ws.value(n, 10, rm.getBank_sbtrent());
                ws.value(n, 11, rm.getBank_sbrent());
                ws.value(n, 12, rm.getBank_ecvrent());                
            }
         
            ws.value(1, 3, "Поездок");
            ws.value(1, 4, "Стоимость");
            ws.value(1, 5, "ООО ЦП");
            ws.value(1, 6, "Сбертройка");
            ws.value(1, 7, "Поездок");
            ws.value(1, 8, "Стоимость");
            ws.value(1, 9, "ООО ЦП");
            ws.value(1, 10, "ПЦ Сбертройка");
            ws.value(1, 11, "РЦ Сбербанка");
            ws.value(1, 12, "БЭ Сбербанка");
            
            ws.value(2, 5, "1.00%");
            ws.value(2, 6, "0.80%");
            ws.value(2, 9, "0.90%");
            ws.value(2, 10, "0.80%");
            ws.value(2, 11, "0.20%");
            ws.value(2, 12, "1.80%");
           
            ws.range(0, 3, 0, 5).merge();
            ws.range(0, 7, 0, 11).merge();
            ws.value(0, 3, "Наличная оплата");
            ws.style(0, 3).verticalAlignment("center").set();
            ws.value(0, 7, "Банковские карты (терминалы)");
            ws.style(0, 7).verticalAlignment("center").set();
            //ws.style(1,11).wrapText(true).set(); 
            ws.range(1, 0, 11, 0).style().wrapText(true);
            
            Integer bcol = k+1, ecol=n+1;
            String bcol_str =bcol.toString(), ecol_str=ecol.toString();
            //System.out.println("k="+k+", n="+n);
            
            ws.formula(n+1, 2, "SUM(C"+bcol_str+":C"+ecol_str+")");
            ws.formula(n+1, 3, "SUM(D"+bcol_str+":D"+ecol_str+")");
            ws.formula(n+1, 4, "SUM(E"+bcol_str+":E"+ecol_str+")");
            ws.formula(n+1, 5, "SUM(F"+bcol_str+":F"+ecol_str+")");
            ws.formula(n+1, 6, "SUM(G"+bcol_str+":G"+ecol_str+")");
            ws.formula(n+1, 7, "SUM(H"+bcol_str+":H"+ecol_str+")");
            ws.formula(n+1, 8, "SUM(I"+bcol_str+":I"+ecol_str+")");
            ws.formula(n+1, 9, "SUM(J"+bcol_str+":J"+ecol_str+")");
            ws.formula(n+1, 10, "SUM(K"+bcol_str+":K"+ecol_str+")");
            ws.formula(n+1, 11, "SUM(L"+bcol_str+":L"+ecol_str+")");
            
            ws.range(n+1, 2, n+1, 11).style().bold().set();
            ws.range(n+1, 2, n+1, 11).style().fillColor("f3f3ef").set();
            ws.range(n+1, 2, n+1, 11).style().format("0.00").set();
           
            wb.finish();
            os.close();
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(RealWriter.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(RealWriter.class.getName()).log(Level.SEVERE, null, ex);
            new Logout().messenger(ex.getMessage());
        } 
        
    }
    
    
    public void outFile2(List<Realization> list  , String path){        
        
        try {
        	OutputStream os = new FileOutputStream(path);
            Workbook wb = new Workbook(os, "DemoExcel", "1.0");
            Worksheet ws = wb.newWorksheet("Реализация");
            int n=0;
            int k = 3;
            for(int i=0; i<list.size(); i++){
                n=i+k;
                Realization rm = list.get(i);
                ws.value(n, 0, i+1);
                ws.value(n, 1, rm.getCarrier());
                ws.value(n, 2, rm.getBank_count());
                ws.value(n, 3, rm.getBank_summ());
                ws.value(n, 4, rm.getBank_cprent());
                ws.value(n, 5, rm.getBank_sbtrent());
                ws.value(n, 6, rm.getBank_ecvrent());                
            }
           
            ws.value(1, 2, "Поездок");
            ws.value(1, 3, "Стоимость");
            ws.value(1, 4, "ООО ЦП");
            ws.value(1, 5, "Сбертройка");
            ws.value(1, 6, "Сбертройка ИТО");

            ws.value(2, 4, "0.90%");
            ws.value(2, 5, "1.40%");
            ws.value(2, 6, "1.00%");
            

            wb.finish();
            os.close();
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(RealWriter.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(RealWriter.class.getName()).log(Level.SEVERE, null, ex);
            new Logout().messenger(ex.getMessage());
        } 
        
    }
    
    public void outFile3(List<Realization> list, String path) {
        try {
        	OutputStream os = new FileOutputStream(path);
            Workbook wb = new Workbook(os, "DemoExcel", "1.0");
            Worksheet ws = wb.newWorksheet("Реализация");
            int n=0;
            int k = 3;
            for(int i=0; i<list.size(); i++){
                n=i+k;
                Realization rm = list.get(i);
                ws.value(n, 0, i=1);
                ws.value(n, 1, rm.getCarrier());
                ws.value(n, 2, rm.getBank_count());
                ws.value(n, 3, rm.getBank_summ());
                ws.value(n, 4, rm.getBank_cprent());
                ws.value(n, 5, rm.getBank_sbtrent());
                //ws.value(n, 6, rm.getBank_sbrent()); 
                ws.value(n, 6, rm.getBank_ecvrent());                
            }
           
            ws.value(1, 2, "Поездок");
            ws.value(1, 3, "Стоимость");
            ws.value(1, 4, "ООО ЦП");
            ws.value(1, 5, "Сбертройка");
            ws.value(1, 6, "Сбербанк");
            
           
            ws.value(2, 4, "0.80%");
            ws.value(2, 5, "1.50%");
            ws.value(2, 6, "1.00%");
            

            wb.finish();
            os.close();
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(RealWriter.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(RealWriter.class.getName()).log(Level.SEVERE, null, ex);
            new Logout().messenger(ex.getMessage());
        } 
    	
    }
    
}
