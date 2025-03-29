package com.example.aulasspringboot.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.aulasspringboot.dto.VisitacaoUpdateDto;
import com.example.aulasspringboot.entity.Visitacao;
import com.example.aulasspringboot.repository.VisitacaoRepository;

@RestController
@RequestMapping("/visitacao")
public class VisitacaoController {
	@Autowired
    private VisitacaoRepository visitacaoRepository;

    @PostMapping
    public Visitacao cadastrarRegistro(@RequestBody Visitacao visitacao) {
        return visitacaoRepository.save(visitacao);
    }

    @GetMapping
    public List<Visitacao> listarRegistros() {
        return visitacaoRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Visitacao> obterVisitacao(@PathVariable Integer id) {
        return visitacaoRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Visitacao> atualizarVisitacao(@PathVariable Integer id, @RequestBody Visitacao visitacao) {
        Optional<Visitacao> visitacaoOptional = visitacaoRepository.findById(id);
        
        if (!visitacaoOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }

    	visitacao.setId(id);
        return ResponseEntity.ok(visitacaoRepository.save(visitacao));
    }

    @DeleteMapping("/{id}")
    public void deletarVisitacao(@PathVariable Integer id) {
    	visitacaoRepository.deleteById(id);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<Visitacao> atualizarVisitacaoParcial(@PathVariable Integer id, @RequestBody VisitacaoUpdateDto visitacaoUpdateDto) {
    	Optional<Visitacao> visitacaoOptional = visitacaoRepository.findById(id);
        
        if (!visitacaoOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Visitacao visitacao = visitacaoOptional.get();
        if (visitacaoUpdateDto.getNomeVisitacao() != null) visitacao.setNomeVisitacao(visitacaoUpdateDto.getNomeVisitacao());
        if (visitacaoUpdateDto.getDescricao() != null) visitacao.setDescricao(visitacaoUpdateDto.getDescricao());
        return ResponseEntity.ok(visitacaoRepository.save(visitacao));
    }
	 

}
