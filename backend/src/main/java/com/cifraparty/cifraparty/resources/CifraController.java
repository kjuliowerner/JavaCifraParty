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
import com.cifraparty.cifraparty.dtos.CifraRequestDTO;
import com.cifraparty.cifraparty.dtos.CifraResponseDTO;
import com.cifraparty.cifraparty.entities.Cifra;

import java.util.List;
import java.util.stream.Collectors;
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
    public ResponseEntity<List<CifraResponseDTO>> listarTodos() {
        List<CifraResponseDTO> cifras = cifraService.listarTodos()
                .stream()
                .map(CifraResponseDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(cifras);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CifraResponseDTO> listarPorId(@PathVariable Long id) {
        Cifra cifra = cifraService.listarPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(new CifraResponseDTO(cifra));
    }

    @PostMapping("/musica/{idMusica}/usuario/{idUsuario}")
    public ResponseEntity<CifraResponseDTO> inserir(
            @PathVariable Long idMusica, 
            @PathVariable Long idUsuario, 
            @RequestBody CifraRequestDTO dto) {
        
        // Converte o RequestDTO para a entidade antes de enviar ao service (ou ajuste o service para aceitar o DTO)
        Cifra cifra = new Cifra();
        cifra.setConteudoCifra(dto.getConteudoCifra());
        cifra.setTomCifra(dto.getTomCifra());
        cifra.setVersaoCover(dto.getVersaoCover());

        Cifra novaCifra = cifraService.enviarCifraParaAnalise(idUsuario, idMusica, cifra);
        return ResponseEntity.status(HttpStatus.CREATED).body(new CifraResponseDTO(novaCifra));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CifraResponseDTO> atualizar(@PathVariable Long id, @RequestBody CifraRequestDTO dto) {
        Cifra cifra = new Cifra();
        cifra.setConteudoCifra(dto.getConteudoCifra());
        cifra.setTomCifra(dto.getTomCifra());
        cifra.setVersaoCover(dto.getVersaoCover());

        Cifra cifraAtualizada = cifraService.atualizarCifra(id, cifra);
        return ResponseEntity.status(HttpStatus.OK).body(new CifraResponseDTO(cifraAtualizada));
    }

    @PutMapping("/{id}/statusaprovar")
    public ResponseEntity<CifraResponseDTO> aprovarCifra(@PathVariable Long id) {
        Cifra cifraAprovada = cifraService.aprovarCifra(id);
        return ResponseEntity.status(HttpStatus.OK).body(new CifraResponseDTO(cifraAprovada));
    }

    @PutMapping("/{id}/statusreprovar")
    public ResponseEntity<CifraResponseDTO> reprovarCifra(@PathVariable Long id) {
        Cifra cifraReprovada = cifraService.reprovarCifra(id);
        return ResponseEntity.status(HttpStatus.OK).body(new CifraResponseDTO(cifraReprovada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        cifraService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}