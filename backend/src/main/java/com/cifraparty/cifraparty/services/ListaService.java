package com.cifraparty.cifraparty.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cifraparty.cifraparty.entities.Cifra;
import com.cifraparty.cifraparty.entities.Lista;
import com.cifraparty.cifraparty.entities.Usuario;
import com.cifraparty.cifraparty.repositories.CifraRepository;
import com.cifraparty.cifraparty.repositories.ListaRepository;
import com.cifraparty.cifraparty.repositories.UsuarioRepository;

@Service 
public class ListaService {

    private final ListaRepository listaRepository;
    private final UsuarioRepository usuarioRepository;
    private final CifraRepository cifraRepository;

    public ListaService(ListaRepository listaRepository, UsuarioRepository usuarioRepository,
            CifraRepository cifraRepository) {
        this.listaRepository = listaRepository;
        this.usuarioRepository = usuarioRepository;
        this.cifraRepository = cifraRepository;
    }

    // listar todas as listas
    public List<Lista> listarTodos(){
        return listaRepository.findAll();
    }

    // listar lista por id
    public Lista listarPorId(Long id){
        return listaRepository.findById(id).orElseThrow(() -> new RuntimeException("Lista não encontrada! ID: " + id));
    }

    // listar listas por usuario
    public List<Lista> listarPorUsuario(Long idUsuario){
        Usuario usuario = usuarioRepository.findById(idUsuario).orElseThrow(() -> new RuntimeException("Usuário não encontrado! ID: " + idUsuario));
        return listaRepository.findByUsuario(usuario);
    }

    public Lista inserir(Long idUsuario, Lista lista){

        if (lista == null || lista.getNomeLista() == null || lista.getNomeLista().trim().isEmpty()){
            throw new RuntimeException("Os dados da lista devem ser informados!");
        }

        Usuario usuario = usuarioRepository.findById(idUsuario).orElseThrow(() -> new RuntimeException("Usuário não encontrado! ID: " + idUsuario));
        
        lista.setUsuario(usuario);

        return listaRepository.save(lista);
    }

    // atualizar lista
    public Lista atualizar(Long id, Lista listaAtualizada){

        Lista listaExistente = listarPorId(id);

        if (listaAtualizada == null || listaAtualizada.getNomeLista() == null || listaAtualizada.getNomeLista().trim().isEmpty()){
            throw new RuntimeException("O nome da lista não pode estar em branco!");
        }

        listaExistente.setNomeLista(listaAtualizada.getNomeLista());

        return listaRepository.save(listaExistente);
    }

    // adicionar cifra na lista
    public Lista adicionarCifra(Long idLista, Long idCifra) {
        Lista lista = listarPorId(idLista);
        Cifra cifra = cifraRepository.findById(idCifra)
                .orElseThrow(() -> new RuntimeException("Cifra não encontrada com o ID: " + idCifra));

        if (lista.getCifras().contains(cifra)){
            throw new RuntimeException("Esta cifra já existe nessa lista!");
        }

        lista.getCifras().add(cifra);

        return listaRepository.save(lista);
    }

    // remover cifra da lista
    public Lista removerCifra(Long idLista, Long idCifra) {
        Lista lista = listarPorId(idLista);
        Cifra cifra = cifraRepository.findById(idCifra)
                .orElseThrow(() -> new RuntimeException("Cifra não encontrada com o ID: " + idCifra));

        if (!lista.getCifras().contains(cifra)){
            throw new RuntimeException("Esta cifra já não existe nessa lista!");
        }
                
        lista.getCifras().remove(cifra);

        return listaRepository.save(lista);
    } 

    // deletar
    public void deletar(Long id) {
        Lista lista = listarPorId(id);
        listaRepository.delete(lista);
    }
}
