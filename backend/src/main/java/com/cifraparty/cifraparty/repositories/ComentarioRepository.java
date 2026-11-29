package com.cifraparty.cifraparty.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cifraparty.cifraparty.entities.Cifra;
import com.cifraparty.cifraparty.entities.Comentario;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
    List<Comentario> findByCifra(Cifra cifra);
}
