package com.example.aulasspringboot.entity;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "dia_visitacao")
public class DiaVisitacao {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@ManyToOne
	@JoinColumn(name = "id_visitacao", nullable = false)
	
	private Visitacao visitacao = new Visitacao();

	@Column(name = "data", nullable = false)
	private LocalDate data;

	@Column(name = "status")
	private String status;

//	@OneToMany(mappedBy = "diaVisitacao", cascade = CascadeType.ALL, orphanRemoval = true)
//	private List<HoraVisitacao> horas;
	

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Visitacao getVisitacao() {
		return visitacao;
	}

	public void setVisitacao(Visitacao visitacao) {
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

//	public List<HoraVisitacao> getHoras() {
//		return horas;
//	}
//
//	public void setHoras(List<HoraVisitacao> horas) {
//		this.horas = horas;
//	}
}