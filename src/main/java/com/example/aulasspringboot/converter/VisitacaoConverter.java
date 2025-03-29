package com.example.aulasspringboot.converter;

import com.example.aulasspringboot.dto.VisitacaoUpdateDto;
import com.example.aulasspringboot.entity.Visitacao;

public class VisitacaoConverter {

	public static VisitacaoUpdateDto toDTO(Visitacao visitacao) {
		return new VisitacaoUpdateDto(visitacao.getId(), visitacao.getNomeVisitacao(),visitacao.getDescricao());
	}

	public static Visitacao toEntity(VisitacaoUpdateDto dto) {
		Visitacao visitacao = new Visitacao();
		visitacao.setId(dto.getId());
		visitacao.setNomeVisitacao(dto.getNomeVisitacao());
		visitacao.setDescricao(dto.getDescricao());

		return visitacao;
	}

}
