package controller;

import exceptions.EfficienzaNonCalcolabileException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.Random;

public class SalaRiunioni extends SalaConferenze {
    private int numeroSedute;

    public SalaRiunioni(String codiceSala, String edificio, LocalDate dataUltimoUtilizzo, String stato, int numeroSedute) {
        super(codiceSala, edificio, dataUltimoUtilizzo, stato);
        this.numeroSedute = numeroSedute;
    }

    public int getNumeroSedute() {
        return numeroSedute;
    }

    public void setNumeroSedute(int numeroSedute) {
        this.numeroSedute = numeroSedute;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SalaRiunioni that)) return false;
        if (!super.equals(o)) return false;
        return numeroSedute == that.numeroSedute;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroSedute);
    }

    @Override
    public String toString() {
        return "SalaRiunioni{" +
                "numeroSedute=" + numeroSedute +
                "} " + super.toString();
    }

    @Override
    public double calcolaEfficienza() throws EfficienzaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Non utilizzabile")) {
            throw new EfficienzaNonCalcolabileException("Impossibile calcolare l'efficienza di una sala non utilizzabile");
        }
        return (double) this.getNumeroSedute() / ChronoUnit.DAYS.between(this.getDataUltimoUtilizzo(), LocalDate.now());
    }

    @Override
    public void eseguiTurno() {
        Random rand = new Random();
        System.out.println("Sala riunione usata per una seduta");
        this.setNumeroSedute(Math.max(0, this.getNumeroSedute() - (rand.nextInt(3) + 1)));
    }
}
