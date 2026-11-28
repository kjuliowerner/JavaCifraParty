const API = 'http://localhost:8080';

document.addEventListener("DOMContentLoaded", () => {
    verificarPermissaoAdmin();
    carregarCifrasPendentes();
    carregarArtistas();
    carregarGeneros();
    carregarMusicas();
});

// ================= SEGURANÇA E LOGOUT =================

function verificarPermissaoAdmin() {
    const dados = localStorage.getItem('usuarioLogado');
    if (!dados) {
        window.location.href = 'login.html';
        return;
    }
    const usuario = JSON.parse(dados);
    if (usuario.emailUsuario !== 'admin@cifraparty.com' && usuario.tipoUsuario !== 'ROLE_ADMIN' && usuario.tipoUsuario !== 'ADMIN') {
        Swal.fire('Acesso Negado', 'Área restrita para administradores.', 'error').then(() => {
            window.location.href = 'index.html';
        });
    }
}

function logoutAdmin() {
    localStorage.removeItem('usuarioLogado');
    window.location.href = 'login.html';
}

// ================= CIFRAS PENDENTES =================

async function carregarCifrasPendentes() {
    const tbody = document.getElementById('tabela-cifras-pendentes');
    try {
        const res = await fetch(`${API}/cifras`);
        const cifras = await res.json();
        tbody.innerHTML = '';

        const pendentes = cifras.filter(c => !c.statusCifra || c.statusCifra === 'PENDENTE');

        if (pendentes.length === 0) {
            tbody.innerHTML = '<tr><td colspan="5" class="text-center text-muted">Nenhuma cifra aguardando análise.</td></tr>';
            return;
        }

        pendentes.forEach(c => {
            const id = c.idCifraPK || c.id;
            const nomeMusica = c.musica ? c.musica.nomeMusica : (c.nomeMusica || `Música #${c.idMusica || ''}`);
            
            tbody.innerHTML += `
                <tr>
                    <td>${id}</td>
                    <td>${nomeMusica}</td>
                    <td><span class="badge bg-secondary">${c.tomCifra || 'N/A'}</span></td>
                    <td>${c.versaoCifra || 'Comunidade'}</td>
                    <td>
                        <button class="btn btn-info btn-sm text-white" onclick='verTextoCifra(${JSON.stringify(c.conteudoCifra || "")})'>Ver</button>
                        <button class="btn btn-success btn-sm" onclick="aprovarCifra(${id})">Aprovar</button>
                        <button class="btn btn-danger btn-sm" onclick="rejeitarCifra(${id})">Rejeitar</button>
                    </td>
                </tr>
            `;
        });
    } catch (erro) {
        tbody.innerHTML = '<tr><td colspan="5" class="text-danger">Erro ao carregar cifras pendentes.</td></tr>';
    }
}

function verTextoCifra(texto) {
    document.getElementById('modal-texto-cifra').textContent = texto || 'Sem conteúdo.';
    new bootstrap.Modal(document.getElementById('modalVerCifra')).show();
}

async function aprovarCifra(id) {
    await fetch(`${API}/cifras/${id}/aprovar`, { method: 'PUT' });
    Swal.fire({ icon: 'success', title: 'Cifra aprovada!', timer: 1200, showConfirmButton: false });
    carregarCifrasPendentes();
}

async function rejeitarCifra(id) {
    await fetch(`${API}/cifras/${id}`, { method: 'DELETE' });
    Swal.fire({ icon: 'info', title: 'Cifra rejeitada e removida.', timer: 1200, showConfirmButton: false });
    carregarCifrasPendentes();
}

// ================= ARTISTAS  =================

async function carregarArtistas() {
    const tbody = document.getElementById('tabela-artistas');
    const selectArtistaMusica = document.getElementById('select-artista-musica');
    try {
        const res = await fetch(`${API}/artistas`);
        const artistas = await res.json();
        
        tbody.innerHTML = '';
        if(selectArtistaMusica) selectArtistaMusica.innerHTML = '';

        artistas.forEach(a => {
            const id = a.idArtistaPK || a.id;
            
            // Junta os nomes dos gêneros do artista separados por vírgula
            const nomesGeneros = a.generos && a.generos.length > 0 
                ? a.generos.map(g => g.nomeGenero).join(', ') 
                : 'Nenhum gênero';

            tbody.innerHTML += `
                <tr>
                    <td>${id}</td>
                    <td>${a.nomeArtista}</td>
                    <td>${nomesGeneros}</td>
                    <td>
                        <button class="btn btn-outline-warning btn-sm me-1" onclick="editarArtista(${id}, '${a.nomeArtista}')">Editar</button>
                        <button class="btn btn-outline-danger btn-sm" onclick="deletarArtista(${id})">Excluir</button>
                    </td>
                </tr>
            `;
            if(selectArtistaMusica) {
                selectArtistaMusica.innerHTML += `<option value="${id}">${a.nomeArtista}</option>`;
            }
        });
    } catch (erro) {
        console.error('Erro ao carregar artistas:', erro);
    }
}

