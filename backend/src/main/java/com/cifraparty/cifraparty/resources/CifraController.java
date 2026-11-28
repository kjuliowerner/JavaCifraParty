package com.cifraparty.cifraparty.resources;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cifraparty.cifraparty.services.CifraService;

import com.cifraparty.cifraparty.entities.Cifra;
import com.cifraparty.cifraparty.enums.StatusCifra;

import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/cifras")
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
    @PostMapping("/musica/{idMusica}")
    public ResponseEntity<Cifra> inserir(@PathVariable Long idMusica, @RequestBody Cifra cifra) {
        Cifra novaCifra = cifraService.inserir(idMusica, cifra);      
        return ResponseEntity.status(HttpStatus.CREATED).body(novaCifra);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cifra> atualizar(@PathVariable Long id, @RequestBody Cifra cifra) {
        Cifra cifraAtualizada = cifraService.atualizarCifra(id, cifra);
        return ResponseEntity.status(HttpStatus.OK).body(cifraAtualizada);
    }

    // Adicionado o endpoint de moderação/status para o Admin
    @PatchMapping("/{id}/status")
    public ResponseEntity<Cifra> alterarStatus(@PathVariable Long id, @RequestParam StatusCifra novoStatus) {
        Cifra cifraAtualizada = cifraService.alterarStatus(id, novoStatus);
        return ResponseEntity.status(HttpStatus.OK).body(cifraAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        cifraService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}