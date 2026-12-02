let todasAsMusicas = []; // Guarda a lista completa vinda do Java


document.addEventListener("DOMContentLoaded", () => {
    carregarMusicas(`${API}/musicas`);
    carregarArtistas();

    fetch('pages/templates/header.html')
        .then(response => response.text())
        .then(data => {
            document.getElementById('header-container').innerHTML = data;

            const campoBusca = document.getElementById('input-busca');
            
            campoBusca.addEventListener('input', (evento) => {
                const textoDigitado = evento.target.value.toLowerCase().trim();
                const listaFiltrada = todasAsMusicas.filter(item => {
                    const matchMusica = item.nomeMusica?.toLowerCase().includes(textoDigitado);
                    const matchArtista = item.artistasMusica && item.artistasMusica.some(artista => 
                        artista.nomeArtista?.toLowerCase().includes(textoDigitado)
                    );
                    
                    // Adiciona a verificação no array de gêneros
                    const matchGenero = item.generosMusica && item.generosMusica.some(genero => 
                        genero.nomeGenero?.toLowerCase().includes(textoDigitado)
                    );
                    
                    return matchMusica || matchArtista || matchGenero;
                });

                renderizarNaTela(listaFiltrada);
            });
            const formBusca = campoBusca.closest('form');
                if (formBusca) {
                    formBusca.addEventListener('submit', evento => evento.preventDefault())
                }

            
        });
});

// Função que busca e gera os cards de músicas automaticamente
function carregarMusicas(url = `${API}/musicas`) {
    const container = document.getElementById('musicas');
    container.innerHTML = '<p class="text-secondary">Carregando músicas...</p>';

    fetch(url)
        .then(response => response.json())
        .then(musicas => {
            container.innerHTML = "";
            todasAsMusicas = musicas;
            renderizarNaTela(todasAsMusicas);

            
        })
        .catch(error => {
            console.error("Erro ao carregar músicas:", error);
            container.innerHTML = '<p class="text-danger">Erro ao conectar com o servidor do Java.</p>';
        });
}


// Função acionada pelos botões de gênero (filtrando no próprio Front-end)
function filtrarPorGeneros(generoBuscado) {
    if (!generoBuscado || generoBuscado === 'todos') {
        renderizarNaTela(todasAsMusicas);
        return;
    }

    const listaFiltrada = todasAsMusicas.filter(musica => {
        return musica.generosMusica && musica.generosMusica.some(g => 
            g.nomeGenero.toLowerCase() === generoBuscado.toLowerCase()
        );
    });

    renderizarNaTela(listaFiltrada);
}

// Função que busca e gera os artistas automaticamente
function carregarArtistas() {
    const container = document.getElementById('artistas');

    fetch(`${API}/artistas`)
        .then(response => response.json())
        .then(artistas => {
            container.innerHTML = "";

            artistas.forEach(artista => {
                const foto = artista.fotoArtista || 'https://via.placeholder.com/100';

                const idArtista = artista.idArtista || artista.id;
            container.innerHTML += `
                <div class="col-2 col-md-3 col-lg-2 mb-4 text-center">
                    <a href="artista.html?id=${idArtista}" class="text-decoration-none text-dark">
                        <img src="${foto}" alt="${artista.nomeArtista}" class="rounded-circle mb-2 shadow-sm" style="width: 100px; height: 100px; object-fit: cover;">
                        <h6 class="text-truncate" style="color: #ff007f;"><b>${artista.nomeArtista}</b></h6>
                    </a>
                </div>
                `;
            });
        })
        .catch(error => {
            console.error("Erro ao carregar artistas:", error);
            container.innerHTML = '<p class="text-danger">Erro ao conectar com o servidor do Java.</p>';

        });
}


// Desenha os cards das músicas e dos resultados da busca.
function renderizarNaTela(lista) {
    const container = document.getElementById('musicas');
    container.innerHTML = '';

    if (lista.length === 0) {
        container.innerHTML = '<p>Nenhum resultado encontrado.</p>';
        return;
    }

    lista.forEach(musica => {
    
        const nomeArtista = (musica.artistasMusica && musica.artistasMusica.length > 0) ? musica.artistasMusica[0].nomeArtista : 'Artista desconhecido';
        const nomeGenero = (musica.generosMusica && musica.generosMusica.length > 0) ? musica.generosMusica[0].nomeGenero : 'Geral';
                container.innerHTML += `
            <div class="col-3 col-md-2 col-lg-3 mb-4">
                <div class="card bg-dark text-white border-secondary h-100">
                    <div class="card-body d-flex flex-column">
                        <h5 class="card-title"><b>${musica.nomeMusica}</b></h5>
                        <p class="card-text text-secondary mb-2">${nomeArtista}</p>
                        <span class="badge bg-secondary align-self-start mb-2">Tom: ${musica.tomMusica || 'N/A'}</span>
                        <span class="badge bg-dark border border-light align-self-start mb-3">${nomeGenero}</span>
                        <a href="cifra.html?id=${musica.idMusica}" class="btn btn-sm mt-auto text-white" style="background-color: #ff007f;">
                            Ver Cifra
                        </a>
                    </div>
                </div>
            </div>
        `;
    });
}
