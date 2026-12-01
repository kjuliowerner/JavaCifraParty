package com.cifraparty.cifraparty.dtos;

public class ComentarioRequestDTO {

    private String conteudoComentario;
    private Long idUsuario;
    private Long idCifra;

    public ComentarioRequestDTO() {
    }

    public String getConteudoComentario() {
        return conteudoComentario;
    }
    
    public void setConteudoComentario(String conteudoComentario) {
        this.conteudoComentario = conteudoComentario;
    }
    
    public Long getIdUsuario() {
        return idUsuario;
    }
    
    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public Long getIdCifra() {
        return idCifra;
    }
    
    public void setIdCifra(Long idCifra) {
        this.idCifra = idCifra;
    }
}
