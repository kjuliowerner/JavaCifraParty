package com.cifraparty.cifraparty.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity 
@Table(name = "lista")
public class Lista {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idListaPK")
    private Long idListaPK;

    @Column(name = "nomeLista", nullable = false, length = 100)
    private String nomeLista;

    @ManyToOne 
    @JoinColumn(name = "Usuario_idUsuarioPK", nullable = false)
    private Usuario usuario;

    @ManyToMany
    @JoinTable(
        name = "lista_cifra",
        joinColumns = @JoinColumn(name = "Lista_idListaPK"),
        inverseJoinColumns = @JoinColumn(name = "Cifra_idCifraPK")
    )
    private List<Cifra> cifras = new ArrayList<>();

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<Cifra> getCifras() {
        return cifras;
    }

    public void setCifras(List<Cifra> cifras) {
        this.cifras = cifras;
    }

    public Long getIdListaPK() {
        return idListaPK;
    }

    public void setIdListaPK(Long idListaPK) {
        this.idListaPK = idListaPK;
    }

    public String getNomeLista() {
        return nomeLista;
    }

    public void setNomeLista(String nomeLista) {
        this.nomeLista = nomeLista;
    }

    public Lista(){
    }

    public Lista(Long idListaPK, String nomeLista) {
        this.idListaPK = idListaPK;
        this.nomeLista = nomeLista;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((idListaPK == null) ? 0 : idListaPK.hashCode());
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
        Lista other = (Lista) obj;
        if (idListaPK == null) {
            if (other.idListaPK != null)
                return false;
        } else if (!idListaPK.equals(other.idListaPK))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Lista [idListaPK=" + idListaPK + ", nomeLista=" + nomeLista + "]";
    }    
}
