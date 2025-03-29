package com.example.aulasspringboot.dto;

import java.time.LocalDate;

import com.example.aulasspringboot.entity.Visitacao;

public class DiaVisitacaoUpdateDto {
	private Integer id;
	private VisitacaoUpdateDto visitacao;	
	private LocalDate data;	
	private String status;
	public DiaVisitacaoUpdateDto() {
		visitacao = new VisitacaoUpdateDto();
	};
	public DiaVisitacaoUpdateDto(Integer id, VisitacaoUpdateDto visitacao, LocalDate data, String status) {
		super();
		this.id = id;
		this.visitacao = visitacao;
		this.data = data;
		this.status = status;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public VisitacaoUpdateDto getVisitacao() {
		return visitacao;
	}
	public void setVisitacao(VisitacaoUpdateDto visitacao) {
		this.visitacao = visitacao;
	}
	public LocalDate getData() {
		return data;
	}
	public void setData(LocalDate data) {
		this.data = data;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	


}
