package controller;

import exceptions.RischioNonCalcolabileException;

import java.util.Objects;

public abstract class MissioneSpaziale implements Esplorabile{
    private String nome;
    private int distanzaObiettivo;
    private int durata;
    private String stato;

    public MissioneSpaziale(String nome, int distanzaObiettivo, int durata, String stato) {
        this.nome = nome;
        this.distanzaObiettivo = distanzaObiettivo;
        this.durata = durata;
        this.stato = stato;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getDistanzaObiettivo() {
        return distanzaObiettivo;
    }

    public void setDistanzaObiettivo(int distanzaObiettivo) {
        this.distanzaObiettivo = distanzaObiettivo;
    }

    public int getDurata() {
        return durata;
    }

    public void setDurata(int durata) {
        this.durata = durata;
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }

    @Override
    public String toString() {
        return "MissioneSpaziale{" +
                "nome='" + nome + '\'' +
                ", distanzaObiettivo=" + distanzaObiettivo +
                ", durata=" + durata +
                ", stato='" + stato + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MissioneSpaziale that = (MissioneSpaziale) o;
        return distanzaObiettivo == that.distanzaObiettivo && durata == that.durata && Objects.equals(nome, that.nome) && Objects.equals(stato, that.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, distanzaObiettivo, durata, stato);
    }

    @Override
    public abstract void esplora();

    public abstract double calcolaRischio() throws RischioNonCalcolabileException;
}
