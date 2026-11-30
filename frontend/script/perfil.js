const inputAvatar = document.getElementById("urlFoto"); // input de texto da URL
const avatarPreview = document.getElementById("avatarPreview");
const formulario = document.getElementById('perfilForm');

// Variável para guardar a senha atual caso o usuário não queira alterá-la
let senhaAtualDoUsuario = "";

// Se você tiver um input de texto para a URL da foto, atualiza o preview quando o usuário digitar ou colar o link
if (inputAvatar) {
  inputAvatar.addEventListener("input", () => {
    const url = inputAvatar.value.trim();
    if (url) {
      avatarPreview.src = url;
    }
  });
}

function habilitarCampo(idCampo){
    const input = document.getElementById(idCampo);
    if (input) {
        input.disabled = false; 
        input.focus();
    }
}

function fazerLogout() {
    localStorage.removeItem('usuarioLogado');
    window.location.href = 'login.html';
}

formulario.addEventListener('submit', (event) => {
    event.preventDefault(); 

    const nomeAtualizado = document.getElementById('nome').value;
    const emailAtualizado = document.getElementById('email').value;
    const inputSenha = document.getElementById('senha').value;
    const urlFotoAtualizada = inputAvatar ? inputAvatar.value.trim() : "";
    
    // Se o campo de senha estiver preenchido, usa a nova; se estiver vazio, mantém a senha atual que veio do banco
    const senhaFinal = (inputSenha && inputSenha.value.trim() !== "") ? inputSenha.value.trim() : senhaAtualDoUsuario;

    // Monta o objeto JSON puro (compatível com o back-end que espera texto/string)
    const dadosAtualizados = {
        nomeUsuario: nomeAtualizado,
        emailUsuario: emailAtualizado,
        senhaUsuario: senhaFinal,
        fotoPerfilUsuario: urlFotoAtualizada // Envia o link da foto exatamente como o banco espera
    };

    const usuarioSalvo = JSON.parse(localStorage.getItem('usuarioLogado'));
    const idUsuario = usuarioSalvo ? usuarioSalvo.idUsuarioPK : null; 

    fetch(`${API}/usuarios/${idUsuario}`, {
        method: 'PUT', 
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(dadosAtualizados)
    })
    .then(response => {
        if (response.ok) {
            Swal.fire('Sucesso!', 'Seus dados foram atualizados!', 'success');
            
            // Trava os campos novamente após salvar
            document.getElementById('nome').disabled = true;
            document.getElementById('email').disabled = true;
            if(inputSenha) {
                inputSenha.value = ""; // Limpa o campo de senha por segurança
                inputSenha.disabled = true;
            }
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
    /*const dadosSalvos = localStorage.getItem('usuarioLogado');
    if (!dadosSalvos) {
        window.location.href = 'login.html';
        return;
    }*/

    const usuario = JSON.parse(dadosSalvos);
    const idUsuario = usuario.idUsuarioPK || usuario.id;

    fetch(`${API}/usuarios/${idUsuario}`, {
        method: 'GET',
        headers: {
            'Content-Type': 'application/json'
        }
    })
    .then(response => response.json())
    .then(dadosUsuario => {
        document.getElementById('nome').value = dadosUsuario.nomeUsuario || '';
        document.getElementById('email').value = dadosUsuario.emailUsuario || '';
        
        // Preenche o input de texto da URL da foto, caso exista no HTML
        const inputUrlFoto = document.getElementById('urlFoto');
        if (inputUrlFoto) {
            inputUrlFoto.value = dadosUsuario.fotoPerfilUsuario || '';
        }
        
        // Guarda a senha que veio do banco para não dar erro de campo obrigatório no Java
        senhaAtualDoUsuario = dadosUsuario.senhaUsuario || '';

        const oNomeUsuario = document.getElementById('nomeUsuario');
        if (oNomeUsuario) oNomeUsuario.textContent = dadosUsuario.nomeUsuario;

        // Atualiza a imagem de preview se houver uma URL cadastrada
        if (dadosUsuario.fotoPerfilUsuario) {
            avatarPreview.src = dadosUsuario.fotoPerfilUsuario;
        }
    })
    .catch(error => {
        console.error('Erro ao buscar dados do usuário:', error);
        const elNomeUsuario = document.getElementById('nomeUsuario');
        if (elNomeUsuario) elNomeUsuario.textContent = "Visitante";
    });
});