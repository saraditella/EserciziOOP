package controller;

import java.util.Objects;

public class Squadra {
    private String nome;
    private int punti;
    private int numeroPartiteGiocate;
    private double budget;

    public Squadra(String nome, double budget) {
        this.nome = nome;
        this.punti = 0;
        this.numeroPartiteGiocate = 0;
        this.budget = budget;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getPunti() {
        return punti;
    }

    public void setPunti(int punti) {
        this.punti = punti;
    }

    public int getNumeroPartiteGiocate() {
        return numeroPartiteGiocate;
    }

    public void setNumeroPartiteGiocate(int numeroPartiteGiocate) {
        this.numeroPartiteGiocate = numeroPartiteGiocate;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Squadra squadra = (Squadra) o;
        return punti == squadra.punti && numeroPartiteGiocate == squadra.numeroPartiteGiocate && Double.compare(budget, squadra.budget) == 0 && Objects.equals(nome, squadra.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, punti, numeroPartiteGiocate, budget);
    }

    @Override
    public String toString() {
        return "Squadra{" +
                "nome='" + nome + '\'' +
                ", punti=" + punti +
                ", numeroPartiteGiocate=" + numeroPartiteGiocate +
                ", budget=" + budget +
                '}';
    }

    public void aggiungiPunti(int punti) {
        this.punti += punti;
    }

    public void incrementaPartite() {
        this.numeroPartiteGiocate++;
    }

    public void addebita(double costo) {
        budget -= costo;
    }
}
