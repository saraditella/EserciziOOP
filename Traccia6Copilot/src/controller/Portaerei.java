package controller;

import exceptions.PotenzaNonCalcolabileException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class Portaerei extends UnitaNavale {
    private int numeroVeivoli;
    private double lunghezzaPista;

    public Portaerei(String codiceUnita, String nome, LocalDate dataVaro, String stato, int numeroVeivoli, double lunghezzaPista) {
        super(codiceUnita, nome, dataVaro, stato);
        this.numeroVeivoli = numeroVeivoli;
        this.lunghezzaPista = lunghezzaPista;
    }

    public int getNumeroVeivoli() {
        return numeroVeivoli;
    }

    public void setNumeroVeivoli(int numeroVeivoli) {
        this.numeroVeivoli = numeroVeivoli;
    }

    public double getLunghezzaPista() {
        return lunghezzaPista;
    }

    public void setLunghezzaPista(double lunghezzaPista) {
        this.lunghezzaPista = lunghezzaPista;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Portaerei portaerei = (Portaerei) o;
        return numeroVeivoli == portaerei.numeroVeivoli && Double.compare(lunghezzaPista, portaerei.lunghezzaPista) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroVeivoli, lunghezzaPista);
    }

    @Override
    public String
    toString() {
        return "Portaerei{" +
                "numeroVeivoli=" + numeroVeivoli +
                ", lunghezzaPista=" + lunghezzaPista +
                "} " + super.toString();
    }

    @Override
    public double calcolaPotenza() throws PotenzaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Ritirata")) {
            throw new PotenzaNonCalcolabileException("Impossibile calcolare la potenza di una nave ritirata.");
        }
        return ((double) this.getNumeroVeivoli() * 2) + (this.getLunghezzaPista() / 10);
    }

    @Override
    public void eseguiMissione() {
        Random random = new Random();
        this.setNumeroVeivoli(this.getNumeroVeivoli() - random.nextInt(5) + 1);
        System.out.println("Eseguita missione del cacciatorPediniere");
    }
}
