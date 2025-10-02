package br.com.diegossilva.dsbank.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Usuario {
	
	@Id
	@Column(nullable = false)
	private String login;
	
	@Column(nullable = false)
	private String nome;
	
	@Column(nullable = false)
	private long documento;
	
	@Column(nullable = false)
	private String senha;
	
}
