package com.example.aulasspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.aulasspringboot.entity.Visitante;

@Repository
public interface VisitanteRepository extends JpaRepository<Visitante, Integer> {}