package com.example.aulasspringboot.dto;

public class VisitacaoUpdateDto {
	private Integer id;
	private String nomeVisitacao;
	private String descricao;
	public VisitacaoUpdateDto() {
		
	};
	public VisitacaoUpdateDto(Integer id, String nomeVisitacao, String descricao) {
		super();
		this.id = id;
		this.nomeVisitacao = nomeVisitacao;
		this.descricao = descricao;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getNomeVisitacao() {
		return nomeVisitacao;
	}
	public void setNomeVisitacao(String nomeVisitacao) {
		this.nomeVisitacao = nomeVisitacao;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	

}
