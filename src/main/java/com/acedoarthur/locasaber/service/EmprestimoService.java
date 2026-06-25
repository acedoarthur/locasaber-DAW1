package com.acedoarthur.locasaber.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.acedoarthur.locasaber.model.Emprestimo;
import com.acedoarthur.locasaber.model.StatusEmprestimo;
import com.acedoarthur.locasaber.repository.EmprestimoRepository;

@Service
@Transactional
public class EmprestimoService {

	private final EmprestimoRepository emprestimoRepository;

	public EmprestimoService(EmprestimoRepository emprestimoRepository) {
		this.emprestimoRepository = emprestimoRepository;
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
		return emprestimoRepository.save(emprestimo);
	}

	public void finalizar(Long codigo) {
		Emprestimo emprestimo = buscarPorCodigo(codigo);
		emprestimo.setStatus(StatusEmprestimo.FINALIZADO);
		emprestimo.setDataDevolucao(LocalDate.now());
	}
}
