package com.cifraparty.cifraparty.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cifraparty.cifraparty.entities.Cifra;
import com.cifraparty.cifraparty.entities.Musica;

public interface CifraRepository extends JpaRepository<Cifra, Long> {

    Optional<Cifra> findByConteudoCifra(String conteudoCifra);
    List<Cifra> findByVersaoCover(String versaoCover);
    
    // Novos métodos para ignorar o ID atual na hora de atualizar:
    Optional<Cifra> findByConteudoCifraAndIdCifraPKNot(String conteudoCifra, Long idCifraPK);
    List<Cifra> findByVersaoCoverAndIdCifraPKNot(String versaoCover, Long idCifraPK);

    List<Cifra> findByMusica(Musica musica);
}
