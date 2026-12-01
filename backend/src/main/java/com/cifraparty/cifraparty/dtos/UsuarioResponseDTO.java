package com.cifraparty.cifraparty.dtos;

import com.cifraparty.cifraparty.entities.Usuario;
import com.cifraparty.cifraparty.enums.TipoUsuario;

public class UsuarioResponseDTO {

    private Long idUsuario;
    private String nomeUsuario;
    private String emailUsuario;
    private TipoUsuario tipoUsuario;
    private String fotoPerfilUsuario;
    
    public UsuarioResponseDTO() {
    }

    public UsuarioResponseDTO(Usuario usuario) {
        this.idUsuario = usuario.getIdUsuarioPK();
        this.nomeUsuario = usuario.getNomeUsuario();
        this.emailUsuario = usuario.getEmailUsuario();
        this.tipoUsuario = usuario.getTipoUsuario();
        this.fotoPerfilUsuario = usuario.getFotoPerfilUsuario();
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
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

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(TipoUsuario tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }
}
