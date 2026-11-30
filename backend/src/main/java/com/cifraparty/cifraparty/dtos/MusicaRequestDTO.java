package com.cifraparty.cifraparty.dtos;

public class MusicaRequestDTO {

    private String nomeMusica;
    private String tomMusica;
    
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
}
