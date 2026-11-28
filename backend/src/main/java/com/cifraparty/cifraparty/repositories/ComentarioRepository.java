package com.cifraparty.cifraparty.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cifraparty.cifraparty.entities.Comentario;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
}
