package com.acedoarthur.locasaber.model;

public enum StatusEmprestimo {

	ATIVO("ativo"),
	FINALIZADO("finalizado");

	private String descricao;

	private StatusEmprestimo(String descricao) {
		this.descricao = descricao;
	}

	public String getDescricao() {
		return descricao;
	}
}
