
let conteudoBrutoOriginal = '';
let tomOriginal = "";
let tomAtual = "";
const escala = ['C', 'C#', 'D', 'D#', 'E', 'F', 'F#', 'G', 'G#', 'A', 'A#', 'B'];

document.addEventListener("DOMContentLoaded", () => {
    carregarHeader();
    
    const idMusica = new URLSearchParams(window.location.search).get('id');
    if (idMusica) {
        carregarCifra(idMusica);
    }

    const btnAumentar = document.getElementById('aumentar-tom');
    const btnDiminuir = document.getElementById('diminuir-tom');
    const btnResetar = document.getElementById('resetar-tom');
    
    if (btnAumentar) {
        btnAumentar.addEventListener('click', () => alterarTom(1));
    }

    if (btnDiminuir) {
        btnDiminuir.addEventListener('click', () => alterarTom(-1));
    }

    if (btnResetar) {
        btnResetar.addEventListener('click', () => resetarTom());;
    }

});

function carregarHeader() {
    fetch('pages/templates/header.html')
        .then(res => res.text())
        .then(html => {
            const headerContainer = document.getElementById('header-container');
            if (headerContainer) headerContainer.innerHTML = html;
        }).catch(() => {});
}

function carregarCifra(idMusica) {
    const cabecalho = document.getElementById('cabecalho-cifra');
    
    // Busca os dados da música
    fetch(`${API}/musicas/${idMusica}`)
        .then(res => {
            if (!res.ok) throw new Error("Música não encontrada");
            return res.json();
        })
        // @ts-ignore
        .then(musica => {
            // Em seguida, busca as cifras/versões associadas a esta música
            return fetch(`${API}/musicas/${idMusica}/cifras`)
                .then(res => res.json())
                .then(cifras => {
                    if (!cifras || cifras.length === 0) {
                        cabecalho.innerHTML = '<p class="text-danger">Música não encontrada.</p>';
                        return;
                    }

                    // Pega a primeira cifra da lista (versão principal)
                    const cifra = cifras[0];
                    const nomeArtista = (musica.artistas && musica.artistas.length > 0) ? musica.artistas[0].nomeArtista : 'Artista desconhecido';

                    // Preenche o cabeçalho usando os campos corretos da Música e da Cifra
                    cabecalho.innerHTML = `
                        <h1 class="mb-1" id="titulo">${musica.nomeMusica}</h1>
                        <p class="text-secondary fs-5 mb-2">${nomeArtista}</p>
                        <span class="badge bg-secondary me-2" style="color: white;">Tom: ${cifra.tomCifra || musica.tomCifra || 'N/A'}</span>
                        <span class="badge bg-dark border border-light" style="color: white;">Versão: ${cifra.versaoCover || 'Original'}</span>
                    `;

                    conteudoBrutoOriginal = cifra.conteudoCifra || '';
                    tomOriginal = cifra.tomCifra || musica.tomCifra || 'C';
                    tomAtual = tomOriginal;

                    // Formata e exibe a cifra na tela
                    const cifraFormatada = destacarAcordes(conteudoBrutoOriginal);
                    document.getElementById('texto-cifra').innerHTML = cifraFormatada;

                    // Carrega o vídeo do YouTube da cifra
                    renderizarVideoYoutube(cifra.linkYoutubeCifra);
                });
        })
        .catch(err => {
            console.error("Erro ao carregar cifra:", err);
            cabecalho.innerHTML = '<p class="text-danger">Música não encontrada.</p>';
            document.getElementById('texto-cifra').innerHTML = '';
        });
}



// Função que transforma o link normal do YouTube em iframe player
function renderizarVideoYoutube(url) {
    const container = document.getElementById('container-video');
    if (!url) {
        container.innerHTML = '<div class="d-flex align-items-center justify-content-center text-secondary p-3 text-center">Nenhum vídeo cadastrado para esta cifra.</div>';
        return;
    }

    // Extrai o ID do vídeo de links tipo "youtube.com/watch?v=XXXX" ou "youtu.be/XXXX"
    let videoId = '';
    if (url.includes('v=')) {
        videoId = url.split('v=')[1].split('&')[0];
    } else if (url.includes('youtu.be/')) {
        videoId = url.split('youtu.be/')[1].split('?')[0];
    }

    if (videoId) {
        container.innerHTML = `<iframe src="https://www.youtube.com/embed/${videoId}" allowfullscreen></iframe>`;
    } else {
        container.innerHTML = `<a href="${url}" target="_blank" class="btn btn-danger m-auto">Abrir no YouTube</a>`;
    }
}

