package com.acedoarthur.locasaber.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.acedoarthur.locasaber.model.Emprestimo;
import com.acedoarthur.locasaber.model.StatusEmprestimo;
import com.acedoarthur.locasaber.model.StatusExemplar;
import com.acedoarthur.locasaber.repository.EmprestimoRepository;
import com.acedoarthur.locasaber.repository.ExemplarRepository;

@Service
@Transactional
public class EmprestimoService {

	private final EmprestimoRepository emprestimoRepository;
	private final ExemplarRepository exemplarRepository;

	public EmprestimoService(EmprestimoRepository emprestimoRepository, ExemplarRepository exemplarRepository) {
		this.emprestimoRepository = emprestimoRepository;
		this.exemplarRepository = exemplarRepository;
	}

	@Transactional(readOnly = true)
	public List<Emprestimo> listarTodos() {
		return emprestimoRepository.findAllComDetalhes();
	}

	@Transactional(readOnly = true)
	public Emprestimo buscarPorCodigo(Long codigo) {
		return emprestimoRepository.findById(codigo)
				.orElseThrow(() -> new RuntimeException("Empréstimo não encontrado: " + codigo));
	}

	public Emprestimo salvar(Emprestimo emprestimo) {
		if (emprestimo.getDataEmprestimo() == null) {
			emprestimo.setDataEmprestimo(LocalDate.now());
		}
		Emprestimo salvo = emprestimoRepository.save(emprestimo);
		exemplarRepository.findById(salvo.getExemplar().getCodigo())
				.ifPresent(ex -> ex.setStatus(StatusExemplar.EMPRESTADO));
		return salvo;
	}

	public void finalizar(Long codigo) {
		Emprestimo emprestimo = buscarPorCodigo(codigo);
		emprestimo.setStatus(StatusEmprestimo.FINALIZADO);
		emprestimo.setDataDevolucao(LocalDate.now());
		emprestimo.getExemplar().setStatus(StatusExemplar.DISPONIVEL);
	}

	@Transactional(readOnly = true)
	public List<Emprestimo> listarPorUsuario(Long codigoUsuario) {
		return emprestimoRepository.findByUsuario(codigoUsuario);
	}
}
