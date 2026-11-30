package com.cifraparty.cifraparty.dtos;

import com.cifraparty.cifraparty.entities.Genero;

public class GeneroResponseDTO {

    private Long idGenero;
    private String nomeGenero;

    public GeneroResponseDTO(Genero genero) {
        this.idGenero = genero.getIdGeneroPK();
        this.nomeGenero = genero.getNomeGenero();
    }

    public Long getIdGenero() {
        return idGenero;
    }

    public void setIdGenero(Long idGenero) {
        this.idGenero = idGenero;
    }
    
    public String getNomeGenero() {
        return nomeGenero;
    }
    
    public void setNomeGenero(String nomeGenero) {
        this.nomeGenero = nomeGenero;
    }
}
