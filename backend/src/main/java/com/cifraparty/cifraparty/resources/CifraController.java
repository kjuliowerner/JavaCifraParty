package com.cifraparty.cifraparty.resources;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cifraparty.cifraparty.services.CifraService;

import io.micrometer.core.ipc.http.HttpSender.Response;

import com.cifraparty.cifraparty.entities.Cifra;
import com.cifraparty.cifraparty.enums.StatusCifra;

import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/cifras")
@CrossOrigin(origins = "*") // Libera o acesso para o front da Mônica
public class CifraController {

    private final CifraService cifraService;

    public CifraController(CifraService cifraService){
        this.cifraService = cifraService;
    }

    @GetMapping
    public ResponseEntity<List<Cifra>> listarTodos() {
        List<Cifra> cifras = cifraService.listarTodos();
        return ResponseEntity.status(HttpStatus.OK).body(cifras);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cifra> listarPorId(@PathVariable Long id) {
        Cifra cifra = cifraService.listarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(cifra);
    }

    // Corrigido para receber o idMusica via URL
    @PostMapping("/musica/{idMusica}/usuario/{idUsuario}")
    public ResponseEntity<Cifra> inserir(@PathVariable Long idMusica, @PathVariable Long idUsuario, @RequestBody Cifra cifra) {
        Cifra novaCifra = cifraService.enviarCifraParaAnalise(idUsuario, idMusica, cifra);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaCifra);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cifra> atualizar(@PathVariable Long id, @RequestBody Cifra cifra) {
        Cifra cifraAtualizada = cifraService.atualizarCifra(id, cifra);
        return ResponseEntity.status(HttpStatus.OK).body(cifraAtualizada);
    }

    // Novo endpoint adicionado para o Admin aprovar a cifra
    @PutMapping("/{id}/statusaprovar")
    public ResponseEntity<Cifra> aprovarCifra(@PathVariable Long id) {
        Cifra cifraAprovada = cifraService.aprovarCifra(id);
        return ResponseEntity.status(HttpStatus.OK).body(cifraAprovada);
    }

    // novo endpoint para o admin rejeitar a cifra
    @PutMapping("/{id}/statusreprovar")
    public ResponseEntity<Cifra> reprovarCifra(@PathVariable Long id) {
        Cifra cifraReprovada = cifraService.reprovarCifra(id);
        return ResponseEntity.status(HttpStatus.OK).body(cifraReprovada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        cifraService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}