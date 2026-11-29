package com.cifraparty.cifraparty.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cifraparty.cifraparty.entities.Cifra;
import com.cifraparty.cifraparty.entities.Comentario;
import com.cifraparty.cifraparty.entities.Usuario;
import com.cifraparty.cifraparty.repositories.CifraRepository;
import com.cifraparty.cifraparty.repositories.ComentarioRepository;
import com.cifraparty.cifraparty.repositories.UsuarioRepository;

@Service 
public class ComentarioService {

    private final ComentarioRepository comentarioRepository;
    private final CifraRepository cifraRepository;
    private final UsuarioRepository usuarioRepository;

    public ComentarioService(ComentarioRepository comentarioRepository, CifraRepository cifraRepository,
            UsuarioRepository usuarioRepository) {
        this.comentarioRepository = comentarioRepository;
        this.cifraRepository = cifraRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // método listar todos os comentarios
    public List<Comentario> listarTodos(){
        return comentarioRepository.findAll();
    }

    // metodo para listar comentario por id
    public Comentario listarPorId(Long id){
        return comentarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Comentário não encontrado! ID: " + id));
    }

    // listar comentarios de um cifra especifica
    public List<Comentario> listarPorCifra(Long idCifra){

        Cifra cifra = cifraRepository.findById(idCifra).orElseThrow(() -> new RuntimeException("Cifra não encontrada! ID: " + idCifra));
        
        return comentarioRepository.findByCifra(cifra);
    }

    // inserir novo comentario em uma cifra vinculado à um usuário
    public Comentario inserir(Long idCifra, Long idUsuario, Comentario comentario){
        if (comentario == null){
            throw new RuntimeException("Os dados do comentário devem ser informados!");
        }

        if (comentario.getConteudoComentario() == null || comentario.getConteudoComentario().trim().isEmpty()){
            throw new RuntimeException("O contéudo do comentário não pode estar em branco!");
        }

        Cifra cifra = cifraRepository.findById(idCifra).orElseThrow(() -> new RuntimeException("Cifra não encontrada! ID: " + idCifra));

        Usuario usuario = usuarioRepository.findById(idUsuario).orElseThrow(() -> new RuntimeException("Usuário não encontrado! ID: " + idUsuario));

        comentario.setCifra(cifra);
        comentario.setUsuario(usuario);

        return comentarioRepository.save(comentario);
    }

    // atualizar comentario
    public Comentario atualizar(Long id, Comentario comentarioAtualizado){

        Comentario comentarioExistente = listarPorId(id);

        if (comentarioAtualizado == null || comentarioAtualizado.getConteudoComentario() == null || comentarioAtualizado.getConteudoComentario().trim().isEmpty()){
            throw new RuntimeException("O contéudo do comentário deve ser informado!");
        }

        comentarioExistente.setConteudoComentario(comentarioAtualizado.getConteudoComentario());

        return comentarioRepository.save(comentarioExistente);
    }

    // deletar comentario
    public void deletar(Long id){
        Comentario comentario = listarPorId(id);
        comentarioRepository.delete(comentario);
    }
}
