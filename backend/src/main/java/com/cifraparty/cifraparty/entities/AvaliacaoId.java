package com.cifraparty.cifraparty.entities;

import java.io.Serializable;

public class AvaliacaoId implements Serializable {
    
    private static final long serialVersionUID = 1L;

    private Long usuario;
    private Long cifra;
    
    public Long getUsuario() {
        return usuario;
    }
    
    public void setUsuario(Long usuario) {
        this.usuario = usuario;
    }
    
    public Long getCifra() {
        return cifra;
    }
    
    public void setCifra(Long cifra) {
        this.cifra = cifra;
    }

    public AvaliacaoId(){
    }

    public AvaliacaoId(Long usuario, Long cifra) {
        this.usuario = usuario;
        this.cifra = cifra;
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
        AvaliacaoId other = (AvaliacaoId) obj;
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
}
