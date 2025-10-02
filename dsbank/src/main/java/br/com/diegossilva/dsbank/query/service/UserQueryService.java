package br.com.diegossilva.dsbank.query.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import br.com.diegossilva.dsbank.entity.Usuario;
import br.com.diegossilva.dsbank.query.repo.UserRepoQueryImplement;
import br.com.diegossilva.dsbank.security.JWTHelper;

@Service
@Lazy
public class UserQueryService {
	
	@Autowired
    private AuthenticationManager gerenciadorAutenticacao;
	
	private UserRepoQueryImplement repo;
	
	@Autowired
    private PasswordEncoder passwordEncoder;
	
	public UserQueryService(UserRepoQueryImplement repo) {
		this.repo = repo;
	}
	
	public String[] fazerLogin(Usuario usuario) {
		
		String[] respostas = new String[2];
		
		Authentication autenticacao = gerenciadorAutenticacao.authenticate(
				new UsernamePasswordAuthenticationToken(usuario.getLogin(), usuario.getSenha()));
		
		String token = JWTHelper.generateToken(usuario.getLogin());
		SecurityContextHolder.getContext().setAuthentication(autenticacao);
		
		usuario = repo.findById(usuario.getLogin()).get();
		
		respostas[0] = "Seja bem-vindo, " + usuario.getNome();
		respostas[1] = token;
		
		return respostas;
		
	}

}
