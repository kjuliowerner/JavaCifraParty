package com.cifraparty.cifraparty.resources;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cifraparty.cifraparty.services.GeneroService;

import com.cifraparty.cifraparty.entities.Genero;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController 
@RequestMapping("/generos")
@CrossOrigin(origins = "*") // Libera o acesso para o front da Mônica
public class GeneroController {

    private final GeneroService generoService;

    public GeneroController(GeneroService generoService){
        this.generoService = generoService;
    }

    // listar todos os generos
    @GetMapping
    public ResponseEntity<List<Genero>> listarTodos() {
        List<Genero> generos = generoService.listarTodos();
        return ResponseEntity.status(HttpStatus.OK).body(generos);
    }
    
    // listar genero por id
    @GetMapping("/{id}")
    public ResponseEntity<Genero> listarPorId(@PathVariable Long id) {
        Genero genero = generoService.listarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(genero);
    }

    // inserir genero
    @PostMapping
    public ResponseEntity<Genero> inserir(@RequestBody Genero genero) {
        Genero novoGenero = generoService.inserir(genero);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoGenero);
    }

    // atualizar genero
    @PutMapping("/{id}")
    public ResponseEntity<Genero> atualizar(@PathVariable Long id, @RequestBody Genero genero) {        
        Genero generoAtualizado = generoService.atualizar(id, genero);
        return ResponseEntity.status(HttpStatus.OK).body(generoAtualizado);
    }

    // deletar genero
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        generoService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
