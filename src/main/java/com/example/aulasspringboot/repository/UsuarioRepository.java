package com.example.aulasspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.aulasspringboot.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
		
	}


