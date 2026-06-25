package com.acedoarthur.locasaber.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.acedoarthur.locasaber.model.Livro;
import com.acedoarthur.locasaber.model.Status;
import com.acedoarthur.locasaber.repository.LivroRepository;

@Service
@Transactional
public class LivroService {

	private final LivroRepository livroRepository;

	public LivroService(LivroRepository livroRepository) {
		this.livroRepository = livroRepository;
	}

	@Transactional(readOnly = true)
	public List<Livro> listarTodos() {
		return livroRepository.findAll();
	}

	@Transactional(readOnly = true)
	public List<Livro> buscar(String termo) {
		if (termo == null || termo.isBlank()) {
			return livroRepository.findAll();
		}
		return livroRepository.findByTituloContainingIgnoreCaseOrAutorContainingIgnoreCase(termo, termo);
	}

	@Transactional(readOnly = true)
	public Livro buscarPorCodigo(Long codigo) {
		return livroRepository.findById(codigo)
				.orElseThrow(() -> new RuntimeException("Livro não encontrado: " + codigo));
	}

	public Livro salvar(Livro livro) {
		return livroRepository.save(livro);
	}

	public void alternarStatus(Long codigo) {
		Livro livro = buscarPorCodigo(codigo);
		livro.setStatus(livro.getStatus() == Status.ATIVO ? Status.INATIVO : Status.ATIVO);
	}
}
