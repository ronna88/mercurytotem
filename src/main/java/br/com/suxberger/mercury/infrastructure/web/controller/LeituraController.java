package br.com.suxberger.mercury.infrastructure.web.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.suxberger.mercury.domain.leitura.Leitura;
import br.com.suxberger.mercury.domain.leitura.LeituraRepository;
import br.com.suxberger.mercury.domain.pessoa.Pessoa;


@RestController
@CrossOrigin(origins = "*")
public class LeituraController {
	
	@Autowired
	private LeituraRepository leituraRepository;
	
	/*@RequestMapping(value="/api/leituras", method = RequestMethod.POST)
	public AppUser createAppUser(@RequestBody AppUser appUser) {
		PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
		appUser.setPassword(encoder.encode(appUser.getPassword()));
		
		return appUserRepository.save(appUser);
	}*/
	
	@RequestMapping(value="/api/leituras/", method = RequestMethod.POST)
	public void saveLeitura(@RequestBody Leitura leitura) {
		leituraRepository.save(leitura);

	}
	
	
	@RequestMapping(value="/api/leituras/search/findAllHoje", method = RequestMethod.GET)
	public List<Leitura> Get(@RequestParam("inicio") String inicio, @RequestParam("fim") String fim){
		LocalDateTime i = LocalDateTime.parse(inicio);
		LocalDateTime f = LocalDateTime.parse(fim);
		return (List<Leitura>) leituraRepository.findAllHoje(i, f);
	}
	
	@RequestMapping(value="/api/leituras/search/findTotalPessoas", method = RequestMethod.GET)
	public List<Leitura> GetTotalPessoas(@RequestParam("inicio") String inicio, @RequestParam("fim") String fim){
		LocalDateTime i = LocalDateTime.parse(inicio);
		LocalDateTime f = LocalDateTime.parse(fim);
		return (List<Leitura>) leituraRepository.findTotalPessoas(i, f);
	}
	
	@RequestMapping(value="/api/leituras/search/findAllNormal", method = RequestMethod.GET)
	public List<Leitura> GetListNormal(@RequestParam("inicio") String inicio, @RequestParam("fim") String fim){
		LocalDateTime i = LocalDateTime.parse(inicio);
		LocalDateTime f = LocalDateTime.parse(fim);
		return (List<Leitura>) leituraRepository.findAllHojeNormal(i, f);
	}

	@RequestMapping(value="/api/leituras/search/findAllFever", method = RequestMethod.GET)
	public List<Leitura> GetListFever(@RequestParam("inicio") String inicio, @RequestParam("fim") String fim){
		LocalDateTime i = LocalDateTime.parse(inicio);
		LocalDateTime f = LocalDateTime.parse(fim);
		return (List<Leitura>) leituraRepository.findAllHojeFever(i, f);
	}
	
	@RequestMapping( value = "/api/leituras/search/findByPessoaId", method = RequestMethod.GET)
	public List<Leitura> GetLeituraByPessoa(@RequestParam("id") Integer id) {
		return (List<Leitura>) leituraRepository.findByPessoaId(id);
	}
	
	@RequestMapping( value = "/api/leituras/search/findByDates", method = RequestMethod.GET)
	public List<Leitura> GetLeituraByDates(@RequestParam("inicio") String inicio, @RequestParam("fim") String fim, @RequestParam("id") Integer id) {
		LocalDateTime i = LocalDateTime.parse(inicio);
		LocalDateTime f = LocalDateTime.parse(fim);
		return (List<Leitura>) leituraRepository.findByDates(i, f, id);
	}
	
}