async function cadastrarArtista() {
    const input = document.getElementById('nome-artista');
    const selectGeneros = document.getElementById('select-genero-artista');
    const nome = input.value.trim();

    if (!nome) return Swal.fire('Atenção', 'Digite o nome do artista.', 'warning');

    
    const generosSelecionados = Array.from(selectGeneros.selectedOptions).map(opt => ({
        idGeneroPK: Number(opt.value)
    }));

    const dadosArtista = {
        nomeArtista: nome,
        generos: generosSelecionados
    };

    const res = await fetch(`${API}/artistas`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(dadosArtista)
    });

    if (res.ok) {
        input.value = '';
        selectGeneros.selectedIndex = -1;
        carregarArtistas();
        Swal.fire({ icon: 'success', title: 'Artista cadastrado!', timer: 1200, showConfirmButton: false });
    } else {
        Swal.fire('Erro', 'Não foi possível cadastrar o artista.', 'error');
    }
}

async function deletarArtista(id) {
    await fetch(`${API}/artistas/${id}`, { method: 'DELETE' });
    carregarArtistas();
}

// ================= GÊNEROS =================

async function carregarGeneros() {
    const tbody = document.getElementById('tabela-generos');
    const selectMusica = document.getElementById('select-genero-musica');
    const selectArtista = document.getElementById('select-genero-artista');

    try {
        const res = await fetch(`${API}/generos`);
        const generos = await res.json();

        tbody.innerHTML = '';
        if(selectMusica) selectMusica.innerHTML = '<option value="">Selecione o Gênero...</option>';
        if(selectArtista) selectArtista.innerHTML = '<option value="" disabled>Selecione o(s) gênero(s)...</option>';

        generos.forEach(g => {
            const id = g.idGeneroPK || g.id;
            tbody.innerHTML += `
                <tr>
                    <td>${id}</td>
                    <td>${g.nomeGenero}</td>
                    <td>
                        <button class="btn btn-outline-warning btn-sm me-1" onclick="editarGenero(${id}, '${g.nomeGenero}')">Editar</button>
                        <button class="btn btn-outline-danger btn-sm" onclick="deletarGenero(${id})">Excluir</button>
                    </td>
                </tr>
            `;
            if(selectMusica) selectMusica.innerHTML += `<option value="${id}">${g.nomeGenero}</option>`;
            if(selectArtista) selectArtista.innerHTML += `<option value="${id}">${g.nomeGenero}</option>`;
        });
    } catch (erro) {
        console.error('Erro ao carregar gêneros:', erro);
    }
}

async function cadastrarGenero() {
    const input = document.getElementById('nome-genero');
    const nome = input.value.trim();
    if (!nome) return Swal.fire('Atenção', 'Digite o nome do gênero.', 'warning');

    const res = await fetch(`${API}/generos`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ nomeGenero: nome })
    });

    if (res.ok) {
        input.value = '';
        carregarGeneros();
        Swal.fire({ icon: 'success', title: 'Gênero cadastrado!', timer: 1200, showConfirmButton: false });
    }
}

async function deletarGenero(id) {
    await fetch(`${API}/generos/${id}`, { method: 'DELETE' });
    carregarGeneros();
}

// ================= MÚSICAS =================

async function carregarMusicas() {
    const tbody = document.getElementById('tabela-musicas');
    try {
        const res = await fetch(`${API}/musicas`);
        const musicas = await res.json();
        tbody.innerHTML = '';

        musicas.forEach(m => {
            const id = m.idMusicaPK || m.id;
            tbody.innerHTML += `
                <tr>
                    <td>${id}</td>
                    <td>${m.nomeMusica}</td>
                    <td><span class="badge bg-secondary">${m.tomMusica || 'N/A'}</span></td>
                    <td><button class="btn btn-outline-danger btn-sm" onclick="deletarMusica(${id})">Excluir</button></td>
                </tr>
            `;
        });
    } catch (erro) {
        console.error('Erro ao carregar músicas:', erro);
    }
}

