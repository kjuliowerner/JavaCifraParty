package com.cifraparty.cifraparty.resources;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cifraparty.cifraparty.services.UsuarioService;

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
    public ResponseEntity<List<Usuario>> listarTodos() {
        List<Usuario> usuarios = usuarioService.listarTodosUsuarios();
        return ResponseEntity.status(HttpStatus.OK).body(usuarios);
    }

    // listar usuario por id

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> listarPorId(@PathVariable Long id) {
        Usuario usuario = usuarioService.buscarUsuarioId(id);
        return ResponseEntity.status(HttpStatus.OK).body(usuario);
    }

    // inserir novo user
    
    @PostMapping
    public ResponseEntity<Usuario> inserir(@RequestBody Usuario usuario) {
        Usuario novoUsuario = usuarioService.inserir(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoUsuario);
    }

    // atualizar usuario
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> atualizar(@PathVariable Long id, @RequestBody Usuario usuario) {
        Usuario usuarioAtualizado = usuarioService.atualizar(id, usuario);
        return ResponseEntity.status(HttpStatus.OK).body(usuarioAtualizado);
    }
    
    // deletar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        usuarioService.deletar(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    // método de login user
    @PostMapping("/login")
    public ResponseEntity<Usuario> fazerLogin(@RequestBody Usuario credentials) {
        try {
            Usuario usuarioAutenticado = usuarioService.validarLoginUsuario(credentials);
            return ResponseEntity.status(HttpStatus.OK).body(usuarioAutenticado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }
    }
}