package com.cifraparty.cifraparty.resources;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cifraparty.cifraparty.entities.Lista;
import com.cifraparty.cifraparty.services.ListaService;
import com.cifraparty.cifraparty.dtos.ListaRequestDTO;
import com.cifraparty.cifraparty.dtos.ListaResponseDTO;

import java.util.List;
import java.util.stream.Collectors;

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

    // Listar todas as listas
    @GetMapping
    public ResponseEntity<List<ListaResponseDTO>> listarTodas() {
        List<ListaResponseDTO> listas = listaService.listarTodos()
                .stream()
                .map(ListaResponseDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(listas);
    }

    // Listar lista por ID
    @GetMapping("/{id}")
    public ResponseEntity<ListaResponseDTO> listarPorId(@PathVariable Long id) {
        Lista lista = listaService.listarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(new ListaResponseDTO(lista));
    }

    // Listar listas por ID do usuário
    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<ListaResponseDTO>> listarPorUsuario(@PathVariable Long idUsuario) {
        List<ListaResponseDTO> listas = listaService.listarPorUsuario(idUsuario)
                .stream()
                .map(ListaResponseDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(listas);
    }

    // Criar nova lista
    @PostMapping("/usuario/{idUsuario}")
    public ResponseEntity<ListaResponseDTO> inserir(@PathVariable Long idUsuario, @RequestBody ListaRequestDTO dto) {
        Lista lista = new Lista();
        lista.setNomeLista(dto.getNomeLista());

        Lista novaLista = listaService.inserir(idUsuario, lista);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ListaResponseDTO(novaLista));
    }

    // Atualizar lista
    @PutMapping("/{id}")
    public ResponseEntity<ListaResponseDTO> atualizar(@PathVariable Long id, @RequestBody ListaRequestDTO dto) {
        Lista lista = new Lista();
        lista.setNomeLista(dto.getNomeLista());

        Lista listaAtualizada = listaService.atualizar(id, lista);
        return ResponseEntity.status(HttpStatus.OK).body(new ListaResponseDTO(listaAtualizada));
    }

    // Adicionar cifra na lista (ManyToMany)
    @PostMapping("/{idLista}/cifras/{idCifra}")
    public ResponseEntity<ListaResponseDTO> adicionarCifra(@PathVariable Long idLista, @PathVariable Long idCifra) {
        Lista listaAtualizada = listaService.adicionarCifra(idLista, idCifra);
        return ResponseEntity.status(HttpStatus.OK).body(new ListaResponseDTO(listaAtualizada));
    }

    // Remover cifra da lista (ManyToMany)
    @DeleteMapping("/{idLista}/cifras/{idCifra}")
    public ResponseEntity<ListaResponseDTO> removerCifra(@PathVariable Long idLista, @PathVariable Long idCifra) {
        Lista listaAtualizada = listaService.removerCifra(idLista, idCifra);
        return ResponseEntity.status(HttpStatus.OK).body(new ListaResponseDTO(listaAtualizada));
    }

    // Deletar lista
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        listaService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}