async function cadastrarMusica() {
    const nome = document.getElementById('nome-musica').value.trim();
    const tom = document.getElementById('tom-musica').value.trim();
    const selectArtistasMusica = document.getElementById('select-artista-musica');
    const selectGenerosMusica = document.getElementById('select-genero-musica');
    const linkYoutube = document.getElementById('link-youtube-musica').value.trim();
    const conteudoCifra = document.getElementById('conteudo-cifra-musica').value;

    if (!nome || !conteudoCifra) {
        return Swal.fire('Atenção', 'Preencha o nome da música e o conteúdo da cifra.', 'warning');
    }

    // Pega múltiplos artistas selecionados
    const artistasSelecionados = Array.from(selectArtistasMusica.selectedOptions).map(opt => ({
        idArtistaPK: Number(opt.value)
    }));

    // Pega múltiplos gêneros selecionados
    const generosSelecionados = Array.from(selectGenerosMusica.selectedOptions).map(opt => ({
        idGeneroPK: Number(opt.value)
    }));

    const dadosMusica = {
        nomeMusica: nome,
        tomMusica: tom,
        linkYoutubeCifra: linkYoutube,
        conteudoCifra: conteudoCifra,
        artistas: artistasSelecionados, // array para a tabela Musica_Artista
        generos: generosSelecionados   // array para a tabela Musica_Genero
    };

    const res = await fetch(`${API}/musicas`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(dadosMusica)
    });

    if (res.ok) {
        document.getElementById('nome-musica').value = '';
        document.getElementById('tom-musica').value = '';
        document.getElementById('link-youtube-musica').value = '';
        document.getElementById('conteudo-cifra-musica').value = '';
        selectArtistasMusica.selectedIndex = -1;
        selectGenerosMusica.selectedIndex = -1;
        carregarMusicas();
        Swal.fire({ icon: 'success', title: 'Música salva!', timer: 1200, showConfirmButton: false });
    } else {
        Swal.fire('Erro', 'Não foi possível salvar a música.', 'error');
    }
}

async function deletarMusica(id) {
    await fetch(`${API}/musicas/${id}`, { method: 'DELETE' });
    carregarMusicas();
}


// ================= EDITAR ARTISTA =================
async function editarArtista(idAtual, nomeAtual) {
    const { value: novoNome } = await Swal.fire({
        title: 'Editar Artista',
        input: 'text',
        inputValue: nomeAtual,
        showCancelButton: true,
        confirmButtonText: 'Salvar',
        cancelButtonText: 'Cancelar',
        inputValidator: (value) => {
            if (!value.trim()) {
                return 'O nome não pode ficar vazio!';
            }
        }
    });

    if (novoNome) {
        try {
            const res = await fetch(`${API}/artistas/${idAtual}`, {
                method: 'PUT',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ nomeArtista: novoNome })
            });

            if (res.ok) {
                carregarArtistas();
                Swal.fire({ icon: 'success', title: 'Artista atualizado!', timer: 1200, showConfirmButton: false });
            } else {
                Swal.fire('Erro', 'Não foi possível atualizar o artista.', 'error');
            }
        } catch (erro) {
            Swal.fire('Erro', 'Falha de conexão com o servidor.', 'error');
        }
    }
}

// ================= EDITAR GÊNERO =================
async function editarGenero(idAtual, nomeAtual) {
    const { value: novoNome } = await Swal.fire({
        title: 'Editar Gênero',
        input: 'text',
        inputValue: nomeAtual,
        showCancelButton: true,
        confirmButtonText: 'Salvar',
        cancelButtonText: 'Cancelar',
        inputValidator: (value) => {
            if (!value.trim()) {
                return 'O nome não pode ficar vazio!';
            }
        }
    });

    if (novoNome) {
        try {
            const res = await fetch(`${API}/generos/${idAtual}`, {
                method: 'PUT',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ nomeGenero: novoNome })
            });

            if (res.ok) {
                carregarGeneros();
                Swal.fire({ icon: 'success', title: 'Gênero atualizado!', timer: 1200, showConfirmButton: false });
            } else {
                Swal.fire('Erro', 'Não foi possível atualizar o gênero.', 'error');
            }
        } catch (erro) {
            Swal.fire('Erro', 'Falha de conexão com o servidor.', 'error');
        }
    }
}