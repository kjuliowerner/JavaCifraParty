package com.cifraparty.cifraparty.dtos;

import java.util.List;
import java.util.stream.Collectors;

import com.cifraparty.cifraparty.entities.Artista;

public class ArtistaResponseDTO {

    private Long idArtista;
    private String nomeArtista;
    private String fotoArtista;
    private List<GeneroResponseDTO> generosArtista;

    public ArtistaResponseDTO(Artista artista) {
        this.idArtista = artista.getIdArtistaPK();
        this.nomeArtista = artista.getNomeArtista();
        this.fotoArtista = artista.getFotoArtista();
        
        if (artista.getGeneros() != null){
            this.generosArtista = artista.getGeneros().stream()
                    .map(GeneroResponseDTO::new)
                    .collect(Collectors.toList());
        }
    }

    public Long getIdArtista() {
        return idArtista;
    }
    
    public void setIdArtista(Long idArtista) {
        this.idArtista = idArtista;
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

    public List<GeneroResponseDTO> getGenerosArtista() {
        return generosArtista;
    }

    public void setGenerosArtista(List<GeneroResponseDTO> generosArtista) {
        this.generosArtista = generosArtista;
    }
}
