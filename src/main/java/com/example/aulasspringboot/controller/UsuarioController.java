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

import com.example.aulasspringboot.converter.UsuarioConverter;
import com.example.aulasspringboot.dto.UsuarioUpdateDto;
import com.example.aulasspringboot.entity.Usuario;
import com.example.aulasspringboot.repository.UsuarioRepository;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Usuario> obterUsuario(@PathVariable Long id) {
        return usuarioRepository.findById(id);
    }

    @PostMapping
    public Usuario criarUsuario(@RequestBody Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @PutMapping("/{id}")
    public Usuario atualizarUsuario(@PathVariable Long id, @RequestBody Usuario usuario) {
        usuario.setId(id);
        return usuarioRepository.save(usuario);
    }

    @DeleteMapping("/{id}")
    public void deletarUsuario(@PathVariable Long id) {
        usuarioRepository.deleteById(id);
    }
    
    @PatchMapping("/{id}")
    public ResponseEntity<Usuario> atualizarUsuarioParcial(@PathVariable Long id, @RequestBody UsuarioUpdateDto usuarioUpdateDto) {
    	Optional<Usuario> usuarioOptional = usuarioRepository.findById(id);
        
        if (!usuarioOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Usuario usuario = usuarioOptional.get();
        UsuarioConverter converter=new UsuarioConverter();
        Usuario usuarioc=converter.toEntity(usuarioUpdateDto);
        usuarioc.setId(id);
        return ResponseEntity.ok(usuarioRepository.save(usuarioc));
    }
}