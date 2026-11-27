package com.cifraparty.cifraparty.services;

import org.springframework.stereotype.Service;

import com.cifraparty.cifraparty.entities.Genero;
import com.cifraparty.cifraparty.repositories.GeneroRepository;

import java.util.List;

@Service 
public class GeneroService {

    private final GeneroRepository generoRepository;

    public GeneroService(GeneroRepository generoRepository){
        this.generoRepository = generoRepository;
    }

    // listar todos os generos
    public List<Genero> listarTodos(){
        return generoRepository.findAll();
    }

    // listar genero por id
    public Genero listarPorId(Long id){
        return generoRepository.findById(id).orElseThrow(() -> new RuntimeException("Gênero não encontrado! ID: " + id));
    }

    // inserir genero
    public Genero inserir(Genero genero){
        if (genero.getNomeGenero() == null || genero.getNomeGenero().trim().isEmpty()){
            throw new RuntimeException("O campo de nome do gênero não pode estar em branco!");
        }

        generoRepository.findByNomeGenero(genero.getNomeGenero()).ifPresent(usuarioExistente -> {
            throw new RuntimeException("Esse gênero já está cadastrado!");
        });

        return generoRepository.save(genero);
    }

    // atualizar genero
    public Genero atualizar(Long id, Genero generoAtualizado){
        Genero generoExistente = listarPorId(id);

        if(generoAtualizado.getNomeGenero() == null || generoAtualizado.getNomeGenero().trim().isEmpty()){
            throw new RuntimeException("O campo do nome do gênero não pode estar em branco!");
        }

        generoRepository.findByNomeGenero(generoAtualizado.getNomeGenero()).ifPresent(outroGenero -> {
            if (!outroGenero.getIdGeneroPK().equals(id)){
                throw new RuntimeException("Já existe outro gênero com esse nome!");
            }
        });

        generoExistente.setNomeGenero(generoAtualizado.getNomeGenero());

        return generoRepository.save(generoExistente);
    }

    // deletar genero
    public void deletar(Long id){
        Genero genero = listarPorId(id);

        generoRepository.delete(genero);
    }
}
