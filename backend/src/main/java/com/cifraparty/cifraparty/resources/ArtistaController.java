package com.cifraparty.cifraparty.resources;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cifraparty.cifraparty.entities.Artista;
import com.cifraparty.cifraparty.services.ArtistaService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@RestController 
@RequestMapping("/artistas")
@CrossOrigin(origins = "*") // Libera o acesso para o front da Mônica
public class ArtistaController {

    private final ArtistaService artistaService;

    public ArtistaController(ArtistaService artistaService){
        this.artistaService = artistaService;
    }

    // metodo GET
    @GetMapping
    public ResponseEntity<List<Artista>> listarTodos() {
        List<Artista> artistas = artistaService.listarTodos();
        return ResponseEntity.status(HttpStatus.OK).body(artistas);
    }

    // metodo GET por ID
    @GetMapping("/{id}")
    public ResponseEntity<Artista> listarPorId(@PathVariable Long id) {
        Artista artista = artistaService.listarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(artista);
    }

    // metodo POST
    @PostMapping
    public ResponseEntity<Artista> inserir(@RequestBody Artista artista) {
        Artista novoArtista = artistaService.inserir(artista);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoArtista);
    }

    // metodo PUT
    @PutMapping("/{id}")
    public ResponseEntity<Artista> atualizar(@PathVariable Long id, @RequestBody Artista artista) {
        Artista artistaAtualizado = artistaService.atualizar(id, artista);
        return ResponseEntity.status(HttpStatus.OK).body(artistaAtualizado);
    }

    // metodo DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        artistaService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
