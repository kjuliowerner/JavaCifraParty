package com.cifraparty.cifraparty.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cifraparty.cifraparty.entities.Musica;

public interface MusicaRepository extends JpaRepository<Musica, Long> {
    List<Musica> findByNomeMusica(String nomeMusica);

    // Verifica se já existe alguma música com esse nome vinculada a esse artista (para o inserir)
    boolean existsByNomeMusicaIgnoreCaseAndArtistas_IdArtistaPK(String nomeMusica, Long idArtistaPK);

    // Mesma verificação, mas ignorando a própria música que está sendo editada (para o atualizar)
    boolean existsByNomeMusicaIgnoreCaseAndArtistas_IdArtistaPKAndIdMusicaPKNot(String nomeMusica, Long idArtistaPK, Long idMusicaPK);

    List<Musica> findByArtistas_IdArtistaPKOrderByNomeMusicaAsc(Long artistaId);
}
