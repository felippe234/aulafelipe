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

import com.example.aulasspringboot.entity.RegistroVisitacao;
import com.example.aulasspringboot.repository.RegistroVisitacaoRepository;

@RestController
@RequestMapping("/registrovisitacao")
public class RegistroVisitacaoController {
	
    
    
    @Autowired
    private RegistroVisitacaoRepository registroVisitacaoRepository;

    @PostMapping
    public RegistroVisitacao cadastrarRegistro(@RequestBody RegistroVisitacao registroVisitacao) {
        return registroVisitacaoRepository.save(registroVisitacao);
    }

    @GetMapping
    public List<RegistroVisitacao> listarRegistros() {
        return registroVisitacaoRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Optional<RegistroVisitacao> obterUsuario(@PathVariable Integer id) {
        return registroVisitacaoRepository.findById(id);
    }
    
    @PutMapping("/{id}")
    public RegistroVisitacao atualizarUsuario(@PathVariable Integer id, @RequestBody RegistroVisitacao registroVisitacao) {
    	registroVisitacao.setId(id);
        return registroVisitacaoRepository.save(registroVisitacao);
    }

    @DeleteMapping("/{id}")
    public void deletarUsuario(@PathVariable Integer id) {
    	registroVisitacaoRepository.deleteById(id);
    }

 

}
