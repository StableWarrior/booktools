package cp.accont_tools.utils;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import org.apache.poi.ss.usermodel.DateUtil;
import org.dhatim.fastexcel.reader.Cell;
import org.dhatim.fastexcel.reader.ReadableWorkbook;
import org.dhatim.fastexcel.reader.Row;
import org.springframework.stereotype.Service;

@Service
public class Give {

	private final SimpleDateFormat DF = new SimpleDateFormat("dd.MM.yyyy");
	private final SimpleDateFormat MF = new SimpleDateFormat("MM.yyyy");
	private final SimpleDateFormat YMF = new SimpleDateFormat("yyyy-MM");
	private final SimpleDateFormat DFM = new SimpleDateFormat("dd.MM.yyyy hh:mm");
	private final SimpleDateFormat RFM = new SimpleDateFormat("yyyy-MM-dd_hh-mm");
	private final SimpleDateFormat RDFM = new SimpleDateFormat("yyyy-MM-dd");
	// private Properties props;

	public Give() {
	}

	public String getDateTime(Date date, int var) {
		String dat = new Date().toString();
		if (var == 1) {
			dat = DF.format(date);
		} else if (var == 2) {
			dat = DFM.format(date);
		} else if (var == 3) {
			dat = RFM.format(date);
		} else if (var == 4) {
			dat = YMF.format(date);
		} else if (var == 5) {
			dat = MF.format(date);
		} else if(var==6) {
			dat = RDFM.format(date);
		}
		return dat;
	}

	public String strDate(Date date) {
		return DF.format(date);
	}

	public String strMonth(Date date) {
		return MF.format(date);
	}

	public Date convertToDate(String sdate, int type)  {
		try {
		if (type == 1) {
			return DF.parse(sdate);
		} else if (type == 2) {
			return RDFM.parse(sdate);
		} else if (type == 3) {
			return MF.parse(sdate);
		} else if (type == 4) {
			return YMF.parse(sdate);
		} else {
			return DFM.parse(sdate);
		}
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return new Date();
	}
	
	
	public Date getNextDate(String dataStr, int nextDays) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(convertToDate(dataStr, 2));
		calendar.add(Calendar.DAY_OF_MONTH, nextDays);
		return calendar.getTime();
	}

	public Map<String, Object> dateHelper(String strMonth){

		Map<String, Object> datMap = new HashMap<String, Object>();

		Date month = convertToDate(strMonth, 4);
		YearMonth ym = YearMonth.parse(strMonth);

		datMap.put("month", month);
		datMap.put("ym", ym);
		datMap.put("first", asDate(ym.atDay(1)));
		datMap.put("last", asDate(ym.atEndOfMonth()));

		return datMap;
	}
	


	public Map<String, Date> getPeriodSheet(String path, int sht, int skip, int col) {
		Map<String, Date> map = new HashMap<String, Date>();
		List<Date> dates = new ArrayList<Date>();

		try (InputStream is = new FileInputStream(path); ReadableWorkbook wb = new ReadableWorkbook(is)) {

			wb.getSheets().forEach(sheet -> {
				try (Stream<Row> rows = sheet.openStream()) {
					if (sheet.getIndex() == sht) {
						rows.skip(skip).forEach(r -> {
							try {
								if (path.equals("d50.xlsx")) {
									//System.out.println(r.getRowNum()+" date="+Double.valueOf(r.getCell(col).getText()));
									Cell cell = r.getCell(col);
									String text = cell == null ? null : cell.getText();
									if (text != null && !text.isBlank()) {
										double serial = Double.parseDouble(text);
										if (serial >= 1 && serial <= 2958465) { // 31.12.9999 — предел Excel
											dates.add(DateUtil.getJavaDate(serial));
										}
									}
								} else {									
									dates.add(convertToDate(r.getCell(col).getText(), 1));
								}
							} catch (Exception e) {
								e.printStackTrace();
							}
						});
					}
					
				} catch (IOException e) {
					e.printStackTrace();
				}
			});

			if (dates.isEmpty()) {
				throw new IllegalStateException("В файле не найдено ни одной даты в колонке " + col);
			}

			Map<Date, Long> grouped = dates.stream()
					.collect(Collectors.groupingBy(date -> date, Collectors.counting()));
			Date first = Collections.min(grouped.entrySet(), Map.Entry.comparingByKey()).getKey();
			Date last = Collections.max(grouped.entrySet(), Map.Entry.comparingByKey()).getKey();
			//System.out.println(first+" "+last);
			map.put("first", first);
			map.put("last", last);
			
		} catch (IOException e) {
			e.printStackTrace();
		}

		return map;
	}
	
	
    public String getMerchToken(String merchand){
        String token = "";
      try{  
        String split[] = merchand.split(" ", 4);
        token = split[0]+" "+split[1];
        if(token.equals("оплата за")){
            token = split[0]+" "+split[1]+" "+split[2];
        }
      }catch(Exception ex){
          System.out.println("String handler: "+ex.getMessage());  
      }
        return token;
    }
    
    

	public static Date asDate(LocalDate localDate) {
		return Date.from(localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
	}

}
