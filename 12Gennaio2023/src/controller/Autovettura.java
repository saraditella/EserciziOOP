package controller;

import exceptions.AutoSpentaException;

import java.util.Objects;

public abstract class Autovettura {
    private String nome;
    private int numCavalli;
    private double tempoImpiegato;
    private boolean accesa;

    public Autovettura(String nome, int numavalli) {
        this.nome = nome;
        this.numCavalli = numavalli;
        this.tempoImpiegato = 0;
        this.accesa = false;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNumCavalli() {
        return numCavalli;
    }

    public void setNumCavalli(int numCavalli) {
        this.numCavalli = numCavalli;
    }

    public double getTempoImpiegato() {
        return tempoImpiegato;
    }

    public void setTempoImpiegato(double tempoImpiegato) {
        this.tempoImpiegato = tempoImpiegato;
    }

    public boolean isAccesa() {
        return accesa;
    }

    public void setAccesa(boolean accesa) {
        this.accesa = accesa;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Autovettura that = (Autovettura) o;
        return numCavalli == that.numCavalli && tempoImpiegato == that.tempoImpiegato && Objects.equals(nome, that.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, numCavalli, tempoImpiegato);
    }

    @Override
    public String toString() {
        return "Autovettura{" +
                "nome='" + nome + '\'' +
                ", numavalli=" + numCavalli +
                ", tempoImpiegato=" + tempoImpiegato +
                '}';
    }

    public void start() {
        this.setAccesa(true);
    }
    public void stop() {
        this.setAccesa(false);
        this.setTempoImpiegato(0.0);
    }

    public abstract double getTempoGiro(int km, int numeroCurve, int numeroRettilinei) throws AutoSpentaException;
}
