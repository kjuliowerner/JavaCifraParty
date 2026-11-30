package com.cifraparty.cifraparty.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;;

@Entity 
@Table(name = "musica")
public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idMusicaPK")
    private Long idMusicaPK;

    @Column(name = "nomeMusica", nullable = false, length = 100)
    private String nomeMusica;

    @Column(name = "tomMusica", nullable = false, length = 10)
    private String tomMusica;

    @ManyToMany
    @JoinTable(
        name = "musica_artista",
        joinColumns = @JoinColumn(name = "Musica_idMusicaPK"),
        inverseJoinColumns = @JoinColumn(name = "Artista_idArtistaPK")
    )
    private List<Artista> artistas = new ArrayList<>();

    @OneToMany(mappedBy = "musica", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Cifra> cifras;

    @ManyToMany
    @JoinTable(
    name = "musica_genero",
    joinColumns = @JoinColumn(name = "Musica_idMusicaPK"),
    inverseJoinColumns = @JoinColumn(name = "Genero_idGeneroPK")
    )
    private List<Genero> generos = new ArrayList<>();

    public List<Genero> getGeneros() {
        return generos;
    }

    public void setGeneros(List<Genero> generos) {
        this.generos = generos;
    }

    public List<Cifra> getCifras() {
        return cifras;
    }

    public void setCifras(List<Cifra> cifras) {
        this.cifras = cifras;
    }

    public List<Artista> getArtistas() {
        return artistas;
    }

    public void setArtistas(List<Artista> artistas) {
        this.artistas = artistas;
    }

    public Long getIdMusicaPK() {
        return idMusicaPK;
    }

    public void setIdMusicaPK(Long idMusicaPK) {
        this.idMusicaPK = idMusicaPK;
    }

    public String getNomeMusica() {
        return nomeMusica;
    }

    public void setNomeMusica(String nomeMusica) {
        this.nomeMusica = nomeMusica;
    }

    public String getTomMusica() {
        return tomMusica;
    }

    public void setTomMusica(String tomMusica) {
        this.tomMusica = tomMusica;
    }

    public Musica(){
    }

    public Musica(Long idMusicaPK, String nomeMusica, String tomMusica) {
        this.idMusicaPK = idMusicaPK;
        this.nomeMusica = nomeMusica;
        this.tomMusica = tomMusica;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((idMusicaPK == null) ? 0 : idMusicaPK.hashCode());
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
        Musica other = (Musica) obj;
        if (idMusicaPK == null) {
            if (other.idMusicaPK != null)
                return false;
        } else if (!idMusicaPK.equals(other.idMusicaPK))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Musica [idMusicaPK=" + idMusicaPK + ", nomeMusica=" + nomeMusica + ", tomMusica=" + tomMusica + "]";
    }
}
