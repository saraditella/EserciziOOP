package controller;

import exceptions.PotenzaNonCalcolabileException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class CacciatorPediniere extends UnitaNavale {
    private int numeroMissili;
    private double velocitaMassima;

    public CacciatorPediniere(String codiceUnita, String nome, LocalDate dataVaro, String stato, int numeroMissili, double velocitaMassima) {
        super(codiceUnita, nome, dataVaro, stato);
        this.numeroMissili = numeroMissili;
        this.velocitaMassima = velocitaMassima;
    }

    public int getNumeroMissili() {
        return numeroMissili;
    }

    public void setNumeroMissili(int numeroMissili) {
        this.numeroMissili = numeroMissili;
    }

    public double getVelocitaMassima() {
        return velocitaMassima;
    }

    public void setVelocitaMassima(double velocitaMassima) {
        this.velocitaMassima = velocitaMassima;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        CacciatorPediniere that = (CacciatorPediniere) o;
        return numeroMissili == that.numeroMissili && Double.compare(velocitaMassima, that.velocitaMassima) == 0;
    }

    @Override
    public String toString() {
        return "CacciatorPediniere{" +
                "numeroMissili=" + numeroMissili +
                ", velocitaMassima=" + velocitaMassima +
                "} " + super.toString();
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroMissili, velocitaMassima);
    }

    @Override
    public double calcolaPotenza() throws PotenzaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Ritirata")) {
            throw new PotenzaNonCalcolabileException("Impossibile calcolare la potenza di una nave ritirata.");
        }
        return (this.getNumeroMissili() * 1.5) + this.getVelocitaMassima();
    }

    @Override
    public void eseguiMissione() {
        Random random = new Random();
        this.setNumeroMissili(this.getNumeroMissili() - random.nextInt(3) + 1);
        System.out.println("Eseguita missione del cacciatorPediniere");
    }
}
