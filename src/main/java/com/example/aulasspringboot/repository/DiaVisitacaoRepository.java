package com.example.aulasspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.aulasspringboot.entity.DiaVisitacao;

@Repository
public interface DiaVisitacaoRepository extends JpaRepository<DiaVisitacao, Integer> {}