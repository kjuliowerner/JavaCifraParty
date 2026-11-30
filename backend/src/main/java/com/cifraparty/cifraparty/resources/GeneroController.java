package com.cifraparty.cifraparty.resources;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cifraparty.cifraparty.services.GeneroService;
import com.cifraparty.cifraparty.dtos.GeneroRequestDTO;
import com.cifraparty.cifraparty.dtos.GeneroResponseDTO;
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
import java.util.stream.Collectors;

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
    public ResponseEntity<List<GeneroResponseDTO>> listarTodos() {
        List<Genero> generos = generoService.listarTodos();
        List<GeneroResponseDTO> dtos = generos.stream()
                    .map(GeneroResponseDTO::new)
                    .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }
    
    // listar genero por id
    @GetMapping("/{id}")
    public ResponseEntity<GeneroResponseDTO> listarPorId(@PathVariable Long id) {
        Genero genero = generoService.listarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(new GeneroResponseDTO(genero));
    }

    // inserir genero
    @PostMapping
    public ResponseEntity<GeneroResponseDTO> inserir(@RequestBody GeneroRequestDTO dto) {
        Genero genero = new Genero();
        genero.setNomeGenero(dto.getNomeGenero());

        Genero novoGenero = generoService.inserir(genero);
        return ResponseEntity.status(HttpStatus.CREATED).body(new GeneroResponseDTO(novoGenero));
    }

    // atualizar genero
    @PutMapping("/{id}")
    public ResponseEntity<GeneroResponseDTO> atualizar(@PathVariable Long id, @RequestBody GeneroRequestDTO dto) {        
        Genero genero = new Genero();
        genero.setNomeGenero(dto.getNomeGenero());

        Genero generoAtualizado = generoService.atualizar(id, genero);
        return ResponseEntity.status(HttpStatus.OK).body(new GeneroResponseDTO(generoAtualizado));
    }

    // deletar genero
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        generoService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
