package com.cifraparty.cifraparty.dtos;

public class CifraRequestDTO {

    private String conteudoCifra;
    private String tomCifra;
    private String versaoCover;
    private Long idUsuario;
    private Long idMusica;
    
    public CifraRequestDTO() {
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

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Long getIdMusica() {
        return idMusica;
    }

    public void setIdMusica(Long idMusica) {
        this.idMusica = idMusica;
    }
}
