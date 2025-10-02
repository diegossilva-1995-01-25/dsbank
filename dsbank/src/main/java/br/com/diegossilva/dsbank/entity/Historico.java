package br.com.diegossilva.dsbank.entity;

import java.sql.Date;

import lombok.Data;

@Data
public class Historico {
	private String type;
	private double valor;
	private Date data;
}
