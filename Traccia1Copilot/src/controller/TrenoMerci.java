package controller;

import exceptions.EfficienzaNonCalcolabileException;

import java.io.Serializable;
import java.util.Objects;
import java.util.Random;

public class TrenoMerci extends Treno implements Serializable {
    private int tonnellateCarico;
    private static final long serialVersionUID = 1L;

    public TrenoMerci(int codiceTreno, String destinazione, int kmTotali, int tonnellateCarico) {
        super(codiceTreno, destinazione, kmTotali);
        this.tonnellateCarico = tonnellateCarico;
    }

    public TrenoMerci(int codiceTreno, String destinazione, int kmTotali, String stato, int tonnellateCarico) {
        super(codiceTreno, destinazione, kmTotali, stato);
        this.tonnellateCarico = tonnellateCarico;
    }

    public int getTonnellateCarico() {
        return tonnellateCarico;
    }

    public void setTonnellateCarico(int tonnellateCarico) {
        this.tonnellateCarico = tonnellateCarico;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        TrenoMerci that = (TrenoMerci) o;
        return tonnellateCarico == that.tonnellateCarico;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), tonnellateCarico);
    }

    @Override
    public String toString() {
        return "TrenoMerci{" +
                "tonnellateCarico=" + tonnellateCarico +
                "} " + super.toString();
    }

    @Override
    public double calcolaEfficienza() throws EfficienzaNonCalcolabileException {
        if(!this.getStato().equalsIgnoreCase("In viaggio")) {
            throw new EfficienzaNonCalcolabileException("Il treno deve prima partire per poter capire quanto è efficiente");
        }
        return this.getTonnellateCarico() / (double) getKmTotali();
    }
    @Override
    public void avanza() {
        Random rand = new Random();
        riduciKmResidui(rand.nextInt(80 - 30 + 1) + 30);
    }
}
