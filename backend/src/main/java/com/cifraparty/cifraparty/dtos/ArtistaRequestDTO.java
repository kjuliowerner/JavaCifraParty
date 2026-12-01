package com.cifraparty.cifraparty.dtos;

import java.util.List;

public class ArtistaRequestDTO {

    private String nomeArtista;
    private String fotoArtista;
    private List<Long> idGeneros;
    
    public ArtistaRequestDTO() {
    }

    public String getNomeArtista() {
        return nomeArtista;
    }
    
    public void setNomeArtista(String nomeArtista) {
        this.nomeArtista = nomeArtista;
    }
    
    public String getFotoArtista() {
        return fotoArtista;
    }
    
    public void setFotoArtista(String fotoArtista) {
        this.fotoArtista = fotoArtista;
    }
    
    public List<Long> getIdGeneros() {
        return idGeneros;
    }
    
    public void setIdGeneros(List<Long> idGeneros) {
        this.idGeneros = idGeneros;
    }
}
