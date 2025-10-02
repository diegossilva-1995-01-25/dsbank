package br.com.diegossilva.dsbank.command.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import br.com.diegossilva.dsbank.command.repo.UserRepoCommandImplement;
import br.com.diegossilva.dsbank.entity.Usuario;
import br.com.diegossilva.dsbank.query.repo.UserRepoQueryImplement;
import br.com.diegossilva.dsbank.utils.DocumentoValidator;

@Service
@Lazy
public class UserCommandService {

	@Autowired
    private AuthenticationManager gerenciadorAutenticacao;
	
	private UserRepoCommandImplement repo;
	
	private UserRepoQueryImplement repoQuery;
	
	@Autowired
    private PasswordEncoder passwordEncoder;
	
	@Autowired
	private DocumentoValidator validadorCPF;
	
	public UserCommandService(UserRepoCommandImplement repo, UserRepoQueryImplement repoQuery) {
		this.repo = repo;
		this.repoQuery = repoQuery;
	}
	
	public String fazerRegistro(Usuario usuario) {
		
		if(repo.existsById(usuario.getLogin())){
            return "Erro: Login já existe na base de dados.";
        }
		
		if(repoQuery.existsByDocumento(usuario.getDocumento())) {
			return "Erro: Esse CPF já existe na base de dados.";
		}
		
		if(!validadorCPF.isCPFValido(String.valueOf(usuario.getDocumento()))) {
			return "Erro: Esse CPF está inválido.";
		}
		
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));

        repo.save(usuario);
		
		return "Você foi registrado com sucesso no sistema, " + usuario.getNome();
		
	}

}
