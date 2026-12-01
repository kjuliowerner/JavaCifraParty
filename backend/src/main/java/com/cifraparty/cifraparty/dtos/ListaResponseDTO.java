package com.cifraparty.cifraparty.dtos;

import java.util.List;
import java.util.stream.Collectors;

import com.cifraparty.cifraparty.entities.Lista;

public class ListaResponseDTO {

    private Long idLista;
    private String nomeLista;
    private UsuarioResponseDTO usuario;
    private List<CifraResponseDTO> cifras;

    public ListaResponseDTO(Lista lista){
        this.idLista = lista.getIdListaPK();
        this.nomeLista = lista.getNomeLista();
        this.usuario = new UsuarioResponseDTO(lista.getUsuario());

        if (lista.getCifras() != null){
            this.cifras = lista.getCifras().stream()
                    .map(CifraResponseDTO::new)
                    .collect(Collectors.toList());
        }
    }

    public String getNomeLista() {
        return nomeLista;
    }

    public void setNomeLista(String nomeLista) {
        this.nomeLista = nomeLista;
    }

    public UsuarioResponseDTO getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioResponseDTO usuario) {
        this.usuario = usuario;
    }

    public Long getIdLista() {
        return idLista;
    }

    public void setIdLista(Long idLista) {
        this.idLista = idLista;
    }

    public List<CifraResponseDTO> getCifras() {
        return cifras;
    }

    public void setCifras(List<CifraResponseDTO> cifras) {
        this.cifras = cifras;
    }
}
