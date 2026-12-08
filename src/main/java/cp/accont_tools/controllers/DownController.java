package cp.accont_tools.controllers;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import cp.accont_tools.entity.Kls;
import cp.accont_tools.service.DocService;
import cp.accont_tools.service.KlsService;
import cp.accont_tools.service.RealizationService;

@Controller
@RequestMapping("/view")
public class DownController {
	
	@Autowired
	RealizationService realisationService;
	@Autowired
	KlsService klsService;
	@Autowired
	DocService docService;
	
	

	
	@GetMapping("/self")
	public String self() {
		return "upload";
	}
	

	
	@GetMapping("/download")
	public ResponseEntity<Resource> downFile(@RequestParam("name") String name) throws IOException{
		File file = new File(name);
		Path path = Paths.get(file.getAbsolutePath());
		System.out.println("path "+path);
		ByteArrayResource resource = new ByteArrayResource(Files.readAllBytes(path));
		
		return ResponseEntity.ok().headers(this.headers(name))
				.contentLength(file.length())
				.contentType(MediaType.parseMediaType("application/octet-stream"))
				.body(resource);	
	}
	
	private HttpHeaders headers(String name) {

		HttpHeaders header = new HttpHeaders();
	    header.add(HttpHeaders.CONTENT_DISPOSITION, 
	            "attachment; filename=" + name);
	      header.add("Cache-Control", "no-cache, no-store,"
	            + " must-revalidate");
	      header.add("Pragma", "no-cache");
	      header.add("Expires", "0");
	      return header;		

	   }	

	

	
	
	public String savePercent(@ModelAttribute("perc") Kls percent) {
		klsService.saveKls(percent);
		return "percents";
	}

	
}
