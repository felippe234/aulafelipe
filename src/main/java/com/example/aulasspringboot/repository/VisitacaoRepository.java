package com.example.aulasspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.aulasspringboot.entity.Visitacao;

@Repository
public interface VisitacaoRepository extends JpaRepository<Visitacao, Integer> {}