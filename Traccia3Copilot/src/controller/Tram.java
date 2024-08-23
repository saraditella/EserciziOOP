package controller;

import exceptions.EfficienzaNonCalcolabileException;

import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.Random;

public class Tram extends MezzoUrbano implements Serializable {
    private int numeroCarrozze;
    private static final long SerialVersionUID = 1L;

    public Tram(int codiceMezzo, int linea, LocalDate dataUltimaRevisione, String stato, int numeroCarrozze) {
        super(codiceMezzo, linea, dataUltimaRevisione, stato);
        this.numeroCarrozze = numeroCarrozze;
    }

    public int getNumeroCarrozze() {
        return numeroCarrozze;
    }

    public void setNumeroCarrozze(int numeroCarrozze) {
        this.numeroCarrozze = numeroCarrozze;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Tram tram = (Tram) o;
        return numeroCarrozze == tram.numeroCarrozze;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroCarrozze);
    }

    @Override
    public String toString() {
        return "Tram{" +
                "numeroCarrozze=" + numeroCarrozze +
                "} " + super.toString();
    }

    @Override
    public double calcolaEfficienza() throws EfficienzaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Fuori servizio")) {
            throw new EfficienzaNonCalcolabileException("Non si può calcolare l'efficienza di un mezzo fuori servizio.");
        }
        LocalDate start = this.getDataUltimaRevisione();
        LocalDate end = LocalDate.now();
        long giorni = ChronoUnit.DAYS.between(start, end);
        return ((double) this.getNumeroCarrozze() * 10) / giorni;
    }

    @Override
    public void eseguiCorsa() {
        System.out.println("Corsa effettuata");
        DayOfWeek giorno = LocalDate.now().getDayOfWeek();
        if(giorno == DayOfWeek.SATURDAY || giorno == DayOfWeek.SUNDAY) {
            if(this.getNumeroCarrozze() > 0) {
                this.setNumeroCarrozze(this.getNumeroCarrozze() - 1);
                System.out.println("Corsa festiva: ridotta una carrozza. Carrozze rimanenti: " + this.getNumeroCarrozze());
            } else {
                System.out.println("Corsa feriale: nessuna carrozza rimossa.");
            }
        }

    }
}
