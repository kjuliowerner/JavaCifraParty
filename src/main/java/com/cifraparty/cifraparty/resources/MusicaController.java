package com.cifraparty.cifraparty.resources;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cifraparty.cifraparty.services.MusicaService;

import com.cifraparty.cifraparty.entities.Musica;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController 
@RequestMapping("/musicas")
public class MusicaController {

    private final MusicaService musicaService;

    public MusicaController(MusicaService musicaService){
        this.musicaService = musicaService;
    }

    // método GET todos
    @GetMapping
    public ResponseEntity<List<Musica>> listarTodos() {
        List<Musica> musicas = musicaService.listarTodos();
        return ResponseEntity.status(HttpStatus.OK).body(musicas);
    }

    // método GET por id
    @GetMapping("/{id}")
    public ResponseEntity<Musica> listarPorId(@PathVariable Long id) {
        Musica musica = musicaService.listarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(musica);
    }

    // método POST
    @PostMapping
    public ResponseEntity<Musica> inserir(@RequestBody Musica musica) {
        Musica novaMusica = musicaService.inserir(musica);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaMusica);
    }
    
    // método PUT
    @PutMapping("/{id}")
    public ResponseEntity<Musica> atualizar(@PathVariable Long id, @RequestBody Musica musica) {
        Musica musicaAtualizada = musicaService.atualizar(id, musica);
        return ResponseEntity.status(HttpStatus.OK).body(musicaAtualizada);
    }

    // método DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        musicaService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
