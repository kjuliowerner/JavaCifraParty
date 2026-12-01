package com.cifraparty.cifraparty.resources;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cifraparty.cifraparty.entities.Comentario;
import com.cifraparty.cifraparty.services.ComentarioService;
import com.cifraparty.cifraparty.dtos.ComentarioRequestDTO;
import com.cifraparty.cifraparty.dtos.ComentarioResponseDTO;

import java.util.List;
import java.util.stream.Collectors;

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
    public ResponseEntity<List<ComentarioResponseDTO>> listarTodos() {
        List<ComentarioResponseDTO> comentarios = comentarioService.listarTodos()
                .stream()
                .map(ComentarioResponseDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(comentarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComentarioResponseDTO> listarPorId(@PathVariable Long id) {
        Comentario comentario = comentarioService.listarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(new ComentarioResponseDTO(comentario));
    }
    
    @GetMapping("/cifra/{idCifra}")
    public ResponseEntity<List<ComentarioResponseDTO>> listarPorCifra(@PathVariable Long idCifra) {
        List<ComentarioResponseDTO> comentarios = comentarioService.listarPorCifra(idCifra)
                .stream()
                .map(ComentarioResponseDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(comentarios);
    }

    @PostMapping("/cifra/{idCifra}/usuario/{idUsuario}")
    public ResponseEntity<ComentarioResponseDTO> inserir(
            @PathVariable Long idCifra, 
            @PathVariable Long idUsuario, 
            @RequestBody ComentarioRequestDTO dto) {
        
        // Converte o DTO para a entidade Comentario para enviar ao service
        Comentario comentario = new Comentario();
        comentario.setConteudoComentario(dto.getConteudoComentario());

        Comentario novoComentario = comentarioService.inserir(idCifra, idUsuario, comentario);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ComentarioResponseDTO(novoComentario));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ComentarioResponseDTO> atualizar(@PathVariable Long id, @RequestBody ComentarioRequestDTO dto) {
        Comentario comentario = new Comentario();
        comentario.setConteudoComentario(dto.getConteudoComentario());

        Comentario comentarioAtualizado = comentarioService.atualizar(id, comentario);
        return ResponseEntity.status(HttpStatus.OK).body(new ComentarioResponseDTO(comentarioAtualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        comentarioService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}