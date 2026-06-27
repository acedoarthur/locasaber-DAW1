package com.acedoarthur.locasaber.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.acedoarthur.locasaber.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

	Optional<Usuario> findByNomeUsuario(String nomeUsuario);

	List<Usuario> findByAtivoTrue();
}
