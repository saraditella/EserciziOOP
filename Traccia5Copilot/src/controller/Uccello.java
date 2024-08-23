package controller;

import exceptions.RecuperabilitaNonCalcolabileException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class Uccello extends AnimaleSelvatico {
    private double aperturaAlare;
    private boolean volante;

    public Uccello(String id, String specie, LocalDate dataIngresso, int pesoKg, String stato, double aperturaAlare, boolean vola) {
        super(id, specie, dataIngresso, pesoKg, stato);
        this.aperturaAlare = aperturaAlare;
        this.volante = vola;
    }

    public double getAperturaAlare() {
        return aperturaAlare;
    }

    public void setAperturaAlare(double aperturaAlare) {
        this.aperturaAlare = aperturaAlare;
    }

    public boolean isVolante() {
        return volante;
    }

    public void setVolante(boolean volante) {
        this.volante = volante;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Uccello uccello = (Uccello) o;
        return Double.compare(aperturaAlare, uccello.aperturaAlare) == 0 && volante == uccello.volante;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), aperturaAlare, volante);
    }

    @Override
    public String toString() {
        return "Uccello{" +
                "aperturaAlare=" + aperturaAlare +
                ", vola=" + volante +
                "} " + super.toString();
    }

    @Override
    public double calcolaRecuperabilita() throws RecuperabilitaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Deceduto")) {
            throw new RecuperabilitaNonCalcolabileException("Impossibile calcolare la recuperabilità di un animale deceduto");
        }
        return (this.getAperturaAlare() / (10 + (this.isVolante() ? 5 : - 5)));
    }

    @Override
    public void tratta() {
        Random rand = new Random();
        this.setPesoKg(this.getPesoKg() - (rand.nextInt(5) + 1));
        System.out.println("Uccello trattato");
    }
}
