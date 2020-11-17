package br.com.suxberger.mercury.domain.leitura;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import br.com.suxberger.mercury.domain.pessoa.Pessoa;

@Entity
public class Leitura {

	@Id
	@GeneratedValue
	private Integer id;
	
	private Double temperature;
	
	private LocalDateTime dateTime;
	
	
	@ManyToOne
	@JoinColumn(name = "pessoa_id")
	private Pessoa pessoa;
	
	public Leitura() {
		
	}

	public Leitura(Double temperature, LocalDateTime dateTime) {
		this.temperature = temperature;
		this.dateTime = dateTime;
	}

	public Double getTemperature() {
		return temperature;
	}

	public void setTemperature(Double temperature) {
		this.temperature = temperature;
	}

	public LocalDateTime getDateTime() {
		return dateTime;
	}

	public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public Integer getId() {
		return id;
	}
	
	
	
	
	
	}
