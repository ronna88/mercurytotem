package br.com.suxberger.mercury.infrastructure.web.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.suxberger.mercury.domain.pessoa.Pessoa;
import br.com.suxberger.mercury.domain.pessoa.PessoaRepository;


@RestController
@CrossOrigin(origins = "*")
public class PessoaController {
	
	@Autowired
	private PessoaRepository pessoaRepository;
	
	@RequestMapping(value="/api/pessoas", method = RequestMethod.POST)
	public Pessoa createPessoa(@RequestBody Pessoa pessoa) {	
		return pessoaRepository.save(pessoa);
	}
	
	@RequestMapping(value="/api/pessoas", method = RequestMethod.GET)
	public List<Pessoa> Get(){
		return (List<Pessoa>) pessoaRepository.findAll();
	}

	
	@RequestMapping(value="/api/pessoas/search/findByNome", method = RequestMethod.GET)
	public List<Pessoa> GetByName(@RequestParam("nome") String nome){
		return (List<Pessoa>) pessoaRepository.findByNome(nome);
	}
	
	@RequestMapping(value="/api/pessoas/search/findByCartao", method = RequestMethod.GET)
	public Pessoa GetByCartao(@RequestParam("cartao") String cartao){
		return pessoaRepository.findByCartao(cartao);
	}
	
}
