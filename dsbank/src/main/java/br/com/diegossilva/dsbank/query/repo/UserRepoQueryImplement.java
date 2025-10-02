package br.com.diegossilva.dsbank.query.repo;

import br.com.diegossilva.dsbank.utils.UserRepository;

public interface UserRepoQueryImplement extends UserRepository {
	
	boolean existsByDocumento(long documento);
	
}
