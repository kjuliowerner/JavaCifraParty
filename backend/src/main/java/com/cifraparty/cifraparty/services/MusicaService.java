package com.cifraparty.cifraparty.services;

import org.springframework.stereotype.Service;

import com.cifraparty.cifraparty.repositories.ArtistaRepository;
import com.cifraparty.cifraparty.repositories.GeneroRepository;
import com.cifraparty.cifraparty.repositories.MusicaRepository;
import com.cifraparty.cifraparty.entities.Artista;
import com.cifraparty.cifraparty.entities.Genero;
import com.cifraparty.cifraparty.entities.Musica;

import java.util.ArrayList;
import java.util.List;

@Service 
public class MusicaService {

    private final ArtistaRepository artistaRepository;
    private final MusicaRepository musicaRepository;
    private final GeneroRepository generoRepository;

    public MusicaService(MusicaRepository musicaRepository, ArtistaRepository artistaRepository, GeneroRepository generoRepository){
        this.musicaRepository = musicaRepository;
        this.artistaRepository = artistaRepository;
        this.generoRepository = generoRepository;
    }

    // metodo listar todos
    public List<Musica> listarTodos(){
        return musicaRepository.findAll();
    }

    // metodo listar por id
    public Musica listarPorId(Long id){
        return musicaRepository.findById(id).orElseThrow(() -> new RuntimeException("Música não encontrada com o ID: " + id));
    }

    // metodo inserir
    public Musica inserir(Musica musica){

        if (musica == null){
            throw new RuntimeException("Os dados da música devem ser informados!");
        }
        
        if (musica.getNomeMusica() == null || musica.getNomeMusica().trim().isEmpty()){
            throw new RuntimeException("O campo do nome da música não pode estar em branco!");
        }

        if (musica.getTomMusica() == null || musica.getTomMusica().trim().isEmpty()){
            throw new RuntimeException("O campo do tom original da música não pode estar em branco!");
        }

        // valida se os artistas existem no banco de dados
        List<Artista> artistasValidados = validarArtistas(musica.getArtistas());

        // valida se os generos existem no banco de dados
        List<Genero> generosValidados = validarGeneros(musica.getGeneros());

        // verifica se algum desses artistas já possui música com esse nome
        for (Artista artista : artistasValidados){
            if (musicaRepository.existsByNomeMusicaIgnoreCaseAndArtistas_IdArtistaPK(musica.getNomeMusica().trim(), artista.getIdArtistaPK())){
                throw new RuntimeException("O artista '" + artista.getNomeArtista() + "' já possui uma música com o nome '" + musica.getNomeMusica() + "'!");
            }
        }

        musica.setArtistas(artistasValidados);
        musica.setGeneros(generosValidados);
        return musicaRepository.save(musica);
    }

    // validar artistas
    public List<Artista> validarArtistas(List<Artista> artistas){
        if (artistas == null || artistas.isEmpty()){
            throw new RuntimeException("É necessário ter ao menos 1 artista vinculado à uma música!");
        }

        List<Artista> artistasValidados = new ArrayList<>();

        for (Artista a : artistas){
            if (a.getIdArtistaPK() == null){
                throw new RuntimeException("O ID do artista deve ser informado!");
            }
            Artista artistaBanco = artistaRepository.findById(a.getIdArtistaPK()).orElseThrow(() -> new RuntimeException("Artista não encontrado com o ID: " + a.getIdArtistaPK()));
            artistasValidados.add(artistaBanco);
        }
        return artistasValidados;
    }

    // validar generos
    public List<Genero> validarGeneros(List<Genero> generos){
        if (generos == null || generos.isEmpty()){
            throw new RuntimeException("É necessário ter ao menos 1 gênero vinculado à uma música!");
        }

        List<Genero> generosValidados = new ArrayList<>();

        for (Genero g : generos){
            if (g.getIdGeneroPK() == null){
                throw new RuntimeException("O ID do gênero deve ser informado!");
            }
            Genero generoBanco = generoRepository.findById(g.getIdGeneroPK()).orElseThrow(() -> new RuntimeException("Gênero não encontrado com o ID: " + g.getIdGeneroPK()));
            generosValidados.add(generoBanco);
        }

        return generosValidados;
    }

    // método para atualizar uma música
    public Musica atualizar(Long id, Musica musica){

        if (musica == null){
            throw new RuntimeException("Os dados atualizados da música devem ser informados!");
        }

        Musica musicaExistente = listarPorId(id);

        if (musica.getNomeMusica() == null || musica.getNomeMusica().trim().isEmpty()){
            throw new RuntimeException("O campo do nome da música não pode estar em branco!");
        }

        if (musica.getTomMusica() == null || musica.getTomMusica().trim().isEmpty()){
            throw new RuntimeException("O campo do tom original da música não pode estar em branco!");
        }

        List<Artista> artistasValidados = validarArtistas(musica.getArtistas());

        List<Genero> generosValidados = validarGeneros(musica.getGeneros());

        for (Artista artista : artistasValidados){
            if (musicaRepository.existsByNomeMusicaIgnoreCaseAndArtistas_IdArtistaPKAndIdMusicaPKNot(musica.getNomeMusica(), artista.getIdArtistaPK(), id)){
                
                throw new RuntimeException("O artista '" + artista.getNomeArtista() + "' já possui uma música com o nome '" + musica.getNomeMusica() + "'!");
            }
        }

        musicaExistente.setNomeMusica(musica.getNomeMusica());
        musicaExistente.setTomMusica(musica.getTomMusica());
        musicaExistente.setArtistas(artistasValidados);
        musicaExistente.setGeneros(generosValidados);

        return musicaRepository.save(musicaExistente);
    }

    // retornar a lista de musica de um artista em ordem alfabetica
    public List<Musica> listarMusicasPorArtistaOrdenadas(Long artistaId) {
        return musicaRepository.findByArtistas_IdArtistaPKOrderByNomeMusicaAsc(artistaId);
    }

    // método para deletar
    public void deletar(Long id){
        Musica musica = listarPorId(id);
        musicaRepository.delete(musica);
    }
}
