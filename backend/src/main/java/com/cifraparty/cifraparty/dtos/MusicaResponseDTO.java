package com.cifraparty.cifraparty.dtos;

import com.cifraparty.cifraparty.entities.Musica;

public class MusicaResponseDTO {

    private Long idMusicaPK;
    private String nomeMusica;
    private String tomMusica;
    
    public MusicaResponseDTO() {
    }

    public MusicaResponseDTO(Musica musica) {
        this.idMusicaPK = musica.getIdMusicaPK();
        this.nomeMusica = musica.getNomeMusica();
        this.tomMusica = musica.getTomMusica();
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
}
