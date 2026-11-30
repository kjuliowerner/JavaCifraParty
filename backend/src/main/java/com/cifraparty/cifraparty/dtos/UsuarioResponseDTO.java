package com.cifraparty.cifraparty.dtos;

import com.cifraparty.cifraparty.entities.Usuario;

public class UsuarioResponseDTO {

    private Long idUsuarioPK;
    private String nomeUsuario;
    private String emailUsuario;
    private String fotoPerfilUsuario;
    
    public UsuarioResponseDTO() {
    }

    public UsuarioResponseDTO(Usuario usuario) {
        this.idUsuarioPK = usuario.getIdUsuarioPK();
        this.nomeUsuario = usuario.getNomeUsuario();
        this.emailUsuario = usuario.getEmailUsuario();
        this.fotoPerfilUsuario = usuario.getFotoPerfilUsuario();
    }

    public Long getIdUsuarioPK() {
        return idUsuarioPK;
    }

    public void setIdUsuarioPK(Long idUsuarioPK) {
        this.idUsuarioPK = idUsuarioPK;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getEmailUsuario() {
        return emailUsuario;
    }

    public void setEmailUsuario(String emailUsuario) {
        this.emailUsuario = emailUsuario;
    }

    public String getFotoPerfilUsuario() {
        return fotoPerfilUsuario;
    }

    public void setFotoPerfilUsuario(String fotoPerfilUsuario) {
        this.fotoPerfilUsuario = fotoPerfilUsuario;
    }
}
