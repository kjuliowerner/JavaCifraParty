let usuarioLogado = null;
let listaSelecionadaId = null;

document.addEventListener("DOMContentLoaded", () => {
    carregarHeader();
   
    const dadosSalvos = localStorage.getItem('usuarioLogado');
    if (!dadosSalvos) {
        Swal.fire({
            icon: 'warning',
            title: 'Acesso restrito',
            text: 'Você precisa fazer login para criar e acessar suas listas.'
        }).then(() => {
            window.location.href = 'login.html';
        });
        return;
    }

    usuarioLogado = JSON.parse(dadosSalvos);

    carregarListasUsuario();
    carregarCatalogoMusicas();
});

function carregarHeader() {
    fetch('pages/templates/header.html')
        .then(res => res.text())
        .then(html => {
            const headerContainer = document.getElementById('header-container');
            if (headerContainer) headerContainer.innerHTML = html;
        }).catch(erro => console.error("Erro ao carregar o header:", erro));
}

// ================= GERENCIAR LISTAS =================

async function carregarListasUsuario() {
    const idUsuario = usuarioLogado.idUsuarioPK || usuarioLogado.id;
    const container = document.getElementById('container-listas');
    container.innerHTML = '<span class="text-secondary small">Carregando...</span>';

    try {
        const res = await fetch(`${API}/listas/usuario/${idUsuario}`);
        const listas = await res.json();
        container.innerHTML = '';

        if (listas.length === 0) {
            container.innerHTML = '<p class="text-secondary small mb-0">Você ainda não criou nenhuma lista.</p>';
            return;
        }

        listas.forEach(lista => {
            const idLista = lista.idListaPK || lista.id;
            const ativo = idLista === listaSelecionadaId ? 'active' : '';
            const qtdMusicas = lista.cifras ? lista.cifras.length : 0;
            
            container.innerHTML += `
                <button type="button" class="list-group-item list-group-item-action d-flex justify-content-between align-items-center ${ativo}" 
                    onclick="selecionarLista(${idLista}, '${lista.nomeLista}')">
                    <span>${lista.nomeLista}</span>
                    <span class="badge bg-secondary rounded-pill">${qtdMusicas}</span>
                </button>
            `;
        });
    } catch (erro) {
        console.error(erro);
        container.innerHTML = '<span class="text-danger small">Erro ao carregar listas.</span>';
    }
}

async function criarLista() {
    const input = document.getElementById('nome-nova-lista');
    const nome = input.value.trim();

    if (!nome) {
        return Swal.fire('Atenção', 'Digite um nome para a lista!', 'warning');
    }

    const idUsuario = usuarioLogado.idUsuarioPK || usuarioLogado.id;

    try {
        // CORRIGIDO: Uso correto de crases (``) para interpolação da variável na URL
        const res = await fetch(`${API}/listas/usuario/${idUsuario}`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                nomeLista: nome
            })
        });

        if (res.ok) {
            input.value = '';
            carregarListasUsuario();
            Swal.fire({ icon: 'success', title: 'Lista criada!', timer: 1200, showConfirmButton: false });
        } else {
            Swal.fire('Erro', 'Não foi possível criar a lista.', 'error');
        }
    } catch (erro) {
        Swal.fire('Erro', 'Falha de conexão com o servidor.', 'error');
    }
}

async function excluirListaAtual() {
    if (!listaSelecionadaId) return;

    const confirmacao = await Swal.fire({
        title: 'Excluir lista?',
        text: 'Essa ação não pode ser desfeita.',
        icon: 'warning',
        showCancelButton: true,
        confirmButtonText: 'Sim, excluir',
        cancelButtonText: 'Cancelar'
    });

    if (!confirmacao.isConfirmed) return;

    await fetch(`${API}/listas/${listaSelecionadaId}`, { method: 'DELETE' });
    
    listaSelecionadaId = null;
    document.getElementById('painel-detalhes-lista').style.display = 'none';
    document.getElementById('aviso-selecione').style.display = 'block';
    carregarListasUsuario();
}


// ================= MÚSICAS / CIFRAS DENTRO DA LISTA =================

async function carregarCatalogoMusicas() {
    const select = document.getElementById('select-musicas');
    try {
        const res = await fetch(`${API}/musicas`);
        const musicas = await res.json();

        select.innerHTML = '<option value="">Escolha uma música para adicionar...</option>';
        musicas.forEach(m => {
            const idMusica = m.idMusicaPK || m.id;
            // Guardamos o ID da música no value, mas podemos buscar a cifra principal depois
            select.innerHTML += `<option value="${idMusica}">${m.nomeMusica} (${m.tomMusica || 'N/A'})</option>`;
        });
    } catch (erro) {
        console.error('Erro ao carregar catálogo de músicas:', erro);
    }
}

