package com.cifraparty.cifraparty.dtos;

public class AvaliacaoRequestDTO {

    private Integer notaAvaliacao;
    private Long idUsuario;
    private Long idCifra;

    public AvaliacaoRequestDTO(){
    }

    public Integer getNotaAvaliacao() {
        return notaAvaliacao;
    }

    public void setNotaAvaliacao(Integer notaAvaliacao) {
        this.notaAvaliacao = notaAvaliacao;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Long getIdCifra() {
        return idCifra;
    }

    public void setIdCifra(Long idCifra) {
        this.idCifra = idCifra;
    }
}
