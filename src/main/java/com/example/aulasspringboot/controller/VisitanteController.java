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

import com.example.aulasspringboot.dto.VisitanteUpdateDto;
import com.example.aulasspringboot.entity.Visitante;
import com.example.aulasspringboot.repository.VisitanteRepository;

@RestController
@RequestMapping("/visitante")
public class VisitanteController {
	 @Autowired
	    private VisitanteRepository visitanteRepository;

	    @PostMapping
	    public Visitante cadastrarRegistro(@RequestBody Visitante visitante) {
	        return visitanteRepository.save(visitante);
	    }

	    @GetMapping
	    public List<Visitante> listarRegistros() {
	        return visitanteRepository.findAll();
	    }
	    
	    @GetMapping("/{id}")
	    public ResponseEntity<Visitante> obterVisitante(@PathVariable Integer id) {
	        return visitanteRepository.findById(id)
	            .map(ResponseEntity::ok)
	            .orElseGet(() -> ResponseEntity.notFound().build());
	    }
	    
	    @PutMapping("/{id}")
	    public ResponseEntity<Visitante> atualizarVisitante(@PathVariable Integer id, @RequestBody Visitante visitante) {
	    	Optional<Visitante> visitanteOptional = visitanteRepository.findById(id);
	        
	        if (!visitanteOptional.isPresent()) {
	            return ResponseEntity.notFound().build();
	        }
	    	visitante.setId(id);
	        return ResponseEntity.ok(visitanteRepository.save(visitante));
	    }

	    @DeleteMapping("/{id}")
	    public void deletarVisitante(@PathVariable Integer id) {
	    	visitanteRepository.deleteById(id);
	    }
	    @PatchMapping("/{id}")
	    public ResponseEntity<Visitante> atualizarVisitanteParcial(@PathVariable Integer id, @RequestBody VisitanteUpdateDto visitanteUpdateDto) {
	    	Optional<Visitante> visitanteOptional = visitanteRepository.findById(id);
	        
	        if (!visitanteOptional.isPresent()) {
	            return ResponseEntity.notFound().build();
	        }

	        Visitante visitante = visitanteOptional.get();
	        if (visitanteUpdateDto.getNome() != null) visitante.setNome(visitanteUpdateDto.getNome());
	        if (visitanteUpdateDto.getTelefone() != null) visitante.setTelefone(visitanteUpdateDto.getTelefone());
	        if (visitanteUpdateDto.getEmail() != null) visitante.setEmail(visitanteUpdateDto.getEmail());
	        return ResponseEntity.ok(visitanteRepository.save(visitante));
	    }

	 

}
