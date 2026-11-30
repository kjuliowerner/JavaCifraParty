package com.cifraparty.cifraparty.entities;

import com.cifraparty.cifraparty.enums.StatusCifra;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "cifra")
public class Cifra {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCifraPK")
    private Long idCifraPK;

    @Lob
    @Column(name = "conteudoCifra", nullable = false, columnDefinition = "LONGTEXT")
    private String conteudoCifra;

    @Column(name = "tomCifra", nullable = false, length = 10)
    private String tomCifra;

    @Column(name = "versaoCover", nullable = true, length = 100)
    private String versaoCover;

    @Column(name = "statusCifra", nullable = false)
    private StatusCifra statusCifra;

    @Enumerated(EnumType.STRING)
    @Column(name = "linkYoutubeCifra", nullable = true, length = 300)
    private String linkYoutubeCifra;

    @ManyToMany(mappedBy = "cifras")
    private List<Lista> listas;

    @ManyToOne
    @JoinColumn(name = "Musica_idMusicaPK", nullable = false)
    private Musica musica;

    @ManyToOne
    @JoinColumn(name = "Usuario_idUsuarioPK", nullable = false)
    private Usuario usuario;

    @OneToMany(mappedBy = "cifra", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comentario> comentarios;

    @OneToMany(mappedBy = "cifra", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Avaliacao> avaliacoes;

    public List<Comentario> getComentarios() {
        return comentarios;
    }

    public void setComentarios(List<Comentario> comentarios) {
        this.comentarios = comentarios;
    }

    public List<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }

    public void setAvaliacoes(List<Avaliacao> avaliacoes) {
        this.avaliacoes = avaliacoes;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Musica getMusica() {
        return musica;
    }

    public void setMusica(Musica musica) {
        this.musica = musica;
    }

    public Long getIdCifraPK() {
        return idCifraPK;
    }

    public void setIdCifraPK(Long idCifraPK) {
        this.idCifraPK = idCifraPK;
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

    public String getLinkYoutubeCifra() {
        return linkYoutubeCifra;
    }

    public void setLinkYoutubeCifra(String linkYoutubeCifra) {
        this.linkYoutubeCifra = linkYoutubeCifra;
    }

    public Cifra(){
    }

    public Cifra(Long idCifraPK, String conteudoCifra, String tomCifra, String versaoCover, StatusCifra statusCifra,
            String linkYoutubeCifra) {
        this.idCifraPK = idCifraPK;
        this.conteudoCifra = conteudoCifra;
        this.tomCifra = tomCifra;
        this.versaoCover = versaoCover;
        this.statusCifra = statusCifra;
        this.linkYoutubeCifra = linkYoutubeCifra;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((idCifraPK == null) ? 0 : idCifraPK.hashCode());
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
        Cifra other = (Cifra) obj;
        if (idCifraPK == null) {
            if (other.idCifraPK != null)
                return false;
        } else if (!idCifraPK.equals(other.idCifraPK))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Cifra [idCifraPK=" + idCifraPK + ", conteudoCifra=" + conteudoCifra + ", tomCifra=" + tomCifra
                + ", versaoCover=" + versaoCover + ", statusCifra=" + statusCifra + ", linkYoutubeCifra="
                + linkYoutubeCifra + "]";
    }
}
