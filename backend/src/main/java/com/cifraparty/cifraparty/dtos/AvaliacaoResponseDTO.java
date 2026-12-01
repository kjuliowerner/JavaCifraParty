package com.cifraparty.cifraparty.dtos;

import com.cifraparty.cifraparty.entities.Avaliacao;

public class AvaliacaoResponseDTO {
    
    private Integer notaAvaliacao;
    private UsuarioResponseDTO usuario;
    private CifraResponseDTO cifra;

    public AvaliacaoResponseDTO(Avaliacao avaliacao){
        this.notaAvaliacao = avaliacao.getNotaAvaliacao();
        this.usuario = new UsuarioResponseDTO(avaliacao.getUsuario());
        this.cifra = new CifraResponseDTO(avaliacao.getCifra());
    }

    public Integer getNotaAvaliacao() {
        return notaAvaliacao;
    }

    public void setNotaAvaliacao(Integer notaAvaliacao) {
        this.notaAvaliacao = notaAvaliacao;
    }

    public UsuarioResponseDTO getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioResponseDTO usuario) {
        this.usuario = usuario;
    }

    public CifraResponseDTO getCifra() {
        return cifra;
    }

    public void setCifra(CifraResponseDTO cifra) {
        this.cifra = cifra;
    }
}
