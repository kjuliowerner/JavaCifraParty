package com.cifraparty.cifraparty.dtos;

import com.cifraparty.cifraparty.entities.Musica;

import java.util.List;
import java.util.stream.Collectors;

public class MusicaResponseDTO {

    private Long idMusicaPK;
    private String nomeMusica;
    private String tomMusica;
    private List<ArtistaResponseDTO> artistasMusica;
    private List<GeneroResponseDTO> generosMusica;
    
    public MusicaResponseDTO() {
    }

    public MusicaResponseDTO(Musica musica) {
        this.idMusicaPK = musica.getIdMusicaPK();
        this.nomeMusica = musica.getNomeMusica();
        this.tomMusica = musica.getTomMusica();

        if (musica.getArtistas() != null){
                this.artistasMusica = musica.getArtistas().stream()
                .map(ArtistaResponseDTO::new)
                .collect(Collectors.toList());
        }

        if (musica.getGeneros() != null){
                this.generosMusica = musica.getGeneros().stream()
                .map(GeneroResponseDTO::new)
                .collect(Collectors.toList());
        }
    }

    public Long getIdMusicaPK() {
        return idMusicaPK;
    }

    public void setIdMusicaPK(Long idMusicaPK) {
        this.idMusicaPK = idMusicaPK;
    }

    public String getNomeMusica() {
        return nomeMusica;
    }

    public void setNomeMusica(String nomeMusica) {
        this.nomeMusica = nomeMusica;
    }

    public String getTomMusica() {
        return tomMusica;
    }

    public void setTomMusica(String tomMusica) {
        this.tomMusica = tomMusica;
    }

    public List<GeneroResponseDTO> getGenerosMusica() {
        return generosMusica;
    }

    public void setGenerosMusica(List<GeneroResponseDTO> generosMusica) {
        this.generosMusica = generosMusica;
    }

    public List<ArtistaResponseDTO> getArtistasMusica() {
        return artistasMusica;
    }

    public void setArtistasMusica(List<ArtistaResponseDTO> artistasMusica) {
        this.artistasMusica = artistasMusica;
    }
}
