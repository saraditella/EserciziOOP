package controller;

import exceptions.ValoreNonCalcolabileException;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.Random;

public class PiantaOrnamentale extends Pianta {
    private String coloreFiori;
    private int numeroFioritureAnnue;

    public PiantaOrnamentale(String codicePianta, String nomeComune, LocalDate dataPiantumazione, double aCm, String stato, String coloreFiori, int numeroFioritureAnnue) {
        super(codicePianta, nomeComune, dataPiantumazione, aCm, stato);
        this.coloreFiori = coloreFiori;
        this.numeroFioritureAnnue = numeroFioritureAnnue;
    }

    public String getColoreFiori() {
        return coloreFiori;
    }

    public void setColoreFiori(String coloreFiori) {
        this.coloreFiori = coloreFiori;
    }

    public int getNumeroFioritureAnnue() {
        return numeroFioritureAnnue;
    }

    public void setNumeroFioritureAnnue(int numeroFioritureAnnue) {
        this.numeroFioritureAnnue = numeroFioritureAnnue;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PiantaOrnamentale that = (PiantaOrnamentale) o;
        return numeroFioritureAnnue == that.numeroFioritureAnnue && Objects.equals(coloreFiori, that.coloreFiori);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), coloreFiori, numeroFioritureAnnue);
    }

    @Override
    public String toString() {
        return "PiantaOrnamentale{" +
                "coloreFiori='" + coloreFiori + '\'' +
                ", numeroFioritureAnnue=" + numeroFioritureAnnue +
                "} " + super.toString();
    }

    @Override
    public double calcolaValoreBotanico() throws ValoreNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Secca")) {
            throw new ValoreNonCalcolabileException("Impossibile calcolare il valore di una pianta secca");
        }
        return ((double) this.getNumeroFioritureAnnue() * 2) + this.getColoreFiori().length();
    }

    @Override
    public void cura() {
        DayOfWeek oggi = LocalDate.now().getDayOfWeek();
        if(oggi == DayOfWeek.SATURDAY || oggi == DayOfWeek.SUNDAY) {
            this.setNumeroFioritureAnnue(this.getNumeroFioritureAnnue() + 1);
            System.out.println("Pianta ornamentale curata");
        }
    }
}
