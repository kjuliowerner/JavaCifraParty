package com.cifraparty.cifraparty.resources;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cifraparty.cifraparty.services.UsuarioService;

import io.micrometer.core.ipc.http.HttpSender.Response;

import com.cifraparty.cifraparty.dtos.UsuarioRequestDTO;
import com.cifraparty.cifraparty.dtos.UsuarioResponseDTO;
import com.cifraparty.cifraparty.entities.Usuario;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.*;
import java.util.stream.Collectors;

@RestController 
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*") // Libera o acesso para o front da Mônica
public class UserController {

    private final UsuarioService usuarioService;

    public UserController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    // listar todos os usuarios

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> listarTodos() {
        List<Usuario> usuarios = usuarioService.listarTodosUsuarios();
        List<UsuarioResponseDTO> dtos = usuarios.stream()
                .map(UsuarioResponseDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    // listar usuario por id

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> listarPorId(@PathVariable Long id) {
        Usuario usuario = usuarioService.buscarUsuarioId(id);
        return ResponseEntity.status(HttpStatus.OK).body(new UsuarioResponseDTO(usuario));
    }

    // inserir novo user
    
    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> inserir(@RequestBody UsuarioRequestDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setNomeUsuario(dto.getNomeUsuario());
        usuario.setEmailUsuario(dto.getEmailUsuario());
        usuario.setSenhaUsuario(dto.getSenhaUsuario());
        usuario.setFotoPerfilUsuario(dto.getFotoPerfilUsuario());

        Usuario novoUsuario = usuarioService.inserir(usuario);

        return ResponseEntity.status(HttpStatus.CREATED).body(new UsuarioResponseDTO(novoUsuario));
    }

    // atualizar usuario
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> atualizar(@PathVariable Long id, @RequestBody UsuarioRequestDTO dto) {

        Usuario usuario = new Usuario();
        usuario.setNomeUsuario(dto.getNomeUsuario());
        usuario.setEmailUsuario(dto.getEmailUsuario());
        usuario.setSenhaUsuario(dto.getSenhaUsuario());
        usuario.setFotoPerfilUsuario(dto.getFotoPerfilUsuario());

        Usuario novoUsuario = usuarioService.atualizar(id, usuario);

        return ResponseEntity.status(HttpStatus.OK).body(new UsuarioResponseDTO(novoUsuario));
    }
    
    // deletar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        usuarioService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    // 6. Método de login do usuário
    @PostMapping("/login")
    public ResponseEntity<UsuarioResponseDTO> fazerLogin(@RequestBody UsuarioRequestDTO credentials) {
        try {
            Usuario credsEntidade = new Usuario();
            credsEntidade.setEmailUsuario(credentials.getEmailUsuario());
            credsEntidade.setSenhaUsuario(credentials.getSenhaUsuario());

            Usuario usuarioAutenticado = usuarioService.validarLoginUsuario(credsEntidade);
            return ResponseEntity.status(HttpStatus.OK).body(new UsuarioResponseDTO(usuarioAutenticado));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }
    }
}