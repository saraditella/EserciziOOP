package model;

import exceptions.AzioneException;
import exceptions.EnergiaInsufficienteException;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Objects;

public abstract class  CreaturaFantastica implements Creatura, Serializable {
    private String nome;
    private int eta;
    private int energia;
    private static final long serialVersionUID = 1L;

    public CreaturaFantastica(String nome, int eta) {
        this.nome = nome;
        this.eta = eta;
        this.energia = 100;
    }

    @Override
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getEta() {
        return eta;
    }

    public void setEta(int eta) {
        this.eta = eta;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    @Override
    public String toString() {
        return "CreaturaFantastica{" +
                "nome='" + nome + '\'' +
                ", eta=" + eta +
                ", energia=" + energia +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CreaturaFantastica that = (CreaturaFantastica) o;
        return eta == that.eta && energia == that.energia && Objects.equals(nome, that.nome);
    }

    public void dormi() {
        this.energia = 100;
    }

    public abstract void emettiVerso();

    public abstract void eseguiAzione(CreaturaFantastica creaturaFantastica) throws AzioneException;

    public void consumaEnergia(int valore) {
        if(valore > this.energia) {
            this.energia = 0;
            throw new EnergiaInsufficienteException("Energia insufficiente");
        }
        this.energia -= valore;
    }
}
