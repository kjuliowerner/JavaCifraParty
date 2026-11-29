package com.cifraparty.cifraparty.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cifraparty.cifraparty.entities.Avaliacao;
import com.cifraparty.cifraparty.entities.AvaliacaoId;
import com.cifraparty.cifraparty.entities.Cifra;
import com.cifraparty.cifraparty.entities.Usuario;
import com.cifraparty.cifraparty.repositories.AvaliacaoRepository;
import com.cifraparty.cifraparty.repositories.CifraRepository;
import com.cifraparty.cifraparty.repositories.UsuarioRepository;

@Service 
public class AvaliacaoService {

    private final AvaliacaoRepository avaliacaoRepository;
    private final CifraRepository cifraRepository;
    private final UsuarioRepository usuarioRepository;

    public AvaliacaoService(AvaliacaoRepository avaliacaoRepository, CifraRepository cifraRepository,
            UsuarioRepository usuarioRepository) {
        this.avaliacaoRepository = avaliacaoRepository;
        this.cifraRepository = cifraRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // listar todas as avaliações
    public List<Avaliacao> listarTodos(){
        return avaliacaoRepository.findAll();
    }

    // listar por id (chave composta)
    public Avaliacao listarPorId(Long idUsuario, Long idCifra){

        Usuario usuario = usuarioRepository.findById(idUsuario).orElseThrow(() -> new RuntimeException("Usuário não encontrado! ID: " + idUsuario));

        Cifra cifra = cifraRepository.findById(idCifra).orElseThrow(() -> new RuntimeException("Cifra não encontrada! ID: " + idCifra));

        AvaliacaoId idComposto = new AvaliacaoId(idUsuario, idCifra);

        return avaliacaoRepository.findById(idComposto).orElseThrow(() -> new RuntimeException("Avaliação não encontrada para este usuário nesta cifra!"));
    }

    // inserir nova avaliacao
    public Avaliacao inserir(Long idUsuario, Long idCifra, Avaliacao avaliacao){

        if (avaliacao == null || avaliacao.getNotaAvaliacao() == null){
            throw new RuntimeException("A nota da avaliação deve ser informada!");
        }

        if (avaliacao.getNotaAvaliacao() < 1 || avaliacao.getNotaAvaliacao() > 5){
            throw new RuntimeException("A nota da avaliação deve ser um valor entre 1 e 5!");
        }

        Usuario usuario = usuarioRepository.findById(idUsuario).orElseThrow(() -> new RuntimeException("Usuário não encontrado! ID: " + idUsuario));

        Cifra cifra = cifraRepository.findById(idCifra).orElseThrow(() -> new RuntimeException("Cifra não encontrada! ID: " + idCifra));

        AvaliacaoId idComposto = new AvaliacaoId(idUsuario, idCifra);
        if (avaliacaoRepository.existsById(idComposto)){
            throw new RuntimeException("Este usuário já avaliou esta cifra!");
        }

        avaliacao.setUsuario(usuario);
        avaliacao.setCifra(cifra);

        return avaliacaoRepository.save(avaliacao);
    }

    // atualizar nota de avaliacao existente
    public Avaliacao atualizar(Long idUsuario, Long idCifra, Avaliacao avaliacao){

        Avaliacao avaliacaoExistente = listarPorId(idUsuario, idCifra);

        if (avaliacao == null || avaliacao.getNotaAvaliacao() == null){
            throw new RuntimeException("A nota da avaliação deve ser informada!");
        }

        if (avaliacao.getNotaAvaliacao() < 1 || avaliacao.getNotaAvaliacao() > 5){
            throw new RuntimeException("A nota da avaliação deve ser um valor entre 1 e 5!");
        }

        avaliacaoExistente.setNotaAvaliacao(avaliacao.getNotaAvaliacao());

        return avaliacaoRepository.save(avaliacaoExistente);
    }

    // deletar avaliacao
    public void deletar(Long idUsuario, Long idCifra){
        Avaliacao avaliacao = listarPorId(idUsuario, idCifra);
        avaliacaoRepository.delete(avaliacao);
    }
}
