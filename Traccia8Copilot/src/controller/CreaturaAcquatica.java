package controller;

import exceptions.AttrattivitaNonCalcolabileException;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public abstract class CreaturaAcquatica implements Comparable<CreaturaAcquatica>, Gestibile, Serializable {
    private String id;
    private String specie;
    private LocalDate dataArrivo;
    private double pesoKg;
    private String stato; //"Esibita", "In cura", "Rilasciata", "Deceduta"
    private static final long serialVersionUID = 1L;

    public CreaturaAcquatica(String id, String specie, LocalDate dataArrivo, double pesoKg, String stato) {
        this.id = id;
        this.specie = specie;
        this.dataArrivo = dataArrivo;
        this.pesoKg = pesoKg;
        this.stato = stato;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSpecie() {
        return specie;
    }

    public void setSpecie(String specie) {
        this.specie = specie;
    }

    public LocalDate getDataArrivo() {
        return dataArrivo;
    }

    public void setDataArrivo(LocalDate dataArrivo) {
        this.dataArrivo = dataArrivo;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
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
        CreaturaAcquatica that = (CreaturaAcquatica) o;
        return Double.compare(pesoKg, that.pesoKg) == 0 && Objects.equals(id, that.id) && Objects.equals(specie, that.specie) && Objects.equals(dataArrivo, that.dataArrivo) && Objects.equals(stato, that.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, specie, dataArrivo, pesoKg, stato);
    }

    @Override
    public String toString() {
        return "CreaturaAcquatica{" +
                "id='" + id + '\'' +
                ", specie='" + specie + '\'' +
                ", dataArrivo=" + dataArrivo +
                ", pesoKg=" + pesoKg +
                ", stato='" + stato + '\'' +
                '}';
    }

    public abstract double calcolaAttrattivita() throws AttrattivitaNonCalcolabileException;

    @Override
    public int compareTo(CreaturaAcquatica altra) {
        return this.getDataArrivo().compareTo(altra.getDataArrivo());
    }

    @Override
    public abstract void gestisci();
}
