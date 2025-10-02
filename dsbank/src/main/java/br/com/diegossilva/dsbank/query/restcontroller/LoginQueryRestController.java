package br.com.diegossilva.dsbank.query.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.diegossilva.dsbank.entity.Usuario;
import br.com.diegossilva.dsbank.query.service.UserQueryService;

@RestController
@RequestMapping("/dsbank/api/auth")
public class LoginQueryRestController {

	@Autowired
	private UserQueryService service;
	
	@PostMapping("/login")
	public ResponseEntity<?> autenticar(@RequestBody Usuario usuario) {
		
		String[] msgEToken = service.fazerLogin(usuario);
		
		MultiValueMap<String, String> cabecalho = new LinkedMultiValueMap<>();
		cabecalho.add("Authorization", msgEToken[1]);
		
		return new ResponseEntity<Object>(msgEToken[0], cabecalho, HttpStatus.OK);
	}
	
}
