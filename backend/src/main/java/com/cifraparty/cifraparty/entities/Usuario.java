package com.cifraparty.cifraparty.entities;

import java.util.List;

import com.cifraparty.cifraparty.enums.TipoUsuario;

import jakarta.persistence.*;

@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idUsuarioPK")
    private Long idUsuarioPK;

    @Column(name = "nomeUsuario", nullable = false, length = 100)
    private String nomeUsuario;

    @Column(name = "emailUsuario", nullable = false, unique = true, length = 150)
    private String emailUsuario;

    @Column(name = "senhaUsuario", nullable = false, length = 300)
    private String senhaUsuario;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipoUsuario", nullable = false)
    private TipoUsuario tipoUsuario;

    @Column(name = "fotoPerfilUsuario", length = 300)
    private String fotoPerfilUsuario;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Cifra> cifras;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comentario> comentarios;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Lista> listas;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Avaliacao> avaliacoes;

    public List<Cifra> getCifras() {
        return cifras;
    }

    public void setCifras(List<Cifra> cifras) {
        this.cifras = cifras;
    }

    public List<Comentario> getComentarios() {
        return comentarios;
    }

    public void setComentarios(List<Comentario> comentarios) {
        this.comentarios = comentarios;
    }

    public List<Lista> getListas() {
        return listas;
    }

    public void setListas(List<Lista> listas) {
        this.listas = listas;
    }

    public List<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }

    public void setAvaliacoes(List<Avaliacao> avaliacoes) {
        this.avaliacoes = avaliacoes;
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

    public String getSenhaUsuario() {
        return senhaUsuario;
    }

    public void setSenhaUsuario(String senhaUsuario) {
        this.senhaUsuario = senhaUsuario;
    }

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(TipoUsuario tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public String getFotoPerfilUsuario() {
        return fotoPerfilUsuario;
    }

    public void setFotoPerfilUsuario(String fotoPerfilUsuario) {
        this.fotoPerfilUsuario = fotoPerfilUsuario;
    }

    public Usuario(){
    }

    public Usuario(Long idUsuarioPK, String nomeUsuario, String emailUsuario, String senhaUsuario,
            TipoUsuario tipoUsuario, String fotoPerfilUsuario) {
        this.idUsuarioPK = idUsuarioPK;
        this.nomeUsuario = nomeUsuario;
        this.emailUsuario = emailUsuario;
        this.senhaUsuario = senhaUsuario;
        this.tipoUsuario = tipoUsuario;
        this.fotoPerfilUsuario = fotoPerfilUsuario;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((idUsuarioPK == null) ? 0 : idUsuarioPK.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Usuario other = (Usuario) obj;
        if (idUsuarioPK == null) {
            if (other.idUsuarioPK != null)
                return false;
        } else if (!idUsuarioPK.equals(other.idUsuarioPK))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Usuario [idUsuarioPK=" + idUsuarioPK + ", nomeUsuario=" + nomeUsuario + ", emailUsuario=" + emailUsuario
                + ", senhaUsuario=" + senhaUsuario + ", tipoUsuario=" + tipoUsuario + ", fotoPerfilUsuario="
                + fotoPerfilUsuario + "]";
    }
}
