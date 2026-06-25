package com.acedoarthur.locasaber.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.acedoarthur.locasaber.model.Exemplar;
import com.acedoarthur.locasaber.model.Livro;

public interface ExemplarRepository extends JpaRepository<Exemplar, Long> {

	List<Exemplar> findByLivro(Livro livro);

	@Query("""
			SELECT ex FROM Exemplar ex JOIN FETCH ex.livro
			WHERE ex.status = 'ATIVO'
			  AND ex NOT IN (SELECT e.exemplar FROM Emprestimo e WHERE e.status = 'ATIVO')
			ORDER BY ex.livro.titulo
			""")
	List<Exemplar> findDisponiveis();

	@Query("SELECT ex FROM Exemplar ex JOIN FETCH ex.livro WHERE ex.livro = :livro")
	List<Exemplar> findByLivroComLivro(@Param("livro") Livro livro);
}
