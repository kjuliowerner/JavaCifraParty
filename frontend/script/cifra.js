
let conteudoBrutoOriginal = '';
let tomOriginal = "";
let tomAtual = "";
let cifraAtualId = null;

const escala = ['C', 'C#', 'D', 'D#', 'E', 'F', 'F#', 'G', 'G#', 'A', 'A#', 'B'];
let semitonsAcumulados = 0;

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
            return fetch(`${API}/cifras`) // AQUI
                .then(res => res.json())
                .then(todas => todas.filter(c => c.musica && String(c.musica.idMusica) === String(idMusica)
                     && c.statusCifra === 'APROVADO'))
                .then(cifras => {
                    if (!cifras || cifras.length === 0) {
                        cabecalho.innerHTML = '<p class="text-danger">Música não encontrada.</p>';
                        return;
                    }

                    // Pega a primeira cifra da lista (versão principal)
                    const cifra = cifras[0];

                    cifraAtualId = cifra.idCifra || cifra.id
                    carregarComentarios(cifraAtualId); // carregando comentarios no carregarCifra!

                    const nomeArtista = (musica.artistasMusica && musica.artistasMusica.length > 0) ? musica.artistasMusica[0].nomeArtista : 'Artista desconhecido';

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
        const resposta = await fetch(`${API}/cifras/musica/${idMusica}/usuario/${usuarioSalvo.idUsuario}`, {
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
    const cardCifra = document.querySelector('#texto-cifra');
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
    // alterado cifraAtualId! 
    if (!cifraAtualId) {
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
        const resposta = await fetch(`${API}/avaliacoes/cifra/${cifraAtualId}/usuario/${usuarioSalvo.idUsuario}`, {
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
    // removido carregarComentarios aq!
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

            const idUsuario = usuarioSalvo.idUsuario || usuarioSalvo.id;

            if (!cifraAtualId) {
            alert('Erro: Cifra atual não identificada.');
            return;
        }

            const textarea = formComentario.querySelector('textarea');
            const conteudo = textarea.value.trim();

            if (!conteudo) return;

            const dadosComentario = {
                conteudoComentario: conteudo
            };

            try {
                const resposta = await fetch(`${API}/comentarios/cifras/${cifraAtualId}/usuarios/${idUsuario}`, {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(dadosComentario)
                });

                if (resposta.ok) {
                    textarea.value = ''; // Limpa o campo
                    carregarComentarios(cifraAtualId);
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



function transporTom(nota, semitons) {
    let notaNormalizada = nota.toUpperCase();
    
    // Converte bemóis comuns para sustenidos equivalentes para facilitar a contagem na escala
    const bemoisParaSustenidos = { 'DB': 'C#', 'EB': 'D#', 'GB': 'F#', 'AB': 'G#', 'BB': 'A#' };
    if (bemoisParaSustenidos[notaNormalizada]) {
        notaNormalizada = bemoisParaSustenidos[notaNormalizada];
    }

    let index = escala.indexOf(notaNormalizada);
    if (index === -1) return nota; // Se não achar, retorna a nota original

    let novoIndex = (index + semitons) % escala.length;
    if (novoIndex < 0) novoIndex += escala.length;

    return escala[novoIndex];
}

function alterarTom(semitons) {
    if (!conteudoBrutoOriginal) return;

    // Se chamar a função com 0 (ou resetar), zera o acumulador, senão acumula
    if (semitons === 0) {
        semitonsAcumulados = 0;
    } else {
        semitonsAcumulados += semitons;
    }

    // Transpõe o tom principal acumulado no cabeçalho
    tomAtual = transporTom(tomOriginal, semitonsAcumulados);

    const badgeTom = document.querySelector('#cabecalho-cifra .badge');
    if (badgeTom) badgeTom.textContent = `Tom: ${tomAtual}`;

    // Processa linha por linha para garantir que transpomos apenas linhas de acordes
    const linhas = conteudoBrutoOriginal.split('\n');
    const linhasTratadas = linhas.map(linha => {
        // Se a linha parecer uma linha de texto comum (ex: começa com letra minúscula ou tem muitas palavras longas), podemos ignorar ou tratar com cuidado.
        // Vamos usar uma regex rigorosa para acordes que evita pegar palavras como "A" de "A gente".
        
        // Regex para capturar acordes isolados (ex: C, Am7, F#m/A, Bb) com limites de palavra estritos
        const regexAcordes = /\b([A-G](?:b|#)?(?:m|maj|min|dim|aug|sus)?[0-9]*(?:\/[A-G](?:b|#)?)?)\b/g;
        
        // Verifica se a linha tem cara de linha de cifra (contém majoritariamente espaços e acordes)
        // Uma forma simples é ver se a maioria dos blocos separados por espaço são acordes válidos.
        const palavras = linha.trim().split(/\s+/);
        if (palavras.length === 0 || linha.trim() === '') return linha;

        const ehLinhaDeAcordes = palavras.every(p => {
            // Ignora pontuações ou traços comuns
            if (/^[|/\-\(\)]+$/.test(p)) return true;
            return /^[A-G](?:b|#)?(?:m|maj|min|dim|aug|sus)?[0-9]*(?:\/[A-G](?:b|#)?)?$/i.test(p);
        });

        if (!ehLinhaDeAcordes) {
            return linha; // Retorna a linha de letra intacta ("A gente", "Ação" não são alteradas)
        }

        // Se for linha de acorde, aplica a transposição baseada nos semitons acumulados
        return linha.replace(regexAcordes, (acorde) => {
            if (acorde.includes('/')) {
                let partes = acorde.split('/');
                return transporTom(partes[0], semitonsAcumulados) + '/' + transporTom(partes[1], semitonsAcumulados);
            } else {
                let matchNota = acorde.match(/^[A-G](?:b|#)?/i);
                if (!matchNota) return acorde;
                let notaBase = matchNota[0];
                let resto = acorde.slice(notaBase.length);

                return transporTom(notaBase, semitonsAcumulados) + resto;
            }
        });
    });

    const textoTransposto = linhasTratadas.join('\n');
    document.getElementById('texto-cifra').innerHTML = destacarAcordes(textoTransposto);
}

function resetarTom() {
    semitonsAcumulados = 0;
    tomAtual = tomOriginal;
    
    const textoFormatado = destacarAcordes(conteudoBrutoOriginal);
    document.getElementById('texto-cifra').innerHTML = textoFormatado;
    
    const badgeTom = document.querySelector('#cabecalho-cifra .badge');
    if (badgeTom) {
        badgeTom.textContent = `Tom: ${tomOriginal}`;
    }
}

function destacarAcordes(texto) {
    // Regex refinada para destacar acordes com segurança no HTML
    const regexAcordes = /\b([A-G](?:b|#)?(?:m|maj|min|dim|aug|sus)?[0-9]*(?:\/[A-G](?:b|#)?)?)\b/g;
    return texto.replace(regexAcordes, (match) => {
        return `<span class="acorde">${match}</span>`;
    });
}
// Funções de Atalho para os botões da tela
function subirTom() {
    alterarTom(1);  // Sobe 1 semitom
}

function descerTom() {
    alterarTom(-1); // Desce 1 semitom
}





/////////////////////////////////////////////////////////////////////////





