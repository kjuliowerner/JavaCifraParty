const API = 'http://localhost:8080';

document.addEventListener('DOMContentLoaded', function () {
    const formCadastro = document.querySelector('form'); 
    const nomeInput = document.getElementById('nome'); 
    const emailInput = document.getElementById('email'); 
    const senhaInput = document.getElementById('senha');
    const confirmarSenhaInput = document.getElementById('confirmarSenha');

    if (formCadastro) {
        formCadastro.addEventListener('submit', function (event) { 
            event.preventDefault(); 
            
            // Pega os valores removendo espaços em branco nas pontas
            const nome = nomeInput.value.trim();
            const email = emailInput.value.trim();
            const senha = senhaInput.value.trim();
            const confirmarSenha = confirmarSenhaInput.value.trim();

            // Pequena validação
            if (nome === '' || email === '' || senha === '' || confirmarSenha === '') {
                Swal.fire({
                    icon: 'error',
                    title: 'Oops...',
                    text: 'Por favor, preencha todos os campos antes de continuar.'
                });
                event.preventDefault(); // Impede o envio se estiver vazio
                return;
            }

            if (senha !== confirmarSenha) {
                Swal.fire({
                    icon: 'error',
                    title: 'Oops...',
                    text: 'As senhas não coincidem. Por favor, verifique e tente novamente.'
                });
                event.preventDefault(); // Impede o envio se as senhas não coincidirem
                return;
            }

            const dadosParaEnvio = {
                nomeUsuario: nome,
                emailUsuario: email,
                senhaUsuario: senha,
                tipoUsuario: 'COMMON'
            };

            fetch(`${API}/usuarios`, { 
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(dadosParaEnvio)
            })
            .then(async response => {

                if (response.ok) {
                    Swal.fire({
                        icon: 'success',
                        title: 'Cadastro realizado com sucesso!',
                        text: 'Você será redirecionado para a página de login.'
                    }).then(() => {
                        window.location.href = 'login.html';
                    });
                } else {
                    const erroTexto = await response.text();
                    Swal.fire({
                        icon: 'error',
                        title: 'Não foi possível cadastrar',
                        text: erroTexto || 'Este e-mail já está em uso ou os dados são inválidos.'
                    });
                }
            })
            .catch(error => {
                console.error('Erro ao enviar os dados:', error);
                Swal.fire({
                    icon: 'error',
                    title: 'Erro no cadastro',
                    text: 'Ocorreu um erro ao tentar cadastrar. Por favor, tente novamente.'
                });
            });
        });
    }
});
