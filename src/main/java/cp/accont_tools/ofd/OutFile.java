package cp.accont_tools.ofd;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import cp.accont_tools.entity.OutDoc;
import cp.accont_tools.utils.Logout;


/**
 *
 * @author user
 */
public class OutFile {
	
    private  Workbook wbook = new XSSFWorkbook();
    private  XSSFSheet sheet = (XSSFSheet) wbook.createSheet();
	

    public void createFile(List<OutDoc> out, String path ) {


        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Дата");
        header.createCell(1).setCellValue("КОЛ-ВО, Карта учащегося Сбербанк ЕП");
        header.createCell(2).setCellValue("СУММА, Карта учащегося Сбербанк ЕП");
        header.createCell(3).setCellValue("КОЛ-ВО, Карта (ВТБ) Физические лица карты");
        header.createCell(4).setCellValue("Сумма, Карта (ВТБ) Физические лица карты");
        header.createCell(5).setCellValue("ВСЕГО Выручка Карты учащегося"); //F
        header.createCell(6).setCellValue("КОЛ-ВО, Возврат Карта (ВТБ) Физические лица карты");
        header.createCell(7).setCellValue("СУММА, Возврат Карта (ВТБ) Физические лица карты");
        header.createCell(8).setCellValue("КОЛ-ВО, Браслеты Сбербанк ЕП");
        header.createCell(9).setCellValue("СУММА, Браслеты Сбербанк ЕП");
        header.createCell(10).setCellValue("КОЛ-ВО, Браслеты (ВТБ) Физические лица браслеты");
        header.createCell(11).setCellValue("СУММА, Браслеты (ВТБ) Физические лица браслеты");
        header.createCell(12).setCellValue("ВСЕГО Выручка Браслеты учащегося"); //M
        header.createCell(13).setCellValue("КОЛ-ВО, Парковка всего");
        header.createCell(14).setCellValue("СУММА, Парковка ПЗТ Светланская");
        header.createCell(15).setCellValue("СУММА, Парковка ПЗТ Уткинская");
        header.createCell(16).setCellValue("СУММА, Парковки Сбербанк ЕП");
        header.createCell(17).setCellValue("СУММА, Парковки РПР Сбербанк ЕП");
        header.createCell(18).setCellValue("ИТОГО, Парковки Сбербанк ЕП");
        header.createCell(19).setCellValue("СУММА, Парковки РПР ВТБ Физические лица РПР");
        header.createCell(20).setCellValue("СУММА, Парковки МобиДеньги");
        header.createCell(21).setCellValue("ВСЕГО Выручка Парковки"); //W
        header.createCell(22).setCellValue("КОЛ-ВО, Возврат Парковки ВТБ Физические лица");
        header.createCell(23).setCellValue("СУММА, Возврат Парковки ВТБ Физические лица");
        header.createCell(24).setCellValue("КОЛ-ВО, Возврат Парковки ПЗТ Светланская");
        header.createCell(25).setCellValue("СУММА, Возврат Парковки ПЗТ Светланская");
        header.createCell(26).setCellValue("КОЛ-ВО, Возврат Парковки ПЗТ Уткинская");
        header.createCell(27).setCellValue("СУММА, Возврат Парковки ПЗТ Уткинская");
        header.createCell(28).setCellValue("КОЛ-ВО, Возврат Парковки Сбербанк ЕП");
        header.createCell(29).setCellValue("СУММА, Возврат Парковки Сбербанк ЕП");
        header.createCell(30).setCellValue("КОЛ-ВО, Подписка");
        header.createCell(31).setCellValue("СУММА, Выручка подписки");
        header.createCell(32).setCellValue("КОЛ-ВО, Возврат подписки");
        header.createCell(33).setCellValue("СУММА, Возврат подписки");
        header.createCell(34).setCellValue("Итого выручка за день");
        

        for (int i = 0; i < out.size(); i++) {
            OutDoc outrow = out.get(i);
            Row row = sheet.createRow(i + 1);

            row.createCell(0).setCellValue(outrow.getCol_a());
            row.createCell(1).setCellValue(outrow.getCol_b());
            row.createCell(2).setCellValue(outrow.getCol_c());
            row.createCell(3).setCellValue(outrow.getCol_d());
            row.createCell(4).setCellValue(outrow.getCol_e());

            row.createCell(5).setCellValue(outrow.getCol_f());
            row.createCell(6).setCellValue(outrow.getCol_g());
            row.createCell(7).setCellValue(outrow.getCol_h());

            row.createCell(8).setCellValue(outrow.getCol_i());
            row.createCell(9).setCellValue(outrow.getCol_j());

            row.createCell(10).setCellValue(outrow.getCol_k());
            row.createCell(11).setCellValue(outrow.getCol_l());

            row.createCell(12).setCellValue(outrow.getCol_m());
            row.createCell(13).setCellValue(outrow.getCol_n());
            row.createCell(14).setCellValue(outrow.getCol_o());
            row.createCell(15).setCellValue(outrow.getCol_p());
            row.createCell(16).setCellValue(outrow.getCol_r());

            row.createCell(17).setCellValue(outrow.getCol_s());
            row.createCell(18).setCellValue(outrow.getCol_t());

            row.createCell(19).setCellValue(outrow.getCol_u());
            row.createCell(20).setCellValue(outrow.getCol_v());
            row.createCell(21).setCellValue(outrow.getCol_w());
            row.createCell(22).setCellValue(outrow.getCol_x());
            row.createCell(23).setCellValue(outrow.getCol_y());
            row.createCell(24).setCellValue(outrow.getCol_ae());
            row.createCell(25).setCellValue(outrow.getCol_af());
            row.createCell(26).setCellValue(outrow.getCol_ag());
            row.createCell(27).setCellValue(outrow.getCol_ah());
            row.createCell(28).setCellValue(outrow.getCol_ai());
            row.createCell(29).setCellValue(outrow.getCol_aj());
            row.createCell(30).setCellValue(outrow.getCol_aa());
            row.createCell(31).setCellValue(outrow.getCol_ab());
            row.createCell(32).setCellValue(outrow.getCol_ac());
            row.createCell(33).setCellValue(outrow.getCol_ad());
            row.createCell(34).setCellValue(outrow.getCol_z());
        }

        try {
            FileOutputStream fos = new FileOutputStream(new File(path/* + prefix+".xlsx"*/));
            wbook.write(fos);
            fos.close();
            System.out.println("success");
        } catch (FileNotFoundException ex) {
            Logger.getLogger(OutFile.class.getName()).log(Level.SEVERE, null, ex);
            new Logout().messenger("Процесс не может получить доступ к файлу, закройте файл выгрузки.");
            new Logout().outLog(ex.getMessage());
        } catch (IOException ex) {
            Logger.getLogger(OutFile.class.getName()).log(Level.SEVERE, null, ex);
            new Logout().outLog(ex.getMessage());
        }

    }
}
