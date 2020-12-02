package br.com.suxberger.mercury.infrastructure.web.storage;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import br.com.suxberger.mercury.domain.pessoa.Pessoa;
import br.com.suxberger.mercury.domain.pessoa.PessoaRepository;

@Service
public class CSVService {

	@Autowired
	PessoaRepository pessoaRepository;
	
	public void save(MultipartFile file) {
	    try {
	      List<Pessoa> pessoas = CSVHelper.csvToPessoas(file.getInputStream());	      
	      pessoaRepository.saveAll(pessoas);
	    } catch (IOException e) {
	      throw new RuntimeException("fail to store csv data: " + e.getMessage());
	    }
	 }
}
