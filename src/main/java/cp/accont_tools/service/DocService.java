package cp.accont_tools.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

import javax.imageio.ImageIO;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import cp.accont_tools.entity.Doc;
import cp.accont_tools.entity.RentReportTotals;
import cp.accont_tools.repo.DocRepository;
import cp.accont_tools.repo.RealizationsRepository;


@Service
public class DocService {
	
	@Autowired
	DocRepository docRepository;
	@Autowired
	RealizationService realizationService;
	@Autowired
	RealizationsRepository realizationsRepository;
	

	public List<Doc> allDocs(){
		return docRepository.findAll();
	}
	
	public Doc getDocById(Integer id) {
		return docRepository.getReferenceById(id);
	}
	
	
	public List<Doc> allDocDesc(){
		return docRepository.findAll(Sort.by(Sort.Direction.DESC, "docdate"));
	}
	
	public Doc saveDoc(Doc doc) {
		docRepository.saveAndFlush(doc);
		return doc;
	}
	
	public void delDocById(Integer docid) {
		docRepository.deleteById(docid);
	}
	
	public byte[] rentChart(List<RentReportTotals> ptotals) throws IOException {
		DefaultCategoryDataset dataset = new DefaultCategoryDataset();
		for(RentReportTotals totals : ptotals) {
			dataset.addValue(totals.getTotal(), "summ", totals.getPeriod());
		}
		
		JFreeChart chart = ChartFactory.createBarChart("Смма по месяцам", "Месяц", "Сумма", dataset, PlotOrientation.VERTICAL, false,true,false);
		ByteArrayOutputStream os = new ByteArrayOutputStream();
		ImageIO.write(chart.createBufferedImage(1200, 800), "png", os);
		return os.toByteArray();
	}
	
	
}
