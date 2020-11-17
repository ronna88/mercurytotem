package br.com.suxberger.mercury;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.core.event.ValidatingRepositoryEventListener;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.validation.Validator;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

import br.com.suxberger.mercury.domain.leitura.Leitura;
import br.com.suxberger.mercury.domain.pessoa.Pessoa;


@SpringBootApplication
public class MercuryBackendApplication implements RepositoryRestConfigurer   {

	public static void main(String[] args) {
		SpringApplication.run(MercuryBackendApplication.class, args);
	}
	
	public Validator validator() {
		return new LocalValidatorFactoryBean();
	}
	

	@Override
	public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config) {
	   // config.exposeIdsFor(Leitura.class, Pessoa.class);
	}
	
	@Override
	public void configureValidatingRepositoryEventListener(ValidatingRepositoryEventListener validatingListener) {
		Validator validator = validator();
		validatingListener.addValidator("beforeCreate", validator);
		validatingListener.addValidator("beforeSave", validator);
	}
}