async function enviarCifraParaAnalise(event) {
    event.preventDefault();

    const usuarioSalvo = JSON.parse(localStorage.getItem('usuarioLogado'));
    const form = document.getElementById('form-cifra-analise');
    const statusText = document.getElementById('status-envio-cifra');
    
    const formData = new FormData(form);
    const dadosCifra = Object.fromEntries(formData);
    
    // Associa a versão enviada à música que está aberta (?id=... na URL).
    const idMusica = new URLSearchParams(window.location.search).get('id');

    if(!usuarioSalvo) {
        alert('Acesso negado! Somente usuários cadastrados.');
        window.location.href = 'login.html';
        return;
    }

    if (!idMusica) {
        statusText.textContent = 'Não foi possível identificar a música. Abra a cifra novamente e tente enviar.';
        statusText.className = 'mt-2 text-danger';
        return;
    }

    dadosCifra.idMusica = Number(idMusica) || idMusica;

    statusText.textContent = "Enviando cifra para análise...";
    statusText.className = "mt-2 text-info";

    try {
        const resposta = await fetch(`${API}/cifras/musica/${idMusica}/usuario/${usuarioSalvo.idUsuarioPK}`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(dadosCifra)
        });

        if (resposta.ok) {
            statusText.textContent = "Cifra enviada com sucesso! Aguardando análise.";
            statusText.className = "mt-2 text-success";
            form.reset(); // Limpa o formulário
        } else {
            statusText.textContent = "Erro ao enviar a cifra. Tente novamente.";
            statusText.className = "mt-2 text-danger";
        }

    } catch (erro) {
        console.error('Erro de conexão:', erro);
        statusText.textContent = "Erro de conexão com o servidor Java.";
        statusText.className = "mt-2 text-danger";
    }
}

let intervaloRolagem = null;
const velocidadeRolagem = 40; 

function rolagemAutomatica() {
    const cardCifra = document.querySelector('#card-cifras');
    const iconeBotao = document.querySelector('#scroll i');

    if (intervaloRolagem) {
        // Se já estiver rolando, para a rolagem (Pausa)
        clearInterval(intervaloRolagem);
        intervaloRolagem = null;
        
        // Volta o ícone para a seta para baixo
        iconeBotao.className = "bi bi-caret-down-square";
    } else {
        // Se estiver parado, começa a rolar para baixo suavemente
        intervaloRolagem = setInterval(() => {
            cardCifra.scrollBy({ top: 1, behavior: 'smooth' });

            // Para automaticamente se chegar no final do card
            if (cardCifra.scrollTop + cardCifra.clientHeight >= cardCifra.scrollHeight) {
                rolagemAutomatica(); // Chama para desligar
            }
        }, velocidadeRolagem);

        // Troca o ícone para um quadrado de pause (ou stop)
        iconeBotao.className = "bi bi-stop-square-fill";
    }
}



async function enviarAvaliacao(nota) {
    const status = document.getElementById('status-avaliacao');
    const idCifraPK = new URLSearchParams(window.location.search).get('id');
    const usuarioSalvo = JSON.parse(localStorage.getItem('usuarioLogado'));

    if (!usuarioSalvo) {
        status.textContent = 'Faça login para avaliar.';
        status.className = 'mt-2 text-danger';
        return;
    }

    if (!Number.isInteger(Number(nota)) || Number(nota) < 1 || Number(nota) > 5) {
        status.textContent = 'Escolha uma nota entre 1 e 5 estrelas.';
        status.className = 'mt-2 text-danger';
        return;
    }

    if (!idCifraPK) {
        status.textContent = 'Não foi possível identificar esta cifra.';
        status.className = 'mt-2 text-danger';
        return;
    }

    const avaliacao = {
        notaAvaliacao: Number(nota)
    };

    status.textContent = 'Enviando avaliação...';
    status.className = 'mt-2 text-info';

    try {
        // CORRIGIDO: Substituindo {c} e {u} pelas variáveis reais com crases (``)
        const resposta = await fetch(`${API}/avaliacoes/cifra/${idCifraPK}/usuario/${usuarioSalvo.idUsuarioPK}`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(avaliacao)
        });

        if (!resposta.ok) {
            throw new Error(`Resposta do servidor: ${resposta.status}`);
        }

        status.textContent = 'Avaliação enviada com sucesso!';
        status.className = 'mt-2 text-success';
    } catch (erro) {
        console.error('Erro ao enviar avaliação:', erro);
        status.textContent = 'Não foi possível enviar a avaliação. Tente novamente quando o servidor estiver disponível.';
        status.className = 'mt-2 text-danger';
    }
}

function carregarComentarios(idCifra) {
    const containerComentarios = document.getElementById('lista-comentarios');
    if (!containerComentarios) return;

    fetch(`${API}/comentarios/cifra/${idCifra}`)
        .then(res => res.json())
        .then(comentarios => {
            containerComentarios.innerHTML = '';
            
            if (!comentarios || comentarios.length === 0) {
                containerComentarios.innerHTML = '<p class="text-secondary">Nenhum comentário ainda. Seja o primeiro a comentar!</p>';
                return;
            }

            comentarios.forEach(comentario => {
                containerComentarios.innerHTML += `
                    <div class="card bg-dark text-white border-secondary mb-2 p-2">
                        <p class="mb-1">${comentario.conteudoComentario}</p>
                    </div>
                `;
            });
        })
        .catch(err => {
            console.error("Erro ao carregar comentários:", err);
            containerComentarios.innerHTML = '<p class="text-danger">Erro ao carregar comentários.</p>';
        });
}

