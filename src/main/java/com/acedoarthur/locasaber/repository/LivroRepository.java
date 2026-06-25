package com.acedoarthur.locasaber.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.acedoarthur.locasaber.model.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long> {

	List<Livro> findByTituloContainingIgnoreCaseOrAutorContainingIgnoreCase(String titulo, String autor);
}
