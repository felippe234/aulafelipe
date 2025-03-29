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

import com.example.aulasspringboot.converter.DiaVisitacaoConverter;
import com.example.aulasspringboot.converter.VisitacaoConverter;
import com.example.aulasspringboot.dto.DiaVisitacaoUpdateDto;
import com.example.aulasspringboot.entity.DiaVisitacao;
import com.example.aulasspringboot.entity.Visitacao;
import com.example.aulasspringboot.repository.DiaVisitacaoRepository;

@RestController
@RequestMapping("/diavisitacao")
public class DiaVisitacaoController {
    
	@Autowired
    private DiaVisitacaoRepository diaVisitacaoRepository;

    @PostMapping
    public DiaVisitacao cadastrarRegistro(@RequestBody DiaVisitacao diaVisitacao) {
        return diaVisitacaoRepository.save(diaVisitacao);
    }

    @GetMapping
    public List<DiaVisitacao> listarRegistros() {
        return diaVisitacaoRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<DiaVisitacao> obterVisitacao(@PathVariable Integer id) {
        return diaVisitacaoRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<DiaVisitacao> atualizarVisitacao(@PathVariable Integer id, @RequestBody DiaVisitacaoUpdateDto diaVisitacaoUpdateDto) {
        Optional<DiaVisitacao> visitacaoOptional = diaVisitacaoRepository.findById(id);
        
        if (!visitacaoOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        DiaVisitacao diaVisitacao = visitacaoOptional.get();
        DiaVisitacaoConverter diaVisitacaoConverter = new DiaVisitacaoConverter();
        DiaVisitacao diavisitacaoc = diaVisitacaoConverter.toEntity(diaVisitacaoUpdateDto);        

    	diavisitacaoc.setId(id);
        return ResponseEntity.ok(diaVisitacaoRepository.save(diavisitacaoc));
    }

    @DeleteMapping("/{id}")
    public void deletarVisitacao(@PathVariable Integer id) {
    	diaVisitacaoRepository.deleteById(id);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<DiaVisitacao> atualizarVisitacaoParcial(@PathVariable Integer id, @RequestBody DiaVisitacaoUpdateDto diaVisitacaoUpdateDto) {
    	Optional<DiaVisitacao> visitacaoOptional = diaVisitacaoRepository.findById(id);
        
        if (!visitacaoOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        DiaVisitacao diaVisitacao = visitacaoOptional.get();
        DiaVisitacaoConverter diaVisitacaoConverter = new DiaVisitacaoConverter();
        DiaVisitacao diavisitacaoc = diaVisitacaoConverter.toEntity(diaVisitacaoUpdateDto);
        
        diavisitacaoc.setId(id);
        return ResponseEntity.ok(diaVisitacaoRepository.save(diavisitacaoc));
    }
}