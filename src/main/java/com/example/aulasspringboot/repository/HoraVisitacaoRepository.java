package com.example.aulasspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.aulasspringboot.entity.HoraVisitacao;

@Repository
public interface HoraVisitacaoRepository extends JpaRepository<HoraVisitacao, Integer> {}