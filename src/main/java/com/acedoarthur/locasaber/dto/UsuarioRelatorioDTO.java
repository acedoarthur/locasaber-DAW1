package com.acedoarthur.locasaber.dto;

import java.io.Serializable;
import java.util.List;

public class UsuarioRelatorioDTO implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long usuarioCodigo;
	private String nome;
	private String nomeUsuario;
	private String email;
	private List<EmprestimoDTO> emprestimos;

	public UsuarioRelatorioDTO() {}

	public UsuarioRelatorioDTO(Long usuarioCodigo, String nome, String nomeUsuario,
			String email, List<EmprestimoDTO> emprestimos) {
		this.usuarioCodigo = usuarioCodigo;
		this.nome = nome;
		this.nomeUsuario = nomeUsuario;
		this.email = email;
		this.emprestimos = emprestimos;
	}

	public Long getUsuarioCodigo() { return usuarioCodigo; }
	public void setUsuarioCodigo(Long usuarioCodigo) { this.usuarioCodigo = usuarioCodigo; }

	public String getNome() { return nome; }
	public void setNome(String nome) { this.nome = nome; }

	public String getNomeUsuario() { return nomeUsuario; }
	public void setNomeUsuario(String nomeUsuario) { this.nomeUsuario = nomeUsuario; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public List<EmprestimoDTO> getEmprestimos() { return emprestimos; }
	public void setEmprestimos(List<EmprestimoDTO> emprestimos) { this.emprestimos = emprestimos; }
}
