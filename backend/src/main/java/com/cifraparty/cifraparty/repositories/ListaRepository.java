package com.cifraparty.cifraparty.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cifraparty.cifraparty.entities.Lista;
import com.cifraparty.cifraparty.entities.Usuario;

import java.util.List;


public interface ListaRepository extends JpaRepository<Lista, Long> {
    List<Lista> findByUsuario(Usuario usuario);
}
