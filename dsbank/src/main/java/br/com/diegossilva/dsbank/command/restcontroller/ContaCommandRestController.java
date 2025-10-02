package br.com.diegossilva.dsbank.command.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.diegossilva.dsbank.command.service.ContaCommandService;
import br.com.diegossilva.dsbank.entity.ValorRequest;

@RestController
@RequestMapping("/dsbank/conta")
public class ContaCommandRestController {

	@Autowired
	private ContaCommandService service;
	
	@PostMapping("/deposito/{login}")
	public String depositar(@PathVariable String login, @RequestBody ValorRequest valorReq) {
		return service.depositar(login, valorReq.getValor());
	}
	
	@PostMapping("/saque/{login}")
	public String sacar(@PathVariable String login, @RequestBody ValorRequest valorReq) {
		return service.sacar(login, valorReq.getValor());
	}
	
}
