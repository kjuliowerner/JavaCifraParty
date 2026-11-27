package com.cifraparty.cifraparty.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cifraparty.cifraparty.entities.Genero;

public interface GeneroRepository extends JpaRepository<Genero, Long> {
    Optional<Genero> findByNomeGenero(String nomeGenero);
}
