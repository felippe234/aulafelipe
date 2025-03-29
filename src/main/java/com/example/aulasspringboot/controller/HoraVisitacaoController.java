package com.example.aulasspringboot.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.aulasspringboot.entity.HoraVisitacao;
import com.example.aulasspringboot.repository.HoraVisitacaoRepository;

@RestController
@RequestMapping("/horavisitacao")
public class HoraVisitacaoController {
    
	 @Autowired
	    private HoraVisitacaoRepository horaVisitacaoRepository;

	    @PostMapping
	    public HoraVisitacao cadastrarRegistro(@RequestBody HoraVisitacao horaVisitacao) {
	        return horaVisitacaoRepository.save(horaVisitacao);
	    }

	    @GetMapping
	    public List<HoraVisitacao> listarRegistros() {
	        return horaVisitacaoRepository.findAll();
	    }
	    
	    @GetMapping("/{id}")
	    public Optional<HoraVisitacao> obterUsuario(@PathVariable Integer id) {
	        return horaVisitacaoRepository.findById(id);
	    }
	    
	    @PutMapping("/{id}")
	    public HoraVisitacao atualizarUsuario(@PathVariable Integer id, @RequestBody HoraVisitacao horaVisitacao) {
	    	horaVisitacao.setId(id);
	        return horaVisitacaoRepository.save(horaVisitacao);
	    }

	    @DeleteMapping("/{id}")
	    public void deletarUsuario(@PathVariable Integer id) {
	    	horaVisitacaoRepository.deleteById(id);
	    }

}