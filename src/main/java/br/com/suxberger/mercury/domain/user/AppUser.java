package br.com.suxberger.mercury.domain.user;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table( name = "usuario")
public class AppUser {

	@Id
	@GeneratedValue
	private Integer id;
	
	private String username;
	
	private String password;
	
	private String displayName;
	
	private Boolean ativo = true;
	
	public AppUser() {
		// TODO Auto-generated constructor stub
	}

	public AppUser(String username, String password, String displayName, Boolean ativo) {
		this.username = username;
		this.password = password;
		this.displayName = displayName;
		this.ativo = ativo;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getDisplayName() {
		return displayName;
	}
	
	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}
	
	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	public Integer getId() {
		return id;
	}
	
	

}
