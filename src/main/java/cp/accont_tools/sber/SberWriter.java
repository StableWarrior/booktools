package cp.accont_tools.sber;

import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.List;

import org.dhatim.fastexcel.Workbook;
import org.dhatim.fastexcel.Worksheet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cp.accont_tools.entity.Sberturn;
import cp.accont_tools.repo.KlsRepo;

@Service
public class SberWriter {
	
	@Autowired
	KlsRepo kls;
	
	
	public void writeSberFile(List<Sberturn> turn, Sberturn t, String path) {
		
		try{
			OutputStream os = new FileOutputStream(path); 
			Workbook wb = new Workbook(os, "SbtReport", "1.0");
			Worksheet ws = wb.newWorksheet("SbtReport");
			
            int n=0;
            int k = 3;
            for(int i=0; i<turn.size(); i++){
            	n=i+k;
            	Sberturn rm = turn.get(i);
            	ws.value(n, 0, i+1);
                ws.value(n, 1, rm.getCompid().getFullname());
                ws.value(n, 2, rm.getMorder());
                ws.value(n, 3, rm.getTransfer());
                ws.value(n, 4, rm.getCprent());
                ws.value(n, 5, rm.getSberrent());
                ws.value(n, 6, rm.getRcrent());
                ws.value(n, 7, rm.getAcquirent());
                ws.value(n, 8, rm.getTotal());
                ws.value(n, 9, rm.getCompens());
                n=i+k+1;
                ws.value(n, 1, "Итого:");
                ws.value(n, 2, t.getMorder());
                ws.value(n, 3, t.getTransfer());
                ws.value(n, 4, t.getCprent());
                ws.value(n, 5, t.getSberrent());
                ws.value(n, 6, t.getRcrent());
                ws.value(n, 7, t.getAcquirent());
                ws.value(n, 8, t.getTotal());
                ws.value(n, 9, t.getCompens());
                
            }
            
            ws.value(1, 1, "Транз.счет");
            ws.value(1, 2, "Сумма перевода");
            ws.value(1, 3, "Сумма принятая и перечисленные");
            ws.value(1, 4, "Вознаграждение ООО ЦП");
            ws.value(1, 5, "Вознаграждение Сбертройка");
            ws.value(1, 6, "Вознаграждение РЦ Сбербанка");
            ws.value(1, 7, "Вознаграждение БЭ Сбербанка");
            ws.value(1, 8, "Итого");
            ws.value(1, 9, "Возмещение");
            
            ws.value(2, 4, kls.findByValue("BANK_CPRENT", "PERCENT").getProcent());
            ws.value(2, 5, kls.findByValue("BANK_SBTRENT", "PERCENT").getProcent());
            ws.value(2, 6, kls.findByValue("BANK_SBRENT", "PERCENT").getProcent());
            ws.value(2, 7, kls.findByValue("BANK_ECVRENT", "PERCENT").getProcent());
            
			
            wb.finish();
            os.close();
			
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		
	}

}
