package com.cifraparty.cifraparty.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "artista")
public class Artista {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idArtistaPK")
    private Long idArtistaPK;

    @Column(name = "nomeArtista", nullable = false, length = 100)
    private String nomeArtista;

    @Column(name = "fotoArtista", nullable = true, length = 300)
    private String fotoArtista;

    @ManyToMany 
    @JoinTable(
        name = "artista_genero",
        joinColumns = @JoinColumn(name = "Artista_idArtistaPK"),
        inverseJoinColumns = @JoinColumn(name = "Genero_idGeneroPK")
    )
    private List<Genero> generos = new ArrayList<>();

    @ManyToMany(mappedBy = "artistas")
    private List<Musica> musicas;

    public List<Genero> getGeneros() {
        return generos;
    }

    public void setGeneros(List<Genero> generos) {
        this.generos = generos;
    }

    public Long getIdArtistaPK() {
        return idArtistaPK;
    }

    public void setIdArtistaPK(Long idArtistaPK) {
        this.idArtistaPK = idArtistaPK;
    }

    public String getNomeArtista() {
        return nomeArtista;
    }

    public void setNomeArtista(String nomeArtista) {
        this.nomeArtista = nomeArtista;
    }

    public String getFotoArtista() {
        return fotoArtista;
    }

    public void setFotoArtista(String fotoArtista) {
        this.fotoArtista = fotoArtista;
    }

    public Artista(){
    }

    public Artista(Long idArtistaPK, String nomeArtista, String fotoArtista) {
        this.idArtistaPK = idArtistaPK;
        this.nomeArtista = nomeArtista;
        this.fotoArtista = fotoArtista;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((idArtistaPK == null) ? 0 : idArtistaPK.hashCode());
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
        Artista other = (Artista) obj;
        if (idArtistaPK == null) {
            if (other.idArtistaPK != null)
                return false;
        } else if (!idArtistaPK.equals(other.idArtistaPK))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Artista [idArtistaPK=" + idArtistaPK + ", nomeArtista=" + nomeArtista + ", fotoArtista=" + fotoArtista
                + "]";
    }
}
