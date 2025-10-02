package br.com.diegossilva.dsbank.utils;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.diegossilva.dsbank.entity.Usuario;

@Repository
public interface UserRepository extends JpaRepository<Usuario, String> {
	
	boolean existsById(String id);
	
}
