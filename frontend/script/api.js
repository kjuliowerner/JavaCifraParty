const API_URL = "http://localhost:8080";

// Exemplo de função genérica para buscar dados
async function apiGet(endpoint) {
    try {
        const response = await `${API_URL}${endpoint}`;
        const respostaFetch = await fetch(response);
        if (!respostaFetch.ok) {
            throw new Error(`Erro na requisição: ${respostaFetch.status}`);
        }
        return await respostaFetch.json();
    } catch (error) {
        console.error("Erro de conexão com o back-end:", error);
        return null;
    }
}