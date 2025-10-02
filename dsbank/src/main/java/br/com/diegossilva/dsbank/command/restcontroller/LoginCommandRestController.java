package br.com.diegossilva.dsbank.command.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.diegossilva.dsbank.command.service.UserCommandService;
import br.com.diegossilva.dsbank.entity.Usuario;

@RestController
@RequestMapping("/dsbank/api/auth")
public class LoginCommandRestController {

	@Autowired
	private UserCommandService service;
	
	@PostMapping("/registrar")
    public ResponseEntity<String> registerUser(@RequestBody Usuario usuario){

        String mensagem = service.fazerRegistro(usuario);
        
        if(mensagem.contains("Erro: ")) {
        	return new ResponseEntity<>(mensagem, HttpStatus.BAD_REQUEST);
        } else {
        	return new ResponseEntity<>(mensagem, HttpStatus.OK);
        }
        

    }
	
}
