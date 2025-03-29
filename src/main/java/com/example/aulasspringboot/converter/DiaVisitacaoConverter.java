package com.example.aulasspringboot.converter;

import com.example.aulasspringboot.dto.DiaVisitacaoUpdateDto;
import com.example.aulasspringboot.dto.VisitacaoUpdateDto;
import com.example.aulasspringboot.entity.DiaVisitacao;
import com.example.aulasspringboot.entity.Visitacao;

public class DiaVisitacaoConverter {
	
	public static DiaVisitacaoUpdateDto toDTO(DiaVisitacao diaVisitacao) {
		 VisitacaoConverter visitacaoConverter = new VisitacaoConverter();
	     VisitacaoUpdateDto visitacaoc = visitacaoConverter.toDTO(diaVisitacao.getVisitacao());
        return new DiaVisitacaoUpdateDto(diaVisitacao.getId(), visitacaoc,diaVisitacao.getData(),diaVisitacao.getStatus());
    }

    public static DiaVisitacao toEntity(DiaVisitacaoUpdateDto dto) {
        DiaVisitacao diaVisitacao = new DiaVisitacao();
        diaVisitacao.setId(dto.getId());
        VisitacaoConverter visitacaoConverter = new VisitacaoConverter();
        Visitacao visitacaoc = visitacaoConverter.toEntity(dto.getVisitacao());
        diaVisitacao.setVisitacao(visitacaoc);
        
        return diaVisitacao;
    }

}
