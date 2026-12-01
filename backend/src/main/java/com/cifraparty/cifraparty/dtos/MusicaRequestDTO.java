package com.cifraparty.cifraparty.dtos;

import java.util.List;

public class MusicaRequestDTO {

    private String nomeMusica;
    private String tomMusica;
    private List<Long> idArtistas;
    private List<Long> idGeneros;
    
    public MusicaRequestDTO() {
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

    public List<Long> getIdGeneros() {
        return idGeneros;
    }

    public void setIdGeneros(List<Long> idGeneros) {
        this.idGeneros = idGeneros;
    }

    public List<Long> getIdArtistas() {
        return idArtistas;
    }

    public void setIdArtistas(List<Long> idArtistas) {
        this.idArtistas = idArtistas;
    }
}
