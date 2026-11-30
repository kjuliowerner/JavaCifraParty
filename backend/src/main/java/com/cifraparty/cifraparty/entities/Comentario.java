package com.cifraparty.cifraparty.entities;

import jakarta.persistence.*;

@Entity 
@Table(name = "comentario")
public class Comentario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idComentarioPK")
    private Long idComentarioPK;

    @Lob
    @Column(name = "conteudoComentario", nullable = false, columnDefinition = "LONGTEXT")
    private String conteudoComentario;

    @ManyToOne
    @JoinColumn(name = "Usuario_idUsuarioPK", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "Cifra_idCifraPK", nullable = false)
    private Cifra cifra;

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Cifra getCifra() {
        return cifra;
    }

    public void setCifra(Cifra cifra) {
        this.cifra = cifra;
    }

    public Long getIdComentarioPK() {
        return idComentarioPK;
    }

    public void setIdComentarioPK(Long idComentarioPK) {
        this.idComentarioPK = idComentarioPK;
    }

    public String getConteudoComentario() {
        return conteudoComentario;
    }

    public void setConteudoComentario(String conteudoComentario) {
        this.conteudoComentario = conteudoComentario;
    }

    public Comentario(){
    }

    public Comentario(Long idComentarioPK, String conteudoComentario) {
        this.idComentarioPK = idComentarioPK;
        this.conteudoComentario = conteudoComentario;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((idComentarioPK == null) ? 0 : idComentarioPK.hashCode());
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
        Comentario other = (Comentario) obj;
        if (idComentarioPK == null) {
            if (other.idComentarioPK != null)
                return false;
        } else if (!idComentarioPK.equals(other.idComentarioPK))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Comentario [idComentarioPK=" + idComentarioPK + ", conteudoComentario=" + conteudoComentario + "]";
    }
}
