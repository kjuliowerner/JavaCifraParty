package com.cifraparty.cifraparty.entities;

import java.util.List;

import jakarta.persistence.*;

@Entity 
@Table(name = "genero")
public class Genero {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idGeneroPK")
    private Long idGeneroPK;

    @Column(name = "nomeGenero", nullable = false, length = 100)
    private String nomeGenero;

    @ManyToMany(mappedBy = "generos")
    private List<Musica> musicas;

    @ManyToMany(mappedBy = "generos")
    private List<Artista> artistas;

    public List<Musica> getMusicas() {
        return musicas;
    }

    public void setMusicas(List<Musica> musicas) {
        this.musicas = musicas;
    }

    public Long getIdGeneroPK() {
        return idGeneroPK;
    }

    public void setIdGeneroPK(Long idGeneroPK) {
        this.idGeneroPK = idGeneroPK;
    }

    public String getNomeGenero() {
        return nomeGenero;
    }

    public void setNomeGenero(String nomeGenero) {
        this.nomeGenero = nomeGenero;
    }

    public Genero(){
    }

    public Genero(Long idGeneroPK, String nomeGenero) {
        this.idGeneroPK = idGeneroPK;
        this.nomeGenero = nomeGenero;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((idGeneroPK == null) ? 0 : idGeneroPK.hashCode());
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
        Genero other = (Genero) obj;
        if (idGeneroPK == null) {
            if (other.idGeneroPK != null)
                return false;
        } else if (!idGeneroPK.equals(other.idGeneroPK))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Genero [idGeneroPK=" + idGeneroPK + ", nomeGenero=" + nomeGenero + "]";
    }
}
