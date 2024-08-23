package controller;

import exceptions.EfficienzaNonCalcolabileException;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.Random;

public class Autobus extends MezzoUrbano implements Serializable {
    private int numeroPosti;
    private static final long SerialVersionUID = 1L;

    public Autobus(int codiceMezzo, int linea, LocalDate dataUltimaRevisione, String stato, int numeroPosti) {
        super(codiceMezzo, linea, dataUltimaRevisione, stato);
        this.numeroPosti = numeroPosti;
    }

    public int getNumeroPosti() {
        return numeroPosti;
    }

    public void setNumeroPosti(int numeroPosti) {
        this.numeroPosti = numeroPosti;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Autobus autobus = (Autobus) o;
        return numeroPosti == autobus.numeroPosti;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroPosti);
    }

    @Override
    public String toString() {
        return "Autobus{" +
                "numeroPosti=" + numeroPosti +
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
        return ((double) this.getNumeroPosti()) / giorni;
    }

    @Override
    public void eseguiCorsa() {
        System.out.println("Corsa effettuata");
        Random random = new Random();
        this.setNumeroPosti(this.getNumeroPosti() - (random.nextInt(5) + 1));
    }


}
