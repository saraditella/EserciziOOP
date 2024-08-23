package controller;

import exceptions.ValoreNonCalcolabileException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class PiantaAromatica extends Pianta {
    private int profumoIntensita;
    private boolean commestibile;

    public PiantaAromatica(String codicePianta, String nomeComune, LocalDate dataPiantumazione, double aCm, String stato, int profumoIntensita, boolean commestibile) {
        super(codicePianta, nomeComune, dataPiantumazione, aCm, stato);
        this.profumoIntensita = profumoIntensita;
        this.commestibile = commestibile;
    }

    public int getProfumoIntensita() {
        return profumoIntensita;
    }

    public void setProfumoIntensita(int profumoIntensita) {
        this.profumoIntensita = profumoIntensita;
    }

    public boolean isCommestibile() {
        return commestibile;
    }

    public void setCommestibile(boolean commestibile) {
        this.commestibile = commestibile;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PiantaAromatica that = (PiantaAromatica) o;
        return profumoIntensita == that.profumoIntensita && commestibile == that.commestibile;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), profumoIntensita, commestibile);
    }

    @Override
    public String toString() {
        return "PiantaAromatica{" +
                "profumoIntensita=" + profumoIntensita +
                ", commestibile=" + commestibile +
                "} " + super.toString();
    }

    @Override
    public double calcolaValoreBotanico() throws ValoreNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Secca")) {
            throw new ValoreNonCalcolabileException("Impossibile calcolare il valore di una pianta secca");
        }
        return ((double) this.getaCm() / 10 + this.getProfumoIntensita() + (this.isCommestibile() ? 5 : 0));
    }

    @Override
    public void cura() {
        Random random = new Random();
        this.setProfumoIntensita(this.getProfumoIntensita() + (random.nextInt(3) + 1));
        System.out.println("Pianta aromatica curata");
    }

}
