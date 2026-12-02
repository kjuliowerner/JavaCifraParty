
document.addEventListener("DOMContentLoaded", () => {
    carregarHeader();

    // Pega o ID do artista da URL (ex: artista.html?id=1)
    const urlParams = new URLSearchParams(window.location.search);
    const artistaId = urlParams.get('id');

   

    carregarDetalhesArtista(artistaId);
});

function carregarHeader() {
    fetch('pages/templates/header.html')
        .then(res => res.text())
        .then(html => {
            const headerContainer = document.getElementById('header-container');
            if (headerContainer) headerContainer.innerHTML = html;
        }).catch(() => {});
}

async function carregarDetalhesArtista(id) {
    try {
       
        const res = await fetch(`${API}/artistas/${id}`);
        if (!res.ok) throw new Error("Artista não encontrado");
        
        const artista = await res.json();

        // Preenche nome e foto do artista
        document.getElementById('artista-nome').textContent = artista.nomeArtista;
        document.getElementById('artista-foto').src = artista.fotoArtista || 'https://via.placeholder.com/150';

        // Trata a lista de gêneros
        const generoSpan = document.getElementById('artista-genero');
        const listaGeneros = artista.generosArtista || artista.generos;
        if ( listaGeneros && listaGeneros.length > 0) {
            const nomesGeneros = listaGeneros.map(g => g.nomeGenero).join(', ');
            generoSpan.textContent = nomesGeneros;
        } else {
            generoSpan.textContent = 'Geral';
        }

        carregarMusicasDoArtista(id);

    } catch (erro) {
        console.error(erro);
        Swal.fire('Erro', 'Não foi possível carregar as informações do artista.', 'error');
    }
}

async function carregarMusicasDoArtista(idArtista) {
    const tbody = document.getElementById('tabela-musicas-artista');
    tbody.innerHTML = '<tr><td colspan="3" class="text-secondary text-center">Buscando músicas...</td></tr>';

    try {
        // Tenta buscar as músicas associadas a este artista
        const res = await fetch(`${API}/musicas`);
        const todasMusicas = await res.json();
       
        const musicasArtista = todasMusicas.filter(m => {
            if (!m.artistasMusica) return false;
            return m.artistasMusica.some(a => (a.idArtista == idArtista || a.id == idArtista));
        });

        tbody.innerHTML = '';

        if (musicasArtista.length === 0) {
            tbody.innerHTML = '<tr><td colspan="3" class="text-secondary text-center">Nenhuma música cadastrada para este artista.</td></tr>';
            return;
        }

        // Ordena por ordem alfabética 
        musicasArtista.sort((a, b) => a.nomeMusica.localeCompare(b.nomeMusica));

        musicasArtista.forEach(m => {
            const idMusica = m.idMusica || m.id;
            tbody.innerHTML += `
                <tr>
                    <td class="fw-semibold">${m.nomeMusica}</td>
                    <td><span class="badge bg-secondary">${m.tomMusica || m.tomDaMusica || 'N/A'}</span></td>
                    <td>
                        <a href="cifra.html?id=${idMusica}" class="btn btn-sm text-white" style="background-color: #ff007f;">
                            Ver Cifra
                        </a>
                    </td>
                </tr>
            `;
        });

    } catch (erro) {
        console.error('Erro ao carregar músicas do artista:', erro);
        tbody.innerHTML = '<tr><td colspan="3" class="text-danger text-center">Erro ao carregar músicas.</td></tr>';
    }
}