package br.com.suxberger.mercury.infrastructure.web.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import br.com.suxberger.mercury.domain.user.AppUser;
import br.com.suxberger.mercury.domain.user.AppUserRepository;


@RestController
@CrossOrigin(origins = "*")
public class AppUserController {
	
	@Autowired
	private AppUserRepository appUserRepository;
	
	@RequestMapping(value="/api/appUsers", method = RequestMethod.POST)
	public AppUser createAppUser(@RequestBody AppUser appUser) {
		PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
		appUser.setPassword(encoder.encode(appUser.getPassword()));
		
		return appUserRepository.save(appUser);
	}
	
	@RequestMapping(value="/api/appUsers", method = RequestMethod.GET)
	public List<AppUser> Get(){
		System.out.println("GET: ");
		return (List<AppUser>) appUserRepository.findAll();
	}

	
	
}
