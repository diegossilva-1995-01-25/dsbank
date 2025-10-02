package br.com.diegossilva.dsbank.query.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.diegossilva.dsbank.query.service.ContaQueryService;

@RestController
@RequestMapping("/dsbank/conta")
public class ContaQueryRestController {

	@Autowired
	private ContaQueryService service;
	
	@GetMapping("/extrato/{login}")
	public String consultarExtrato(@PathVariable String login) {
		return service.consultarSaldo(login);
	}
	
}
