package com.cifraparty.cifraparty.entities;

import jakarta.persistence.*;

@Entity 
@Table(name = "avaliacao")
@IdClass(AvaliacaoId.class)
public class Avaliacao {

    @Id // Diz que este campo faz parte da chave primária composta
    @ManyToOne
    @JoinColumn(name = "Usuario_idUsuarioPK") // Coluna no MySQL que guarda o ID do usuário
    private Usuario usuario; // O nome DEVE ser igual ao campo da classe AvaliacaoId

    @Id // Diz que este campo faz parte da chave primária composta
    @ManyToOne
    @JoinColumn(name = "Cifra_idCifraPK") // Coluna no MySQL que guarda o ID da cifra
    private Cifra cifra;     // O nome DEVE ser igual ao campo da classe AvaliacaoId

    @Column(name = "notaAvaliacao", nullable = false)
    private Integer notaAvaliacao; // A nota em si (ex: 1 a 5)

    public Avaliacao(){
    }

    public Avaliacao(Usuario usuario, Cifra cifra, Integer notaAvaliacao) {
        this.usuario = usuario;
        this.cifra = cifra;
        this.notaAvaliacao = notaAvaliacao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Cifra getCifra() {
        return cifra;
    }

    public void setCifra(Cifra cifra) {
        this.cifra = cifra;
    }

    public Integer getNotaAvaliacao() {
        return notaAvaliacao;
    }

    public void setNotaAvaliacao(Integer notaAvaliacao) {
        this.notaAvaliacao = notaAvaliacao;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((usuario == null) ? 0 : usuario.hashCode());
        result = prime * result + ((cifra == null) ? 0 : cifra.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Avaliacao other = (Avaliacao) obj;
        if (usuario == null) {
            if (other.usuario != null)
                return false;
        } else if (!usuario.equals(other.usuario))
            return false;
        if (cifra == null) {
            if (other.cifra != null)
                return false;
        } else if (!cifra.equals(other.cifra))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Avaliacao [usuario=" + usuario + ", cifra=" + cifra + ", notaAvaliacao=" + notaAvaliacao + "]";
    }
}
