package model;

import exceptions.AzioneException;
import exceptions.EnergiaEsauritaException;

import java.io.Serializable;
import java.util.Objects;

public abstract class Giocatore implements Cloneable, Serializable {
    private String nome;
    private int energia;
    private static final long serialVersionUID = 1L;

    public Giocatore(String nome, int energia) {
        this.nome = nome;
        this.energia = energia;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public void riduciEnergia(int punti) {
        if(punti > this.energia) {
            this.energia = 0;
            throw new EnergiaEsauritaException("Energia insufficiente, impostata a 0");
        }
        this.energia -= energia;
    }

    public void recuperaEnergia(int punti) {
        this.energia += punti;
    }

    public abstract void eseguiAzione(Giocatore g) throws AzioneException;

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(this == null || getClass() != o.getClass()) return false;
        Giocatore g = (Giocatore) o;
        return energia == g.energia && nome.equals(g.nome);
    }

    @Override
    public String toString() {
        return "Giocatore{" +
                "nome='" + nome + '\'' +
                ", energia=" + energia +
                '}';
    }

}


