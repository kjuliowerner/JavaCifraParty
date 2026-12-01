package com.cifraparty.cifraparty.dtos;

import java.util.List;

public class ListaRequestDTO {

    private String nomeLista;
    private Long idUsuario;
    private List<Long> idCifras;

    public ListaRequestDTO() {
    }

    public String getNomeLista() {
        return nomeLista;
    }

    public void setNomeLista(String nomeLista) {
        this.nomeLista = nomeLista;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public List<Long> getIdCifras() {
        return idCifras;
    }

    public void setIdCifras(List<Long> idCifras) {
        this.idCifras = idCifras;
    }
}
