package com.example.aulasspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.aulasspringboot.entity.RegistroVisitacao;

@Repository
public interface RegistroVisitacaoRepository extends JpaRepository<RegistroVisitacao, Integer> {}