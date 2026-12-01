package com.cifraparty.cifraparty.resources;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cifraparty.cifraparty.entities.Avaliacao;
import com.cifraparty.cifraparty.services.AvaliacaoService;
import com.cifraparty.cifraparty.dtos.AvaliacaoRequestDTO;
import com.cifraparty.cifraparty.dtos.AvaliacaoResponseDTO;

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
@RequestMapping("/avaliacoes")
@CrossOrigin(origins = "*") // Libera o acesso para o front da Mônica
public class AvaliacaoController {

    private final AvaliacaoService avaliacaoService;

    public AvaliacaoController(AvaliacaoService avaliacaoService) {
        this.avaliacaoService = avaliacaoService;
    }

    @GetMapping
    public ResponseEntity<List<AvaliacaoResponseDTO>> listarTodos() {
        List<AvaliacaoResponseDTO> avaliacoes = avaliacaoService.listarTodos()
                .stream()
                .map(AvaliacaoResponseDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(avaliacoes);
    }

    // Buscar avaliacao por cifra e usuario (chave composta)
    @GetMapping("/cifra/{idCifra}/usuario/{idUsuario}")
    public ResponseEntity<AvaliacaoResponseDTO> listarPorId(@PathVariable Long idCifra, @PathVariable Long idUsuario) {
        Avaliacao avaliacao = avaliacaoService.listarPorId(idUsuario, idCifra);
        return ResponseEntity.status(HttpStatus.OK).body(new AvaliacaoResponseDTO(avaliacao));
    }

    @PostMapping("/cifra/{idCifra}/usuario/{idUsuario}")
    public ResponseEntity<AvaliacaoResponseDTO> inserir(
            @PathVariable Long idCifra, 
            @PathVariable Long idUsuario, 
            @RequestBody AvaliacaoRequestDTO dto) {
        
        Avaliacao avaliacao = new Avaliacao();
        avaliacao.setNotaAvaliacao(dto.getNotaAvaliacao());

        Avaliacao novaAvaliacao = avaliacaoService.inserir(idUsuario, idCifra, avaliacao);
        return ResponseEntity.status(HttpStatus.CREATED).body(new AvaliacaoResponseDTO(novaAvaliacao));
    }

    @PutMapping("/cifra/{idCifra}/usuario/{idUsuario}")
    public ResponseEntity<AvaliacaoResponseDTO> atualizar(
            @PathVariable Long idCifra, 
            @PathVariable Long idUsuario, 
            @RequestBody AvaliacaoRequestDTO dto) {
        
        Avaliacao avaliacao = new Avaliacao();
        avaliacao.setNotaAvaliacao(dto.getNotaAvaliacao());

        Avaliacao avaliacaoAtualizada = avaliacaoService.atualizar(idUsuario, idCifra, avaliacao);
        return ResponseEntity.status(HttpStatus.OK).body(new AvaliacaoResponseDTO(avaliacaoAtualizada));
    }

    @DeleteMapping("/cifra/{idCifra}/usuario/{idUsuario}")
    public ResponseEntity<Void> deletar(@PathVariable Long idCifra, @PathVariable Long idUsuario){
        avaliacaoService.deletar(idUsuario, idCifra);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}