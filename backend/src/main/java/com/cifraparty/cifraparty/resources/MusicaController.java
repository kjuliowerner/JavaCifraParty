package com.cifraparty.cifraparty.resources;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cifraparty.cifraparty.services.ArtistaService;
import com.cifraparty.cifraparty.services.CifraService;
import com.cifraparty.cifraparty.services.GeneroService;
import com.cifraparty.cifraparty.services.MusicaService;
import com.cifraparty.cifraparty.dtos.CifraResponseDTO;
import com.cifraparty.cifraparty.dtos.MusicaRequestDTO;
import com.cifraparty.cifraparty.dtos.MusicaResponseDTO;
import com.cifraparty.cifraparty.entities.Artista;
import com.cifraparty.cifraparty.entities.Genero;
import com.cifraparty.cifraparty.entities.Musica;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping("/musicas")
@CrossOrigin(origins = "*") // Libera o acesso para o front da Mônica
public class MusicaController {

    private final MusicaService musicaService;
    private final GeneroService generoService;
    private final ArtistaService artistaService;
    private final CifraService cifraService;

    public MusicaController(MusicaService musicaService, GeneroService generoService, ArtistaService artistaService, CifraService cifraService){
        this.musicaService = musicaService;
        this.generoService = generoService;
        this.artistaService = artistaService;
        this.cifraService = cifraService;
    }

    // método GET todos
    @GetMapping
    public ResponseEntity<List<MusicaResponseDTO>> listarTodos() {
        List<Musica> musicas = musicaService.listarTodos();
        List<MusicaResponseDTO> dtos = musicas.stream()
                .map(MusicaResponseDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    // método GET por id
    @GetMapping("/{id}")
    public ResponseEntity<MusicaResponseDTO> listarPorId(@PathVariable Long id) {
        Musica musica = musicaService.listarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(new MusicaResponseDTO(musica));
    }

    @GetMapping("/{id}/cifras")
    public ResponseEntity<List<CifraResponseDTO>> cifrasAprovadasPorMusica(@PathVariable Long id) {
        return ResponseEntity.ok(
            cifraService.listarAprovadasPorMusica(id)
                .stream().map(CifraResponseDTO::new).toList()
        );
    }

    // método POST
    @PostMapping
    public ResponseEntity<MusicaResponseDTO> inserir(@RequestBody MusicaRequestDTO dto) {
        Musica musica = new Musica();
        musica.setNomeMusica(dto.getNomeMusica());
        musica.setTomMusica(dto.getTomMusica());
        
        if (dto.getIdGeneros() != null && !dto.getIdGeneros().isEmpty()){
            List<Genero> generos = dto.getIdGeneros().stream()
                    .map(id -> generoService.listarPorId(id))
                    .collect(Collectors.toList());
            musica.setGeneros(generos);
        }

        if (dto.getIdArtistas() != null && !dto.getIdArtistas().isEmpty()){
            List<Artista> artistas = dto.getIdArtistas().stream()
                    .map(id -> artistaService.listarPorId(id))
                    .collect(Collectors.toList());
            musica.setArtistas(artistas);
        }

        Musica musicaSalva = musicaService.inserir(musica);
        return ResponseEntity.status(HttpStatus.CREATED).body(new MusicaResponseDTO(musicaSalva));
    }
    
    // método PUT
    @PutMapping("/{id}")
    public ResponseEntity<MusicaResponseDTO> atualizar(@PathVariable Long id, @RequestBody MusicaRequestDTO dto) {
        Musica musica = new Musica();
        musica.setNomeMusica(dto.getNomeMusica());
        musica.setTomMusica(dto.getTomMusica());
        
        if (dto.getIdGeneros() != null && !dto.getIdGeneros().isEmpty()){
            List<Genero> generos = dto.getIdGeneros().stream()
                    .map(idG -> generoService.listarPorId(idG))
                    .collect(Collectors.toList());
            musica.setGeneros(generos);
        }

        if (dto.getIdArtistas() != null && !dto.getIdArtistas().isEmpty()){
            List<Artista> artistas = dto.getIdArtistas().stream()
                    .map(idA -> artistaService.listarPorId(idA))
                    .collect(Collectors.toList());
            musica.setArtistas(artistas);
        }

        Musica musicaSalva = musicaService.atualizar(id, musica);
        return ResponseEntity.status(HttpStatus.OK).body(new MusicaResponseDTO(musicaSalva));
    }

    // método DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        musicaService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
