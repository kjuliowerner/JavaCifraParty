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
            const id = c.idCifra || c.id;
            const nomeMusica = c.musica ? c.musica.nomeMusica : (c.nomeMusica || `Música #${c.idMusica || ''}`);
            
            tbody.innerHTML += `
                <tr>
                    <td>${id}</td>
                    <td>${nomeMusica}</td>
                    <td><span class="badge bg-secondary">${c.tomCifra || 'N/A'}</span></td>
                    <td>${c.versaoCover || 'Comunidade'}</td>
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

async function aprovarCifra(idCifra) {
    try {
        const resposta = await fetch(`${API}/cifras/${idCifra}/statusaprovar`, {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' }
            // removido o body!
        });

        if (resposta.ok) {
            alert('Cifra aprovada com sucesso!');
            carregarCifrasPendentes(); // Atualiza a lista na tela
        } else {
            alert('Erro ao aprovar a cifra.');
        }
    } catch (erro) {
        console.error('Erro de conexão:', erro);
    }
}

async function rejeitarCifra(idCifra) {
    try {
        const resposta = await fetch(`${API}/cifras/${idCifra}/statusreprovar`, {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            // removido o body!
        });

        if (resposta.ok) {
            alert('Cifra rejeitada e ocultada.');
            carregarCifrasPendentes(); // Atualiza a lista na tela
        } else {
            alert('Erro ao rejeitar a cifra.');
        }
    } catch (erro) {
        console.error('Erro de conexão:', erro);
    }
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
            const id = a.idArtista || a.id;
            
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
                selectArtistaMusica.innerHTML += `<option value="${id}">${a.nomeArtista.replace(/'/g, "\\'")}</option>`;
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
    const foto = document.getElementById('foto-artista').value.trim();

    if (!nome) return Swal.fire('Atenção', 'Digite o nome do artista.', 'warning');

    
    const generosSelecionados = Array.from(selectGeneros.selectedOptions).map(opt => (Number(opt.value)));

    const dadosArtista = {
        nomeArtista: nome,
        fotoArtista: foto || null,
        idGeneros: generosSelecionados
    };

    const res = await fetch(`${API}/artistas`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(dadosArtista)
    });

    if (res.ok) {
        input.value = '';
        selectGeneros.selectedIndex = -1;
        foto.value = '';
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
            const id = g.idGenero || g.id;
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
            const id = m.idMusica || m.id;
            tbody.innerHTML += `
                <tr>
                    <td>${id}</td>
                    <td>${m.nomeMusica}</td>
                    <td><span class="badge bg-secondary">${m.tomMusica || 'N/A'}</span></td>
                    <td><button class="btn btn-outline-warning btn-sm me-1" onclick="editarMusica(${id})">Editar</button></td>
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
    const artistasSelecionados = Array.from(selectArtistasMusica.selectedOptions).map(opt => ( Number(opt.value)));

    // Pega múltiplos gêneros selecionados
    const generosSelecionados = Array.from(selectGenerosMusica.selectedOptions).map(opt => (Number(opt.value)));

    const dadosMusica = {
        nomeMusica: nome,
        tomMusica: tom,
        idArtistas: artistasSelecionados, // array para a tabela Musica_Artista
        idGeneros: generosSelecionados  // array para a tabela Musica_Genero
    };

    const dadosCifra = {
        linkYoutubeCifra: linkYoutube,
        conteudoCifra: conteudoCifra,
        tomCifra: tom
    }

    try {
        const respostaMusica = await fetch(`${API}/musicas`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(dadosMusica)
        });

        if (!respostaMusica.ok) {
            throw new Error('Erro ao salvar a música.');
        }

        // Converte a resposta para JSON para conseguir extrair o ID gerado pelo banco
        const musicaCriada = await respostaMusica.json();
        const idMusica = musicaCriada.idMusica || musicaCriada.id; // Ajuste conforme o nome do campo do ID no seu Java

        // Pega o ID do usuário logado no localStorage (ou usa 1 como fallback se não houver)
        const usuarioLogado = JSON.parse(localStorage.getItem('usuarioLogado'));
        const idUsuario = usuarioLogado ? usuarioLogado.idUsuario : 1;

        const respostaCifra = await fetch(`${API}/cifras/musica/${idMusica}/usuario/${idUsuario}`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(dadosCifra)
        });

        if (!respostaCifra.ok) {
            throw new Error('Música salva, mas houve um erro ao salvar a cifra.');
        }

        console.log(musicaCriada);

        const cifraCriada = await respostaCifra.json();
        const idCifra = cifraCriada.idCifra || cifraCriada.id;

        const respostaAprovar = await fetch(`${API}/cifras/${idCifra}/statusaprovar`, {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' }
        });

        if (respostaAprovar.ok) {
                Swal.fire({
                    icon: 'success',
                    title: 'Cifra aprovada!',
                    text: 'Agora ela já está visível para todos os usuários.',
                    timer: 1500,
                    showConfirmButton: false
            });
        }

        // Limpa os campos após o sucesso total
        document.getElementById('nome-musica').value = '';
        document.getElementById('tom-musica').value = '';
        selectArtistasMusica.selectedIndex = -1;
        selectGenerosMusica.selectedIndex = -1;
        document.getElementById('link-youtube-musica').value = '';
        document.getElementById('conteudo-cifra-musica').value = '';

        carregarMusicas();
        Swal.fire({ icon: 'success', title: 'Música e cifra salvas com sucesso!', timer: 1200, showConfirmButton: false });

    } catch (erro) {
        console.error(erro);
        Swal.fire('Erro', erro.message || 'Não foi possível completar o cadastro.', 'error');
    }
}


async function deletarMusica(id) {
    await fetch(`${API}/musicas/${id}`, { method: 'DELETE' });
    carregarMusicas();
}


// ================= EDITAR ARTISTA =================
async function editarArtista(idAtual, nomeAtual) {
    // 1. Busca os dados atuais para não perder gêneros e foto
    const resGet = await fetch(`${API}/artistas/${idAtual}`);
    const artistaAtual = await resGet.json();

    const { value: novoNome } = await Swal.fire({
        title: 'Editar Artista',
        input: 'text',
        inputValue: nomeAtual,
        showCancelButton: true
    });

    if (novoNome) {
        await fetch(`${API}/artistas/${idAtual}`, {
            method: 'PUT',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                nomeArtista: novoNome,
                idGeneros: (artistaAtual.generos || []).map(g => g.idGenero), // Garante pelo menos o array preenchido
                fotoArtista: artistaAtual.fotoArtista || null // Preserva a foto
            })
        });
        carregarArtistas();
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

/////////////////// EDITAR MUSICA ///////////////////////////

async function editarMusica(idMusica) {
    try {
        // 1. Busca os dados atuais da música e as listas completas de artistas e gêneros
        const [resMusica, resArtistas, resGeneros] = await Promise.all([
            fetch(`${API}/musicas/${idMusica}`),
            fetch(`${API}/artistas`),
            fetch(`${API}/generos`)
        ]);

        if (!resMusica.ok) throw new Error('Erro ao buscar dados da música.');
        const musica = await resMusica.json();
        const todosArtistas = await resArtistas.json();
        const todosGeneros = await resGeneros.json();

        // 2. Cria as opções de artistas em HTML (marcando os que a música já tem)
        const idsArtistasAtuais = musica.artistas ? musica.artistas.map(a => a.idArtista || a.id) : [];
        let optionsArtistas = todosArtistas.map(a => {
            const id = a.idArtista || a.id;
            const selecionado = idsArtistasAtuais.includes(id) ? 'selected' : '';
            return `<option value="${id}" ${selecionado}>${a.nomeArtista}</option>`;
        }).join('');

        // 3. Cria as opções de gêneros em HTML (marcando os que a música já tem)
        const idsGenerosAtuais = musica.generos ? musica.generos.map(g => g.idGenero || g.id) : [];
        let optionsGeneros = todosGeneros.map(g => {
            const id = g.idGenero || g.id;
            const selecionado = idsGenerosAtuais.includes(id) ? 'selected' : '';
            return `<option value="${id}" ${selecionado}>${g.nomeGenero}</option>`;
        }).join('');

        // 4. Abre o SweetAlert com todos os campos editáveis
        const { value: formValues } = await Swal.fire({
            title: 'Editar Música Completa',
            html: `
                <div class="mb-3 text-start">
                    <label class="form-label fw-bold">Nome da Música</label>
                    <input id="swal-input-nome" class="form-control" value="${musica.nomeMusica || ''}">
                </div>
                <div class="mb-3 text-start">
                    <label class="form-label fw-bold">Tom</label>
                    <input id="swal-input-tom" class="form-control" value="${musica.tomMusica || ''}">
                </div>
                <div class="mb-3 text-start">
                    <label class="form-label fw-bold">Artista(s)</label>
                    <select id="swal-select-artistas" class="form-select" multiple style="height: 100px;">
                        ${optionsArtistas}
                    </select>
                    <small class="text-muted">Segure CTRL para selecionar mais de um.</small>
                </div>
                <div class="mb-3 text-start">
                    <label class="form-label fw-bold">Gênero(s)</label>
                    <select id="swal-select-generos" class="form-select" multiple style="height: 100px;">
                        ${optionsGeneros}
                    </select>
                    <small class="text-muted">Segure CTRL para selecionar mais de um.</small>
                </div>
            `,
            width: '600px',
            focusConfirm: false,
            showCancelButton: true,
            confirmButtonText: 'Salvar Alterações',
            cancelButtonText: 'Cancelar',
            preConfirm: () => {
                const nome = document.getElementById('swal-input-nome').value.trim();
                if (!nome) {
                    Swal.showValidationMessage('O nome da música não pode ficar vazio!');
                    return false;
                }

                // Pega os artistas selecionados no multiselect do modal
                const selectArtistas = document.getElementById('swal-select-artistas');
                const artistasSelecionados = Array.from(selectArtistas.selectedOptions).map(opt => ({
                    idArtista: Number(opt.value)
                }));

                // Pega os gêneros selecionados no multiselect do modal
                const selectGeneros = document.getElementById('swal-select-generos');
                const generosSelecionados = Array.from(selectGeneros.selectedOptions).map(opt => ({
                    idGenero: Number(opt.value)
                }));

                return {
                    nomeMusica: nome,
                    tomMusica: document.getElementById('swal-input-tom').value.trim(),
                    artistas: artistasSelecionados,
                    generos: generosSelecionados
                }
            }
        });

        // 5. Envia os dados atualizados para o back-end via PUT
        if (formValues) {
            const resUpdate = await fetch(`${API}/musicas/${idMusica}`, {
                method: 'PUT',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(formValues)
            });

            if (resUpdate.ok) {
                carregarMusicas();
                Swal.fire({ icon: 'success', title: 'Música atualizada com sucesso!', timer: 1200, showConfirmButton: false });
            } else {
                Swal.fire('Erro', 'Não foi possível atualizar a música.', 'error');
            }
        }
    } catch (erro) {
        console.error(erro);
        Swal.fire('Erro', 'Falha ao carregar os dados para edição.', 'error');
    }
}