package com.cifraparty.cifraparty.resources;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cifraparty.cifraparty.entities.Comentario;
import com.cifraparty.cifraparty.services.ComentarioService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController 
@RequestMapping("/comentarios")
@CrossOrigin(origins = "*") // Libera o acesso para o front da Mônica
public class ComentarioController {

    private final ComentarioService comentarioService;

    public ComentarioController(ComentarioService comentarioService){
        this.comentarioService = comentarioService;
    }

    @GetMapping
    public ResponseEntity<List<Comentario>> listarTodos() {
        List<Comentario> comentarios = comentarioService.listarTodos();
        return ResponseEntity.status(HttpStatus.OK).body(comentarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Comentario> listarPorId(@PathVariable Long id) {
        Comentario comentario = comentarioService.listarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(comentario);
    }
    
    @GetMapping("/cifra/{idCifra}")
    public ResponseEntity<List<Comentario>> listarPorCifra(@PathVariable Long idCifra) {
        List<Comentario> comentarios = comentarioService.listarPorCifra(idCifra);
        return ResponseEntity.status(HttpStatus.OK).body(comentarios);
    }
    

    @PostMapping("/cifra/{idCifra}/usuario/{idUsuario}")
    public ResponseEntity<Comentario> inserir(@PathVariable Long idCifra, @PathVariable Long idUsuario, @RequestBody Comentario comentario) {
        Comentario novoComentario = comentarioService.inserir(idCifra, idUsuario, comentario);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoComentario);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Comentario> atualizar(@PathVariable Long id, @RequestBody Comentario comentario) {
        Comentario comentarioAtualizado = comentarioService.atualizar(id, comentario);
        return ResponseEntity.status(HttpStatus.OK).body(comentarioAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        comentarioService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
