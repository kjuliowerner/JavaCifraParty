package com.cifraparty.cifraparty.services;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.cifraparty.cifraparty.repositories.UsuarioRepository;
import com.cifraparty.cifraparty.entities.Usuario;
import com.cifraparty.cifraparty.enums.TipoUsuario;

import java.util.List;

@Service 
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    // listar todos os users
    public List<Usuario> listarTodosUsuarios(){
        return usuarioRepository.findAll();
    }

    // inserir novo user

    public Usuario inserir(Usuario usuario){

        if (usuario == null){
            throw new RuntimeException("Os dados do usuário devem ser informados!");
        }

        // validação de campos em branco
    
        if (usuario.getNomeUsuario() == null || usuario.getNomeUsuario().trim().isEmpty()){
            throw new RuntimeException("O nome do usuário não pode estar em branco!");  
        }

        if (usuario.getEmailUsuario() == null || usuario.getEmailUsuario().trim().isEmpty()){
            throw new RuntimeException("O e-mail do usuário não pode estar em branco!");
        }

        if (usuario.getSenhaUsuario() == null || usuario.getSenhaUsuario().trim().isEmpty()){
            throw new RuntimeException("A senha do usuário não pode estar em branco!");
        }

        if (usuario.getSenhaUsuario().length() < 6){
            throw new RuntimeException("A senha deve ter pelo menos 6 dígitos!");
        }

        usuarioRepository.findByEmailUsuario(usuario.getEmailUsuario()).ifPresent(usuarioExistente -> {
            throw new RuntimeException("Um usuário já está cadastrado com esse e-mail!");
        });

        usuario.setTipoUsuario(TipoUsuario.ROLE_COMUM);

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        usuario.setSenhaUsuario(encoder.encode(usuario.getSenhaUsuario()));

        return usuarioRepository.save(usuario);
    }

    // buscar user por id

    public Usuario buscarUsuarioId(Long id){

        return usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Usuário não encontrado! ID: " + id));
    }

    // atualizar os dados de um user existente

    public Usuario atualizar(Long id, Usuario usuarioAtualizado){

        if (usuarioAtualizado == null){
            throw new RuntimeException("Os dados atualizados do usuário devem ser informados!");
        }

        Usuario usuarioExistente = buscarUsuarioId(id);

        if (usuarioAtualizado.getNomeUsuario() == null || usuarioAtualizado.getNomeUsuario().trim().isEmpty()){
            throw new RuntimeException("O campo do nome do usuário não pode estar em branco!");
        }
        
        if (usuarioAtualizado.getEmailUsuario() == null || usuarioAtualizado.getEmailUsuario().trim().isEmpty()){
            throw new RuntimeException("O campo do e-mail do usuário não pode estar em branco!");
        }

        usuarioRepository.findByEmailUsuario(usuarioAtualizado.getEmailUsuario()).ifPresent(outroUsuario -> {
            if (!outroUsuario.getIdUsuarioPK().equals(id)){
                throw new RuntimeException("Este e-mail já está sendo utilizado por outro usuário!");
            }
        });

        if (usuarioAtualizado.getSenhaUsuario() == null || usuarioAtualizado.getSenhaUsuario().trim().isEmpty()){
            throw new RuntimeException("O campo da senha do usuário não pode estar em branco!");
        }

        if (usuarioAtualizado.getSenhaUsuario().length() < 6){
            throw new RuntimeException("A senha deve ter ao menos 6 dígitos!");
        }

        usuarioExistente.setNomeUsuario(usuarioAtualizado.getNomeUsuario());
        usuarioExistente.setEmailUsuario(usuarioAtualizado.getEmailUsuario());
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        usuarioExistente.setSenhaUsuario(encoder.encode(usuarioAtualizado.getSenhaUsuario()));

        return usuarioRepository.save(usuarioExistente);
    }

    // método para validar login
    public Usuario validarLoginUsuario(Usuario credentials){

        if (credentials == null){
            throw new RuntimeException("É necessário enviar as informações de login do usuário!");
        }

        if (credentials.getEmailUsuario() == null || credentials.getEmailUsuario().trim().isEmpty()){
            throw new RuntimeException("O campo do e-mail do usuário não pode estar em branco!");
        }

        if (credentials.getSenhaUsuario() == null || credentials.getSenhaUsuario().trim().isEmpty()) {
            throw new RuntimeException("A senha não pode estar em branco!");
        }

        Usuario usuarioExistente = usuarioRepository.findByEmailUsuario(credentials.getEmailUsuario()).orElseThrow(() -> new RuntimeException("E-mail ou senha inválidos!"));

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        boolean senhaValida = encoder.matches(credentials.getSenhaUsuario(), usuarioExistente.getSenhaUsuario());

        if (!senhaValida){
            throw new RuntimeException("E-mail ou senha inválidos!");
        }

        return usuarioExistente;
    }

    // deletar user existente

    public void deletar(Long id){
    
        Usuario usuario = buscarUsuarioId(id);

        usuarioRepository.delete(usuario);
    }
}