document.addEventListener("DOMContentLoaded", () => {
    const idCifra = new URLSearchParams(window.location.search).get('id');
    if (idCifra) {
        carregarComentarios(idCifra);
    }

    const formComentario = document.getElementById('form-comentario');
    if (formComentario) {
        formComentario.addEventListener('submit', async (e) => {
            e.preventDefault();

            const usuarioSalvo = JSON.parse(localStorage.getItem('usuarioLogado'));
            if (!usuarioSalvo) {
                alert('Você precisa estar logado para comentar!');
                window.location.href = 'login.html';
                return;
            }

            const textarea = formComentario.querySelector('textarea');
            const conteudo = textarea.value.trim();

            if (!conteudo) return;

            const dadosComentario = {
                conteudoComentario: conteudo
            };

            try {
                const resposta = await fetch(`${API}/comentarios/cifra/${idCifra}/usuario/${usuarioSalvo.idUsuarioPK}`, {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(dadosComentario)
                });

                if (resposta.ok) {
                    textarea.value = ''; // Limpa o campo
                    carregarComentarios(idCifra); // Atualiza a lista na hora
                } else {
                    alert('Erro ao enviar o comentário.');
                }
            } catch (erro) {
                console.error('Erro de conexão:', erro);
                alert('Erro de conexão com o servidor Java.');
            }
        });
    }
});

// ================= MUDAR TOM =================



function destacarAcordes(texto) {
    // Regex para identificar notas musicais isoladas por espaço ou quebra de linha
    const regexAcordes = /\b([A-G](#|b)?(m|maj|min|dim|aug|sus)?[0-9]*(\/[A-G](#|b)?)?)\b/g;
    return texto.replace(regexAcordes, (match) => {
        // Ignora palavras isoladas de uma letra só que não costumam ser acordes puros sozinhos no meio do texto, 
        // exceto C, D, E, F, G, A, B se vierem acompanhados ou forem claramente acordes.
        return `<span class="acorde">${match}</span>`;})
}


function transporTom(nota, semitons) {
    let index = escala.indexOf(nota.toUpperCase());
    if (index === -1) return nota; // Se não achar, retorna a nota original

    let novoIndex = (index + semitons) % escala.length;
    if (novoIndex < 0) novoIndex += escala.length;

    return escala[novoIndex];
}

function alterarTom(semitons) {
    if (!conteudoBrutoOriginal) return;


    // Transpõe o tom principal que está no cabeçalho
    tomAtual = transporTom(tomAtual, semitons);


    // (Mantém os dados atuais e atualiza só o tom)
    const badgeTom = document.querySelector('#cabecalho-cifra .badge');
    if (badgeTom) badgeTom.textContent = `Tom: ${tomAtual}`;

    // Regex para achar acordes no texto bruto
    const regexAcordes = /\b([A-G](#|b)?(m|maj|min|dim|aug|sus)?[0-9]*(\/[A-G](#|b)?)?)\b/g;


    // Transpõe cada acorde encontrado no texto original
    let textoTransposto = conteudoBrutoOriginal.replace(regexAcordes, (acorde) => {
        // Separa a nota principal do resto do acorde (ex: "Am7" vira nota "A" e sufixo "m7")
        // Ou se tiver barra (ex: "C/E"), transpõe as duas partes
        if (acorde.includes('/')) {
            let partes = acorde.split('/');
            return transporTom(partes[0], semitons) + '/' + transporTom(partes[1], semitons);
        } else {
            // Separa a letra base (ex: F#) do resto (ex: m7)
            let matchNota = acorde.match(/^[A-G](#|b)?/);
            if (!matchNota) return acorde;
            let notaBase = matchNota[0];
            let resto = acorde.slice(notaBase.length);

            return transporTom(notaBase, semitons) + resto;
        }
    });

    // Atualiza o conteúdo exibido aplicando o destaque nos novos acordes
    document.getElementById('texto-cifra').innerHTML = destacarAcordes(textoTransposto);
}

// Funções de Atalho para os botões da tela
function subirTom() {
    alterarTom(1);  // Sobe 1 semitom
}

function descerTom() {
    alterarTom(-1); // Desce 1 semitom
}

function resetarTom() {
    
    tomAtual = tomOriginal; // Restaura o tom original
    document.getElementById('texto-cifra').innerHTML = destacarAcordes(conteudoBrutoOriginal);
    
    const badgeTom = document.querySelector('#cabecalho-cifra .badge');
    if (badgeTom) {
        badgeTom.textContent = `Tom: ${tomOriginal}`;
    }
    
}



/////////////////////////////////////////////////////////////////////////





