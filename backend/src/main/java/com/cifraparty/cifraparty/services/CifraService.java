package com.cifraparty.cifraparty.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.cifraparty.cifraparty.repositories.CifraRepository;
import com.cifraparty.cifraparty.repositories.MusicaRepository;
import com.cifraparty.cifraparty.repositories.UsuarioRepository;
import com.cifraparty.cifraparty.entities.Cifra;
import com.cifraparty.cifraparty.entities.Musica;
import com.cifraparty.cifraparty.entities.Usuario;
import com.cifraparty.cifraparty.enums.StatusCifra;

@Service 
public class CifraService {

    private final CifraRepository cifraRepository;
    private final MusicaRepository musicaRepository;
    private final UsuarioRepository usuarioRepository;

    public CifraService(CifraRepository cifraRepository, MusicaRepository musicaRepository, UsuarioRepository usuarioRepository){
        this.cifraRepository = cifraRepository;
        this.musicaRepository = musicaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // listar todos as cifras
    public List<Cifra> listarTodos(){
        return cifraRepository.findAll();
    }

    // listar cifra por id
    public Cifra listarPorId(Long id){
        return cifraRepository.findById(id).orElseThrow(() -> new RuntimeException("Cifra não encontrada com o ID: " + id));
    }

    public List<Cifra> listarAprovadasPorMusica(Long idMusica){

        Musica musica = musicaRepository.findById(idMusica).orElseThrow(() -> new RuntimeException("Música não encontrada com o ID: " + idMusica));

        return cifraRepository.findByMusica(musica).stream()
            .filter(cifra -> cifra.getStatusCifra() == StatusCifra.APROVADO)
            .collect(Collectors.toList());
    }

    // inserir nova cifra
    public Cifra enviarCifraParaAnalise(Long idUsuario, Long idMusica, Cifra cifra){

        if (cifra == null){
            throw new RuntimeException("Os dados da cifra devem ser informados!");
        }

        Musica musicaBuscada = validarMusica(idMusica);

        // valida se o usuario autor realmente existe
        Usuario usuario = usuarioRepository.findById(idUsuario).orElseThrow(() -> new RuntimeException("Usuário não encontrado com o ID: " + idUsuario));
        
        if (cifra.getConteudoCifra() == null || cifra.getConteudoCifra().trim().isEmpty()){
            throw new RuntimeException("O campo da cifra não pode estar em branco!");
        }

        if (cifra.getTomCifra() == null || cifra.getTomCifra().trim().isEmpty()){
            throw new RuntimeException("O campo do tom da cifra não pode estar em branco!");
        }

        if (cifra.getLinkYoutubeCifra() != null){
            if (cifra.getLinkYoutubeCifra().trim().isEmpty()){
                throw new RuntimeException("Não é possível anexar um link do youtube em branco!");
            }
        }

        if (cifra.getVersaoCover() != null && !cifra.getVersaoCover().trim().isEmpty()){
            cifraRepository.findByVersaoCover(cifra.getVersaoCover()).forEach(outraCifra -> {
                if (outraCifra.getConteudoCifra().equals(cifra.getConteudoCifra())){
                    throw new RuntimeException("O cover de '" + cifra.getVersaoCover() + "' desta cifra já está registrado!");
                }
            });
        }

        cifraRepository.findByConteudoCifra(cifra.getConteudoCifra()).ifPresent(outraCifra -> {
            throw new RuntimeException("Já existe outra cifra registrada com esse conteúdo!");
        });

        cifra.setStatusCifra(StatusCifra.PENDENTE);
        cifra.setMusica(musicaBuscada);
        cifra.setUsuario(usuario);
        
        return cifraRepository.save(cifra);
    }

    // método para validar musica da cifra
    public Musica validarMusica(Long idMusica){
        if (idMusica == null){
            throw new RuntimeException("O ID da música deve ser informado para cadastrar uma cifra!");
        }

        return musicaRepository.findById(idMusica).orElseThrow(() -> new RuntimeException("Música não encontrada com o ID: " + idMusica));
    }

    // método para atualizar cifra
    public Cifra atualizarCifra(Long id, Cifra cifra){
        if (cifra == null){
            throw new RuntimeException("Os dados da cifra devem ser informados!");
        }

        Cifra cifraExistente = listarPorId(id);

        if (cifra.getConteudoCifra() == null || cifra.getConteudoCifra().trim().isEmpty()){
            throw new RuntimeException("O campo da cifra não pode estar em branco!");
        }

        if (cifra.getTomCifra() == null || cifra.getTomCifra().trim().isEmpty()){
            throw new RuntimeException("O campo do tom da cifra não pode estar em branco!");
        }

        if (cifra.getLinkYoutubeCifra() != null){
            if (cifra.getLinkYoutubeCifra().trim().isEmpty()){
                throw new RuntimeException("Não é possível anexar um link do youtube em branco!");
            }
        }

        if (cifra.getVersaoCover() != null && !cifra.getVersaoCover().trim().isEmpty()){
            cifraRepository.findByVersaoCoverAndIdCifraPKNot(cifra.getVersaoCover(), id).forEach(outraCifra ->{
                if (outraCifra.getConteudoCifra().equals(cifra.getConteudoCifra())){
                    throw new RuntimeException("O cover de '" + cifra.getVersaoCover() + "' desta cifra já está registrado!");
                }
            });
        }

        cifraRepository.findByConteudoCifraAndIdCifraPKNot(cifra.getConteudoCifra(), id).ifPresent(outraCifra ->{
            throw new RuntimeException("Já existe outra cifra registrada com esse conteúdo!");
        });

        cifraExistente.setConteudoCifra(cifra.getConteudoCifra());
        cifraExistente.setTomCifra(cifra.getTomCifra() != null ? cifra.getTomCifra().trim() : null);
        cifraExistente.setLinkYoutubeCifra(cifra.getLinkYoutubeCifra() != null ? cifra.getLinkYoutubeCifra().trim() : null);
        cifraExistente.setVersaoCover(cifra.getVersaoCover() != null ? cifra.getVersaoCover().trim() : null);
        cifraExistente.setStatusCifra(StatusCifra.PENDENTE);

        return cifraRepository.save(cifraExistente);
    }

    // método para aprovar cifra
    public Cifra aprovarCifra(Long id){
        Cifra cifra = listarPorId(id);

        cifra.setStatusCifra(StatusCifra.APROVADO);
        return cifraRepository.save(cifra);
    }

    // método para rejeitar cifra
    public Cifra reprovarCifra(Long id){
        Cifra cifra = listarPorId(id);

        cifra.setStatusCifra(StatusCifra.REJEITADO);
        return cifraRepository.save(cifra);
    }

    // método deletar cifra
    public void deletar(Long id){
        Cifra cifra = listarPorId(id);
        cifraRepository.delete(cifra);
    }
}
