package com.cifraparty.cifraparty.dtos;

import com.cifraparty.cifraparty.entities.Comentario;

public class ComentarioResponseDTO {

    private Long idComentario;
    private String conteudoComentario;
    private UsuarioResponseDTO usuario;
    private CifraResponseDTO cifra;

    public ComentarioResponseDTO(Comentario comentario){
        this.idComentario = comentario.getIdComentarioPK();
        this.conteudoComentario = comentario.getConteudoComentario();
        this.usuario = new UsuarioResponseDTO(comentario.getUsuario());
        this.cifra = new CifraResponseDTO(comentario.getCifra());
    }
    
    public Long getIdComentario() {
        return idComentario;
    }
    
    public void setIdComentario(Long idComentario) {
        this.idComentario = idComentario;
    }

    public String getConteudoComentario() {
        return conteudoComentario;
    }
    
    public void setConteudoComentario(String conteudoComentario) {
        this.conteudoComentario = conteudoComentario;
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
