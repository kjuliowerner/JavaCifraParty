package com.cifraparty.cifraparty.dtos;

import com.cifraparty.cifraparty.entities.Cifra;
import com.cifraparty.cifraparty.enums.StatusCifra;

public class CifraResponseDTO {

    private Long idCifra;
    private String conteudoCifra;
    private String tomCifra;
    private String versaoCover;
    private StatusCifra statusCifra;
    private UsuarioResponseDTO usuario;
    private MusicaResponseDTO musica;
    private String linkYoutubeCifra;

    public CifraResponseDTO(Cifra cifra){
        this.idCifra = cifra.getIdCifraPK();
        this.conteudoCifra = cifra.getConteudoCifra();
        this.tomCifra = cifra.getTomCifra();
        this.versaoCover = cifra.getVersaoCover();
        this.statusCifra = cifra.getStatusCifra();
        this.usuario = new UsuarioResponseDTO(cifra.getUsuario());
        this.musica = new MusicaResponseDTO(cifra.getMusica());
        this.linkYoutubeCifra = cifra.getLinkYoutubeCifra();
    }

    public String getConteudoCifra() {
        return conteudoCifra;
    }

    public void setConteudoCifra(String conteudoCifra) {
        this.conteudoCifra = conteudoCifra;
    }

    public String getTomCifra() {
        return tomCifra;
    }

    public void setTomCifra(String tomCifra) {
        this.tomCifra = tomCifra;
    }

    public String getVersaoCover() {
        return versaoCover;
    }

    public void setVersaoCover(String versaoCover) {
        this.versaoCover = versaoCover;
    }

    public StatusCifra getStatusCifra() {
        return statusCifra;
    }

    public void setStatusCifra(StatusCifra statusCifra) {
        this.statusCifra = statusCifra;
    }

    public UsuarioResponseDTO getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioResponseDTO usuario) {
        this.usuario = usuario;
    }

    public MusicaResponseDTO getMusica() {
        return musica;
    }

    public void setMusica(MusicaResponseDTO musica) {
        this.musica = musica;
    }

    public Long getIdCifra() {
        return idCifra;
    }

    public void setIdCifra(Long idCifra) {
        this.idCifra = idCifra;
    }    

    public String getLinkYoutubeCifra() {
        return linkYoutubeCifra;
    }

    public void setLinkYoutubeCifra(String linkYoutubeCifra) {
        this.linkYoutubeCifra = linkYoutubeCifra;
    }
}
