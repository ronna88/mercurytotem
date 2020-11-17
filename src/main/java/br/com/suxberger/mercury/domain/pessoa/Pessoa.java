package br.com.suxberger.mercury.domain.pessoa;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotEmpty;

@Entity
@Table(name = "pessoa")
public class Pessoa {

	@Id
	@GeneratedValue
	private Integer id;
	
	@NotEmpty( message = "O nome de usuário é obrigatório")
	private String nome;
	
	@NotEmpty( message = "A senha é obrigatória")
	private String matricula;
	
	
	@NotEmpty( message = "O nome de exibiçã é obrigatório")
	private String cartao;
	
	private Boolean active = true;
	
	
	public Pessoa() {
		
	}

	public Pessoa(String nome, String matricula, String cartao) {
		this.nome = nome;
		this.matricula = matricula;
		this.cartao = cartao;
	}



	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}


	public String getCartao() {
		return cartao;
	}
	public void setCartao(String cartao) {
		this.cartao = cartao;
	}
	
	public String getMatricula() {
		return matricula;
	}public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public Integer getId() {
		return id;
	}
	
	public Boolean getActive() {
		return active;
	}
	
	public void setActive(Boolean active) {
		this.active = active;
	}
	
	
}
