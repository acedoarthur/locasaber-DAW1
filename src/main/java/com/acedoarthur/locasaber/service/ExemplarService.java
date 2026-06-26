package com.acedoarthur.locasaber.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.acedoarthur.locasaber.model.Exemplar;
import com.acedoarthur.locasaber.model.Livro;
import com.acedoarthur.locasaber.model.StatusExemplar;
import com.acedoarthur.locasaber.repository.ExemplarRepository;

@Service
@Transactional
public class ExemplarService {

	private final ExemplarRepository exemplarRepository;

	public ExemplarService(ExemplarRepository exemplarRepository) {
		this.exemplarRepository = exemplarRepository;
	}

	@Transactional(readOnly = true)
	public List<Exemplar> listarPorLivro(Livro livro) {
		return exemplarRepository.findByLivroComLivro(livro);
	}

	@Transactional(readOnly = true)
	public List<Exemplar> listarDisponiveis() {
		return exemplarRepository.findDisponiveis();
	}

	@Transactional(readOnly = true)
	public Exemplar buscarPorCodigo(Long codigo) {
		return exemplarRepository.findById(codigo)
				.orElseThrow(() -> new RuntimeException("Exemplar não encontrado: " + codigo));
	}

	public Exemplar salvar(Exemplar exemplar) {
		return exemplarRepository.save(exemplar);
	}

	public void alternarStatus(Long codigo) {
		Exemplar exemplar = buscarPorCodigo(codigo);
		exemplar.setStatus(
				exemplar.getStatus() == StatusExemplar.INATIVO ? StatusExemplar.DISPONIVEL : StatusExemplar.INATIVO);
	}
}
