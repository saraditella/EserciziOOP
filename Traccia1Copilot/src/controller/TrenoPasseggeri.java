package controller;

import exceptions.EfficienzaNonCalcolabileException;

import java.io.Serializable;
import java.util.Objects;
import java.util.Random;

public class TrenoPasseggeri extends Treno implements Serializable {
    private int numeroPasseggeri;
    private static final long serialVersionUID = 1L;

    public TrenoPasseggeri(int codiceTreno, String destinazione, int kmTotali, int numeroPasseggeri) {
        super(codiceTreno, destinazione, kmTotali);
        this.numeroPasseggeri = numeroPasseggeri;
    }

    public TrenoPasseggeri(int codiceTreno, String destinazione, int kmTotali, String stato, int numeroPasseggeri) {
        super(codiceTreno, destinazione, kmTotali, stato);
        this.numeroPasseggeri = numeroPasseggeri;
    }

    public int getNumeroPasseggeri() {
        return numeroPasseggeri;
    }

    public void setNumeroPasseggeri(int numeroPasseggeri) {
        this.numeroPasseggeri = numeroPasseggeri;
    }

    @Override
    public String toString() {
        return "TrenoPasseggeri{" +
                "numeroPasseggeri=" + numeroPasseggeri +
                "} " + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        TrenoPasseggeri that = (TrenoPasseggeri) o;
        return numeroPasseggeri == that.numeroPasseggeri;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroPasseggeri);
    }

    @Override
    public double calcolaEfficienza() throws EfficienzaNonCalcolabileException {
        if(!this.getStato().equalsIgnoreCase("In viaggio")) {
            throw new EfficienzaNonCalcolabileException("Il treno deve prima partire per poter capire quanto è efficiente");
        }
        return this.getNumeroPasseggeri() / (double) this.getKmTotali();
    }

    @Override
    public void avanza() {
        if(this.getStato().equalsIgnoreCase("In viaggio")) {
            Random rand = new Random();
            this.riduciKmResidui(rand.nextInt(100 - 50 + 1) + 50);
        }
    }
}
