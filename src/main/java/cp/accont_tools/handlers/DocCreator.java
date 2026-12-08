package cp.accont_tools.handlers;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;

import cp.accont_tools.entity.Realization;
import cp.accont_tools.utils.Logout;



public class DocCreator {
	
	SimpleDateFormat dfmonth = new SimpleDateFormat("MMMM yyyy");

	public String cashInvoice(Realization realz) {

		Double cashrent = 0.0;
		Double bankrent = 0.0;
		Double nd = 0.0;

		String filename = realz.getId() + "-" + realz.getMonth() + ".docx";
		Map<String, String> fmap = new HashMap<>();
		
		fmap.put("id", realz.getId().toString());
		fmap.put("period", realz.getMonth());
		fmap.put("docdate", getLastDay(realz.getMonth()));
		//System.out.println(realz.getMonth()+" "+ getLastDay(realz.getMonth()));
		fmap.put("carrecv",
				realz.getCarrierid().getShortname() + " ИНН/КПП " + realz.getCarrierid().getInn() + " "
						+ realz.getCarrierid().getAddress() + " p/сч " + realz.getCarrierid().getAccount() + "в Банке "
						+ realz.getCarrierid().getBank() + " БИК " + realz.getCarrierid().getBik() + " корр/сч "
						+ realz.getCarrierid().getKorr());

		fmap.put("contract", realz.getCarrierid().getContract());

		fmap.put("stext",
				"Возмещение затрат Оператора на выполнение Агентского поручения Перевозчика (наличный расчет) за период "+realz.getMonth());
		fmap.put("bnktxt",
				"Возмещение затрат Оператора на выполнение Агентского поручения Перевозчика (безналичный расчет) за период "+realz.getMonth());
		if (realz.getRtype() == 0)
			fmap.put("trsum", String.format("%.2f", realz.getCash_sum()));
		fmap.put("bnktrn", String.format("%.2f", realz.getBank_summ()));

		fmap.put("perc", "0.8");
		fmap.put("bnkpr", "2.8");

		if (realz.getRtype() == 0) {
			//cashrent = realz.getCash_cprent() + realz.getCash_sbtrent();
			cashrent = realz.getCash_sbtrent();
			//bankrent = realz.getBank_cprent() + realz.getBank_sbtrent() + realz.getBank_sbrent()+ realz.getBank_ecvrent();
			bankrent = realz.getBank_sbtrent() + realz.getBank_sbrent()+ realz.getBank_ecvrent();		
			nd = cashrent * 20 / 120;
			fmap.put("rent", String.format("%.2f", cashrent));
			fmap.put("nds", String.format("%.2f", nd));
			fmap.put("bnkrnt", String.format("%.2f", bankrent));
			fmap.put("carrier", realz.getCarrierid().getFullname());
			//System.out.println(filename);
			new DocCreator().replWord("Act.docx", filename, fmap);

		} else {
			bankrent = realz.getBank_cprent() + realz.getBank_sbtrent() + realz.getBank_ecvrent();
			fmap.put("bnkrnt", String.format("%.2f", bankrent));
			fmap.put("carrier", realz.getCarrierid().getFullname());
			new DocCreator().replWord("Act2.docx", filename, fmap);
		}
		return filename;
	}

	public void replWord(String temppath, String filepath, Map<String, String> fields) {

		try (InputStream is = new FileInputStream(temppath)) {

			XWPFDocument doc = new XWPFDocument(is);

			for (String key : fields.keySet()) {
				if (fields.get(key) != null) {
					doc = replaceText(doc, key, fields.get(key));
				} else {
					new Logout().outLog(key + "=null");
				}
			}

			saveFile(filepath, doc);

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private XWPFDocument replaceText(XWPFDocument doc, String originalText, String updatedText) {
		replaceTextInParagraphs(doc.getParagraphs(), originalText, updatedText);
		for (XWPFTable tbl : doc.getTables()) {
			for (XWPFTableRow row : tbl.getRows()) {
				for (XWPFTableCell cell : row.getTableCells()) {
					replaceTextInParagraphs(cell.getParagraphs(), originalText, updatedText);
				}
			}
		}
		return doc;
	}

	private void replaceTextInParagraphs(List<XWPFParagraph> paragraphs, String originalText, String updatedText) {
		paragraphs.forEach(paragraph -> replaceTextInParagraph(paragraph, originalText, updatedText));
	}

	private void replaceTextInParagraph(XWPFParagraph paragraph, String originalText, String updatedText) {
		List<XWPFRun> runs = paragraph.getRuns();
		for (XWPFRun run : runs) {
			String text = run.getText(0);
			if (text != null && text.contains(originalText)) {
				String updatedRunText = text.replace(originalText, updatedText);
				run.setText(updatedRunText, 0);
			}
		}
	}

	private void saveFile(String savePath, XWPFDocument doc) {
		try (FileOutputStream os = new FileOutputStream(savePath)) {
			doc.write(os);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private String getLastDay(String month) {
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM");		
		YearMonth ymonth = YearMonth.parse(month, formatter);
		
		LocalDate lastDay = ymonth.atEndOfMonth();
		
		String docdat = lastDay.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
		
		return docdat;
	}

}
