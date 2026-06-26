package com.acedoarthur.locasaber.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;

import com.acedoarthur.locasaber.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

	@Query("SELECT u FROM Usuario u WHERE u.ativo = true ORDER BY u.nome")
	List<Usuario> findAtivos();

	@Query("SELECT u FROM Usuario u JOIN FETCH u.papeis WHERE u.nomeUsuario = :nomeUsuario")
	Optional<Usuario> findByNomeUsuario(String nomeUsuario);
}
