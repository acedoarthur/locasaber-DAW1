package com.acedoarthur.locasaber.dto;

import java.io.Serializable;
import java.time.LocalDate;

public class EmprestimoDTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long emprestimoId;
	private LocalDate dataEmprestimo;
	private LocalDate dataDevolucao;
	private String status;
	private Long exemplarCodigo;
	private String tituloLivro;
	private String autorLivro;
	private String categoriaLivro;

	public EmprestimoDTO() {}

	public EmprestimoDTO(Long emprestimoId, LocalDate dataEmprestimo, LocalDate dataDevolucao,
			String status, Long exemplarCodigo, String tituloLivro,
			String autorLivro, String categoriaLivro) {
		this.emprestimoId = emprestimoId;
		this.dataEmprestimo = dataEmprestimo;
		this.dataDevolucao = dataDevolucao;
		this.status = status;
		this.exemplarCodigo = exemplarCodigo;
		this.tituloLivro = tituloLivro;
		this.autorLivro = autorLivro;
		this.categoriaLivro = categoriaLivro;
	}

	public Long getEmprestimoId() { return emprestimoId; }
	public void setEmprestimoId(Long emprestimoId) { this.emprestimoId = emprestimoId; }

	public LocalDate getDataEmprestimo() { return dataEmprestimo; }
	public void setDataEmprestimo(LocalDate dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }

	public LocalDate getDataDevolucao() { return dataDevolucao; }
	public void setDataDevolucao(LocalDate dataDevolucao) { this.dataDevolucao = dataDevolucao; }

	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }

	public Long getExemplarCodigo() { return exemplarCodigo; }
	public void setExemplarCodigo(Long exemplarCodigo) { this.exemplarCodigo = exemplarCodigo; }

	public String getTituloLivro() { return tituloLivro; }
	public void setTituloLivro(String tituloLivro) { this.tituloLivro = tituloLivro; }

	public String getAutorLivro() { return autorLivro; }
	public void setAutorLivro(String autorLivro) { this.autorLivro = autorLivro; }

	public String getCategoriaLivro() { return categoriaLivro; }
	public void setCategoriaLivro(String categoriaLivro) { this.categoriaLivro = categoriaLivro; }
}
