const API = 'http://localhost:8080';


document.addEventListener('DOMContentLoaded', function () {
    const formLogin = document.querySelector('form');
    const emailInput = document.getElementById('email');
    const senhaInput = document.getElementById('senha');

    if (formLogin) {
        formLogin.addEventListener('submit', function (event) {
            event.preventDefault(); 

            const email = emailInput.value.trim();
            const senha = senhaInput.value.trim();

            // Pequena validação 
            if (email === '' || senha === '') {
                Swal.fire({
                    icon: 'error',
                    title: 'Oops...',
                    text: 'Por favor, preencha todos os campos antes de continuar.'
                });
                return;
            }

            const dadosParaEnvio = {
                emailUsuario: email,
                senhaUsuario: senha
            };

            fetch(`${API}/usuarios/login`, { 
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(dadosParaEnvio)
            })
            .then(async response => {
                if (response.ok) {
                    const data = await response.json();
                    
                    // Salva os dados do usuário no navegador
                   
                    localStorage.setItem('usuarioLogado', JSON.stringify(data));

                    Swal.fire({
                        icon: 'success',
                        title: 'Login realizado com sucesso!',
                        text: 'Você será redirecionado.'
                    }).then(() => {
                        // Verifica se é admin pelo e-mail ou pela role retornada pelo Java
                        if (email === 'admin@cifraparty.com' || data.tipoUsuario === "ADMIN" && senha === '1234567') {
                            window.location.href = 'admin.html'; 
                        } else {
                            window.location.href = 'index.html'; 
                        }
                    });
                } else {
                    const erroTexto = await response.text();
                    Swal.fire({
                        icon: 'error',
                        title: 'Erro no login',
                        text: erroTexto || 'E-mail ou senha incorretos. Verifique suas credenciais.'
                    });
                }
            })
            .catch(error => {
                console.error('Erro de conexão:', error);
                Swal.fire({
                    icon: 'error',
                    title: 'Erro no servidor',
                    text: 'Ocorreu um erro ao tentar se conectar ao servidor Java.'
                });
            });
        });
    }
});