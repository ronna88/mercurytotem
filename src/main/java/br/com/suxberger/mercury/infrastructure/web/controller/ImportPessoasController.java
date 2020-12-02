package br.com.suxberger.mercury.infrastructure.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import br.com.suxberger.mercury.infrastructure.web.storage.CSVHelper;
import br.com.suxberger.mercury.infrastructure.web.storage.CSVService;


@RestController
@RequestMapping("/api/import/pessoas")
@CrossOrigin("*")
public class ImportPessoasController {

	@Autowired
	CSVService fileService;
	
	@PostMapping
	public void uploadFile(@RequestParam("file") MultipartFile file) {
		if (CSVHelper.hasCSVFormat(file)) {
			try {
				fileService.save(file);
			} catch (Exception e) {
				System.out.println(e);
			}
		}
	}
}
