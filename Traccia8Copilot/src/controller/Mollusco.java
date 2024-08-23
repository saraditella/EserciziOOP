package controller;

import exceptions.AttrattivitaNonCalcolabileException;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.Random;

public class Mollusco extends CreaturaAcquatica {
    private int numeroTentacoli;
    private String colorazione;

    public Mollusco(String id, String specie, LocalDate dataArrivo, double pesoKg, String stato, int numeroTentacoli, String colorazione) {
        super(id, specie, dataArrivo, pesoKg, stato);
        this.numeroTentacoli = numeroTentacoli;
        this.colorazione = colorazione;
    }

    public int getNumeroTentacoli() {
        return numeroTentacoli;
    }

    public void setNumeroTentacoli(int numeroTentacoli) {
        this.numeroTentacoli = numeroTentacoli;
    }

    public String getColorazione() {
        return colorazione;
    }

    public void setColorazione(String colorazione) {
        this.colorazione = colorazione;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Mollusco mollusco = (Mollusco) o;
        return numeroTentacoli == mollusco.numeroTentacoli && Objects.equals(colorazione, mollusco.colorazione);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroTentacoli, colorazione);
    }

    @Override
    public String toString() {
        return "Mollusco{" +
                "numeroTentacoli=" + numeroTentacoli +
                ", colorazione='" + colorazione + '\'' +
                "} " + super.toString();
    }

    @Override
    public double calcolaAttrattivita() throws AttrattivitaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Deceduta")) {
            throw new AttrattivitaNonCalcolabileException("Impossibile calcolare l'attrattività di una creatura morta");
        }
        return this.getNumeroTentacoli() * 1.5 + this.getColorazione().length();
    }

    @Override
    public void gestisci() {
        DayOfWeek oggi = LocalDate.now().getDayOfWeek();
        if( oggi == DayOfWeek.SATURDAY || oggi == DayOfWeek.SUNDAY) {
            this.setNumeroTentacoli(this.getNumeroTentacoli() + 1);
            System.out.println("Mollusco gestito");
        }
    }
}
