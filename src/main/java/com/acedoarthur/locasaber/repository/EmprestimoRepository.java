package com.acedoarthur.locasaber.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.acedoarthur.locasaber.model.Emprestimo;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {

	@Query("""
			SELECT e FROM Emprestimo e
			JOIN FETCH e.usuario
			JOIN FETCH e.exemplar ex
			JOIN FETCH ex.livro
			ORDER BY e.dataEmprestimo DESC
			""")
	List<Emprestimo> findAllComDetalhes();

	@Query("""
			SELECT e FROM Emprestimo e
			JOIN FETCH e.usuario u
			JOIN FETCH e.exemplar ex
			JOIN FETCH ex.livro
			WHERE u.codigo = :codigoUsuario
			ORDER BY e.dataEmprestimo DESC
			""")
	List<Emprestimo> findByUsuario(@Param("codigoUsuario") Long codigoUsuario);
}
