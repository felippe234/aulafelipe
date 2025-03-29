package com.example.aulasspringboot.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "visitacao")
public class Visitacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nome_visitacao", nullable = false)
    private String nomeVisitacao;

    @Column(name = "descricao", length = 1000)
    private String descricao;

    @OneToMany(mappedBy = "visitacao", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DiaVisitacao> dias;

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

	public List<DiaVisitacao> getDias() {
		return dias;
	}

	public void setDias(List<DiaVisitacao> dias) {
		this.dias = dias;
	}
}