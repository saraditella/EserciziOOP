package controller;

import exceptions.ValoreNonCalcolabileException;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public abstract class Pianta implements Comparable<Pianta>, Curabile, Serializable {
    private String codicePianta;
    private String nomeComune;
    private LocalDate dataPiantumazione;
    private double aCm;
    private String stato; //"In crescita", "Fiorita", "Potata", "Secca"
    private static final long serialVersionUID = 1L;

    public Pianta(String codicePianta, String nomeComune, LocalDate dataPiantumazione, double aCm, String stato) {
        this.codicePianta = codicePianta;
        this.nomeComune = nomeComune;
        this.dataPiantumazione = dataPiantumazione;
        this.aCm = aCm;
        this.stato = stato;
    }

    public String getCodicePianta() {
        return codicePianta;
    }

    public void setCodicePianta(String codicePianta) {
        this.codicePianta = codicePianta;
    }

    public String getNomeComune() {
        return nomeComune;
    }

    public void setNomeComune(String nomeComune) {
        this.nomeComune = nomeComune;
    }

    public LocalDate getDataPiantumazione() {
        return dataPiantumazione;
    }

    public void setDataPiantumazione(LocalDate dataPiantumazione) {
        this.dataPiantumazione = dataPiantumazione;
    }

    public double getaCm() {
        return aCm;
    }

    public void setaCm(double aCm) {
        this.aCm = aCm;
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
        Pianta pianta = (Pianta) o;
        return Double.compare(aCm, pianta.aCm) == 0 && Objects.equals(codicePianta, pianta.codicePianta) && Objects.equals(nomeComune, pianta.nomeComune) && Objects.equals(dataPiantumazione, pianta.dataPiantumazione) && Objects.equals(stato, pianta.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codicePianta, nomeComune, dataPiantumazione, aCm, stato);
    }

    @Override
    public String toString() {
        return "Pianta{" +
                "codicePianta='" + codicePianta + '\'' +
                ", nomeComune='" + nomeComune + '\'' +
                ", dataPiantumazione=" + dataPiantumazione +
                ", aCm=" + aCm +
                ", stato='" + stato + '\'' +
                '}';
    }

    @Override
    public int compareTo(Pianta altra) {
        return this.getDataPiantumazione().compareTo(altra.getDataPiantumazione());
    }

    public abstract double calcolaValoreBotanico() throws ValoreNonCalcolabileException;

    @Override
    public abstract void cura();
}
