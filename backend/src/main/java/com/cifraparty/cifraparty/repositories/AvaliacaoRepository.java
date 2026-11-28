package com.cifraparty.cifraparty.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cifraparty.cifraparty.entities.AvaliacaoId;
import com.cifraparty.cifraparty.entities.Avaliacao;

public interface AvaliacaoRepository extends JpaRepository<Avaliacao, AvaliacaoId> {
}
