package br.com.diegossilva.dsbank.entity;

import java.util.List;

import lombok.Data;

@Data
public class Conta {
	private double saldoTotal;
	private List<Historico> historico;
}
