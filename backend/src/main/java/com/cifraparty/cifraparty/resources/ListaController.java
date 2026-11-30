package com.cifraparty.cifraparty.resources;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cifraparty.cifraparty.entities.Lista;
import com.cifraparty.cifraparty.services.ListaService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController 
@RequestMapping("/listas")
@CrossOrigin(origins = "*") // Libera o acesso para o front da Mônica
public class ListaController {

    private final ListaService listaService;

    public ListaController(ListaService listaService) {
        this.listaService = listaService;
    }

    // listar todas as listas
    @GetMapping
    public ResponseEntity<List<Lista>> listarTodas() {
        List<Lista> listas = listaService.listarTodos();
        return ResponseEntity.status(HttpStatus.OK).body(listas);
    }

    // listar lista por id
    @GetMapping("/{id}")
    public ResponseEntity<Lista> listarPorId(@PathVariable Long id) {
        Lista lista = listaService.listarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(lista);
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<Lista>> listarPorUsuario(@PathVariable Long idUsuario) {
        List<Lista> listas = listaService.listarPorUsuario(idUsuario);
        return ResponseEntity.status(HttpStatus.OK).body(listas);
    }

    // criar nova lista
    @PostMapping("/usuario/{idUsuario}/listas")
    public ResponseEntity<Lista> inserir(@PathVariable Long idUsuario, @RequestBody Lista lista) {
        Lista novaLista = listaService.inserir(idUsuario, lista);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaLista);
    }

    // atualizar lista
    @PutMapping("/{id}")
    public ResponseEntity<Lista> atualizar(@PathVariable Long id, @RequestBody Lista lista) {
        Lista listaAtualizada = listaService.atualizar(id, lista);
        return ResponseEntity.status(HttpStatus.OK).body(listaAtualizada);
    }

    // adicionar cifra na lista (ManyToMany)
    @PostMapping("/{idLista}/cifras/{idCifra}")
    public ResponseEntity<Lista> adicionarCifra(@PathVariable Long idLista, @PathVariable Long idCifra) {
        Lista listaAtualizada = listaService.adicionarCifra(idLista, idCifra);
        return ResponseEntity.status(HttpStatus.OK).body(listaAtualizada);
    }

    // remover cifra da lista (ManyToMany)
    @DeleteMapping("/{idLista}/cifras/{idCifra}")
    public ResponseEntity<Lista> removerCifra(@PathVariable Long idLista, @PathVariable Long idCifra) {
        Lista listaAtualizada = listaService.removerCifra(idLista, idCifra);
        return ResponseEntity.status(HttpStatus.OK).body(listaAtualizada);
    }

    // deletar lista
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        listaService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    
}
