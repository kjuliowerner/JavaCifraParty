const API = 'http://localhost:8080';


const inputAvatar = document.getElementById("inputAvatar");
const avatarPreview = document.getElementById("avatarPreview");
const formulario = document.getElementById('perfilForm');

avatarPreview.addEventListener("click", () => inputAvatar.click());

avatarPreview.addEventListener("keydown", (event) => {
  if (event.key === "Enter" || event.key === " ") {
    event.preventDefault();
    inputAvatar.click();
  }
});

inputAvatar.addEventListener("change", () => {
  const arquivo = inputAvatar.files[0];

  if (!arquivo) return;

  if (!arquivo.type.startsWith("image/")) {
    alert("Escolha um arquivo de imagem.");
    inputAvatar.value = "";
    return;
  }

  avatarPreview.src = URL.createObjectURL(arquivo);
});

function habilitarCampo(idCampo){
    const input = document.getElementById(idCampo);
    input.disabled = false; // Tira o bloqueio do input
    input.focus();
}

function fazerLogout() {
    localStorage.removeItem('usuarioLogado');
    
    window.location.href = 'login.html';
}


formulario.addEventListener('submit', (event) => {
    event.preventDefault(); 

    // Pega os valores atualizados dos inputs
    const nomeAtualizado = document.getElementById('nome').value;
    const emailAtualizado = document.getElementById('email').value;

    // FormData envia os campos de texto e o arquivo da foto na mesma requisição.
    const dadosAtualizados = new FormData();
    dadosAtualizados.append('nomeUsuario', nomeAtualizado);
    dadosAtualizados.append('emailUsuario', emailAtualizado);

    const arquivoAvatar = inputAvatar.files[0];
    if (arquivoAvatar) {
        dadosAtualizados.append('fotoPerfil', arquivoAvatar);
    }

    const usuarioSalvo = JSON.parse(localStorage.getItem('usuarioLogado'));
    const idUsuario = usuarioSalvo ? usuarioSalvo.idUsuarioPK : null; 

    fetch(`${API}/usuarios/${idUsuario}`, {
        method: 'PUT', 
        body: dadosAtualizados
    })
    .then(response => {
        if (response.ok) {
            Swal.fire('Sucesso!', 'Seus dados foram atualizados!', 'success');
            
            // Opcional: Travar os campos de novo após salvar
            document.getElementById('nome').disabled = true;
            document.getElementById('email').disabled = true;
        } else {
            Swal.fire('Erro', 'Não foi possível salvar as alterações.', 'error');
        }
    })
    .catch(error => {
        console.error('Erro na requisição:', error);
        Swal.fire('Erro', 'Falha de conexão com o servidor.', 'error');
    });
});

// Assim que a página carregar, busca os dados no back-end
window.addEventListener('DOMContentLoaded', () => {

    const idUsuario = usuarioSalvo.idUsuarioPK;

    fetch(`${API}/usuarios/${idUsuario}`, {
        method: 'GET',
        headers: {
            'Content-Type': 'application/json'
        }
    })
    .then(response => response.json())
    .then(dadosUsuario => {
        // Preenche os campos do formulário com os dados que vieram do Java
        document.getElementById('nome').value = dadosUsuario.nomeUsuario;
        document.getElementById('email').value = dadosUsuario.emailUsuario;
        document.getElementById('nomeUsuario').textContent = dadosUsuario.nomeUsuario;

        if (dadosUsuario.fotoPerfil) {
            avatarPreview.src = dadosUsuario.fotoPerfil;
        }
        
        // Atualiza o texto "Olá, nome" lá no topo
        document.getElementById('nomeUsuario').textContent = dadosUsuario.nomeUsuario;
    })
    .catch(error => {
        console.error('Erro ao buscar dados do usuário:', error);
        document.getElementById("nomeUsuario").textContent = "Visitante";
    });
});
