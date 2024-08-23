package controller;

import exceptions.EfficienzaNonCalcolabileException;

import java.io.Serializable;
import java.util.Objects;
import java.util.SequencedCollection;

public abstract class Treno implements Movibile, Serializable {
    private int codiceTreno;
    private String destinazione;
    private int kmTotali;
    private String stato;
    private static final long serialVersionUID = 1L;

    public Treno(int codiceTreno, String destinazione, int kmTotali) {
        this.codiceTreno = codiceTreno;
        this.destinazione = destinazione;
        this.kmTotali = kmTotali;
        this.stato = "In deposito";
    }

    public Treno(int codiceTreno, String destinazione, int kmTotali, String stato) {
        this.codiceTreno = codiceTreno;
        this.kmTotali = kmTotali;
        this.destinazione = destinazione;
        this.stato = stato;
    }

    public int getCodiceTreno() {
        return codiceTreno;
    }

    public void setCodiceTreno(int codiceTreno) {
        this.codiceTreno = codiceTreno;
    }

    public String getDestinazione() {
        return destinazione;
    }

    public void setDestinazione(String destinazione) {
        this.destinazione = destinazione;
    }

    public int getKmTotali() {
        return kmTotali;
    }

    public void setKmTotali(int kmTotali) {
        this.kmTotali = kmTotali;
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Treno treno = (Treno) o;
        return codiceTreno == treno.codiceTreno && kmTotali == treno.kmTotali && Objects.equals(destinazione, treno.destinazione) && Objects.equals(stato, treno.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceTreno, destinazione, kmTotali, stato);
    }

    @Override
    public String toString() {
        return "Treno{" +
                "codiceTreno=" + codiceTreno +
                ", destinazione='" + destinazione + '\'' +
                ", kmTotali=" + kmTotali +
                ", stato='" + stato + '\'' +
                '}';
    }

    public void parti() {
        if(this.getStato().equalsIgnoreCase("In deposito")) {
            this.setStato("In viaggio");
        }
    }
    public void riduciKmResidui(int kmTolti) {
        setKmTotali(this.getKmTotali() - kmTolti);
        if(this.getKmTotali() <= 0) {
            this.setStato("Arrivato");
        }
    }

    @Override
    public abstract void avanza();

    public abstract double calcolaEfficienza() throws EfficienzaNonCalcolabileException;
}
