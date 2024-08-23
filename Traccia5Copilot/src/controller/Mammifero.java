package controller;

import exceptions.RecuperabilitaNonCalcolabileException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class Mammifero extends AnimaleSelvatico {
    private int numeroZampe;
    private boolean aggressivo;

    public Mammifero(String id, String specie, LocalDate dataIngresso, int pesoKg, String stato, int numeroZampe, boolean aggressivo) {
        super(id, specie, dataIngresso, pesoKg, stato);
        this.numeroZampe = numeroZampe;
        this.aggressivo = aggressivo;
    }

    public int getNumeroZampe() {
        return numeroZampe;
    }

    public void setNumeroZampe(int numeroZampe) {
        this.numeroZampe = numeroZampe;
    }

    public boolean isAggressivo() {
        return aggressivo;
    }

    public void setAggressivo(boolean aggressivo) {
        this.aggressivo = aggressivo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Mammifero mammifero = (Mammifero) o;
        return numeroZampe == mammifero.numeroZampe && aggressivo == mammifero.aggressivo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroZampe, aggressivo);
    }

    @Override
    public String toString() {
        return "Mammifero{" +
                "numeroZampe=" + numeroZampe +
                ", aggressivo=" + aggressivo +
                "} " + super.toString();
    }

    @Override
    public double calcolaRecuperabilita() throws RecuperabilitaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Deceduto")) {
            throw new RecuperabilitaNonCalcolabileException("Impossibile calcolare la recuperabilità di un animale deceduto");
        }
        int aggressivita = this.isAggressivo() ? -5 : 5;
        return ((double) (this.getPesoKg()) / (this.getNumeroZampe() + aggressivita));
    }

    @Override
    public void tratta() {
        Random rand = new Random();
        this.setPesoKg((int) (this.getPesoKg() - (rand.nextDouble() * (2.0 - 0.5))));
        System.out.println("Mammifero trattato");
    }
}
