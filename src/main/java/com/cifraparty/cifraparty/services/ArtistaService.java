package com.cifraparty.cifraparty.services;

import org.springframework.stereotype.Service;

import com.cifraparty.cifraparty.entities.Artista;
import com.cifraparty.cifraparty.entities.Genero;
import com.cifraparty.cifraparty.repositories.ArtistaRepository;
import com.cifraparty.cifraparty.repositories.GeneroRepository;

import java.util.ArrayList;
import java.util.List;

@Service 
public class ArtistaService {

    private final GeneroRepository generoRepository;
    private final ArtistaRepository artistaRepository;

    public ArtistaService(ArtistaRepository artistaRepository, GeneroRepository generoRepository){
        this.artistaRepository = artistaRepository;
        this.generoRepository = generoRepository;
    }

    // listar todos os artistas
    public List<Artista> listarTodos(){
        return artistaRepository.findAll();
    }

    // listar artista por id
    public Artista listarPorId(Long id){
        return artistaRepository.findById(id).orElseThrow(() -> new RuntimeException("Artista não encontrado. ID: " + id));
    }

    // inserir novo artista
    public Artista inserir(Artista artista){
        if (artista.getNomeArtista() == null || artista.getNomeArtista().trim().isEmpty()){
            throw new RuntimeException("O campo do nome do artista não pode estar em branco!");
        }

        List<Genero> generosValidados = validarGeneros(artista.getGeneros());
        artista.setGeneros(generosValidados);

        return artistaRepository.save(artista);
    }

    // metodo auxiliar para validar os generos do artista
    public List<Genero> validarGeneros(List<Genero> generos){
        if (generos == null || generos.isEmpty()){
            throw new RuntimeException("O artista precisa ter pelo menos 1 gênero vinculado!");
        }

        List<Genero> generosValidados = new ArrayList<>();
        for (Genero g : generos){
            if (g.getIdGeneroPK() == null){
                throw new RuntimeException("O ID do gênero deve ser informado!");
            }
            Genero generoBanco = generoRepository.findById(g.getIdGeneroPK()).orElseThrow(() -> {
                throw new RuntimeException("Gênero não encontrado com o ID: " + g.getIdGeneroPK());
            });
            generosValidados.add(generoBanco);
        }
        return generosValidados;
    }

    // atualizar artista
    public Artista atualizar(Long id, Artista artistaAtualizado){
        Artista artistaExistente = listarPorId(id);

        if (artistaAtualizado.getNomeArtista() == null || artistaAtualizado.getNomeArtista().trim().isEmpty()){
            throw new RuntimeException("O campo do nome do artista não pode estar em branco!");
        }

        List<Genero> generosValidos = validarGeneros(artistaAtualizado.getGeneros());

        artistaExistente.setNomeArtista(artistaAtualizado.getNomeArtista());
        artistaExistente.setFotoArtista(artistaAtualizado.getFotoArtista());
        artistaExistente.setGeneros(generosValidos);

        return artistaRepository.save(artistaExistente);
    }

    // deletar artista
    public void deletar(Long id){
        Artista artista = listarPorId(id);
        artistaRepository.delete(artista);
    }
}
