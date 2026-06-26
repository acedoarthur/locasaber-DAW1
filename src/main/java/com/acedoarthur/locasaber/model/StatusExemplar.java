package com.acedoarthur.locasaber.model;

public enum StatusExemplar {

	DISPONIVEL("disponível"),
	EMPRESTADO("emprestado"),
	INATIVO("inativo");

	private String descricao;

	private StatusExemplar(String descricao) {
		this.descricao = descricao;
	}

	public String getDescricao() {
		return descricao;
	}
}
