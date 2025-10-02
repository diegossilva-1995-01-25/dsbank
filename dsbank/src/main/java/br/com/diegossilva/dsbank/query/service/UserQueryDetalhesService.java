package br.com.diegossilva.dsbank.query.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import br.com.diegossilva.dsbank.entity.Usuario;
import br.com.diegossilva.dsbank.query.repo.UserRepoQueryImplement;

@Service
public class UserQueryDetalhesService implements UserDetailsService {
	
	private final UserRepoQueryImplement repo;
	
	public UserQueryDetalhesService(UserRepoQueryImplement repo) {
		this.repo = repo;
	}
	
	@Override
	public UserDetails loadUserByUsername(String login) {
		Usuario u = repo.findById(login)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Usuaário não encontrado: " + login));
		
		return org.springframework.security.core.userdetails.User.builder()
			.username(u.getLogin())
			.password(u.getSenha())
			.build();
	}

}
