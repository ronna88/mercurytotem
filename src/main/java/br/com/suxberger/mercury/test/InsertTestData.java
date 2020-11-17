package br.com.suxberger.mercury.test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import br.com.suxberger.mercury.domain.leitura.Leitura;
import br.com.suxberger.mercury.domain.leitura.LeituraRepository;
import br.com.suxberger.mercury.domain.pessoa.Pessoa;
import br.com.suxberger.mercury.domain.pessoa.PessoaRepository;
import br.com.suxberger.mercury.domain.user.AppUser;
import br.com.suxberger.mercury.domain.user.AppUserRepository;

@Component
public class InsertTestData {

	
	private LeituraRepository leituraRepository;
	private PessoaRepository pessoaRepository;
	private AppUserRepository appUserRepository;
	
	@Autowired
	public InsertTestData(LeituraRepository leituraRepository, PessoaRepository pessoaRepository, AppUserRepository appUserRepository) {
		this.leituraRepository = leituraRepository;
		this.pessoaRepository = pessoaRepository;
		this.appUserRepository = appUserRepository;
	}
	
	@EventListener
	public void onApplicationEvent(ContextRefreshedEvent event) {
		
		PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
		AppUser appUser = new AppUser("theo", encoder.encode("abc"),  "Theo Ronna", true);
		//appUserRepository.save(appUser);
		
		Pessoa pessoa = new Pessoa("john", "matricula", "cartao");
		//pessoaRepository.save(pessoa);
		
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
		LocalDateTime baseDate = LocalDateTime.parse("2020-11-12 12:33", dtf);
		
		for (int i = 1 ; i <= 17 ; i++) {
			Leitura leitura = new Leitura(34.7, baseDate.plusDays(i));
			leitura.setPessoa(pessoa);
			//leituraRepository.save(leitura);
		}
	}
}