async function selecionarLista(idLista, nomeLista) {
    listaSelecionadaId = idLista;
    document.getElementById('titulo-lista-ativa').textContent = nomeLista;
    document.getElementById('aviso-selecione').style.display = 'none';
    document.getElementById('painel-detalhes-lista').style.display = 'block';

    carregarListasUsuario(); 
    carregarMusicasDaLista(idLista);
}

async function carregarMusicasDaLista(idLista) {
    const tbody = document.getElementById('tabela-musicas-lista');
    tbody.innerHTML = '<tr><td colspan="3" class="text-secondary">Carregando cifras...</td></tr>';

    try {
        const res = await fetch(`${API}/listas/${idLista}`);
        const lista = await res.json(); 
        tbody.innerHTML = '';

        if (!lista.cifras || lista.cifras.length === 0) {
            tbody.innerHTML = '<tr><td colspan="3" class="text-secondary text-center">Nenhuma cifra adicionada ainda.</td></tr>';
            return;
        }

        lista.cifras.forEach(c => {
            const idCifra = c.idCifraPK || c.id;
            const nomeMusica = c.musica ? c.musica.nomeMusica : (c.nomeMusica || 'Música');
            const tom = c.tomCifra || (c.musica ? c.musica.tomMusica : 'N/A');
            const idMusicaParaTocar = c.musica ? (c.musica.idMusicaPK || c.musica.id) : idCifra;

            tbody.innerHTML += `
                <tr>
                    <td>${nomeMusica}</td>
                    <td><span class="badge bg-secondary">${tom}</span></td>
                    <td>
                        <a href="cifra.html?id=${idMusicaParaTocar}" class="btn btn-sm text-white" style="background-color: #ff007f;">Tocar</a> 
                        <button class="btn btn-outline-danger btn-sm" onclick="removerCifraDaLista(${idLista}, ${idCifra})">Remover</button>
                    </td>
                </tr>
            `;
        });
    } catch (erro) {
        console.error(erro);
        tbody.innerHTML = '<tr><td colspan="3" class="text-danger">Erro ao carregar itens da lista.</td></tr>'; 
    }
}

async function adicionarMusicaNaLista() {
    const idMusica = document.getElementById('select-musicas').value;
    if (!idMusica || !listaSelecionadaId) {
        return Swal.fire('Atenção', 'Selecione uma música na lista acima primeiro.', 'warning');
    }

    try {
        // Busca os detalhes da música para descobrir o ID da cifra correspondente
        const resMusica = await fetch(`${API}/musicas/${idMusica}`);
        const musica = await resMusica.json();

        // Pega a primeira cifra associada a essa música (ou ajusta conforme sua regra)
        const cifraCorrespondente = musica.cifras && musica.cifras.length > 0 ? musica.cifras[0] : null;
        const idCifra = cifraCorrespondente ? (cifraCorrespondente.idCifraPK || cifraCorrespondente.id) : idMusica; 

        // Rota correta alinhada com o contrato: /listas/{id}/cifras/{idCifra}[cite: 3]
        const res = await fetch(`${API}/listas/${listaSelecionadaId}/cifras/${idCifra}`, {
            method: 'POST'
        });

        if (res.ok) {
            document.getElementById('select-musicas').value = '';
            carregarMusicasDaLista(listaSelecionadaId);
            Swal.fire({ icon: 'success', title: 'Adicionado à lista!', timer: 1000, showConfirmButton: false });
        } else {
            Swal.fire('Aviso', 'Essa cifra já está na lista ou ocorreu um erro.', 'error');
        }
    } catch (erro) {
        console.error(erro);
        Swal.fire('Erro', 'Falha ao adicionar música.', 'error');
    }
}

async function removerCifraDaLista(idLista, idCifra) {
    // Rota correta de remoção por ID de cifra[cite: 3]
    const res = await fetch(`${API}/listas/${idLista}/cifras/${idCifra}`, {
        method: 'DELETE'
    });

    if (res.ok) {
        carregarMusicasDaLista(idLista);
    } else {
        Swal.fire('Erro', 'Não foi possível remover da lista.', 'error');
    }
}