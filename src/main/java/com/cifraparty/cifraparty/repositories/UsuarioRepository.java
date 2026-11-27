package com.cifraparty.cifraparty.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cifraparty.cifraparty.entities.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmailUsuario(String email);
}
