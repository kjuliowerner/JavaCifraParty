package com.cifraparty.cifraparty.resources;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cifraparty.cifraparty.dtos.ArtistaRequestDTO;
import com.cifraparty.cifraparty.dtos.ArtistaResponseDTO;
import com.cifraparty.cifraparty.entities.Artista;
import com.cifraparty.cifraparty.entities.Genero;
import com.cifraparty.cifraparty.services.ArtistaService;
import com.cifraparty.cifraparty.services.GeneroService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@RestController 
@RequestMapping("/artistas")
@CrossOrigin(origins = "*") // Libera o acesso para o front da Mônica
public class ArtistaController {

    private final ArtistaService artistaService;
    private final GeneroService generoService;

    public ArtistaController(ArtistaService artistaService, GeneroService generoService){
        this.artistaService = artistaService;
        this.generoService = generoService;
    }

    // metodo GET
    @GetMapping
    public ResponseEntity<List<ArtistaResponseDTO>> listarTodos() {
        List<Artista> artistas = artistaService.listarTodos();
        List<ArtistaResponseDTO> dtos = artistas.stream()
                .map(ArtistaResponseDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    // metodo GET por ID
    @GetMapping("/{id}")
    public ResponseEntity<ArtistaResponseDTO> listarPorId(@PathVariable Long id) {
        Artista artista = artistaService.listarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(new ArtistaResponseDTO(artista));
    }

    // metodo POST
    @PostMapping
    public ResponseEntity<ArtistaResponseDTO> inserir(@RequestBody ArtistaRequestDTO dto) {
        Artista novoArtista = new Artista();
        novoArtista.setNomeArtista(dto.getNomeArtista());
        novoArtista.setFotoArtista(dto.getFotoArtista());
        
        if (dto.getIdGeneros() != null && !dto.getIdGeneros().isEmpty()){
            List<Genero> generos = dto.getIdGeneros().stream()
                    .map(id -> generoService.listarPorId(id))
                    .collect(Collectors.toList());
            novoArtista.setGeneros(generos);
        }

        Artista artistaSalvo = artistaService.inserir(novoArtista);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ArtistaResponseDTO(artistaSalvo));
    }

    // metodo PUT
    @PutMapping("/{id}")
    public ResponseEntity<ArtistaResponseDTO> atualizar(@PathVariable Long id, @RequestBody ArtistaRequestDTO dto) {
        Artista artistaAtualizado = new Artista();
        artistaAtualizado.setNomeArtista(dto.getNomeArtista());
        artistaAtualizado.setFotoArtista(dto.getFotoArtista());

        if (dto.getIdGeneros() != null && !dto.getIdGeneros().isEmpty()){
            List<Genero> generos = dto.getIdGeneros().stream()
                    .map(idG -> generoService.listarPorId(idG))
                    .collect(Collectors.toList());
            artistaAtualizado.setGeneros(generos);
        }

        Artista artistaSalvo = artistaService.atualizar(id, artistaAtualizado);
        return ResponseEntity.status(HttpStatus.OK).body(new ArtistaResponseDTO(artistaSalvo));
    }

    // metodo DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        artistaService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
