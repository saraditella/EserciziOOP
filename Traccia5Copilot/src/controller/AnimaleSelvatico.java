package controller;

import exceptions.RecuperabilitaNonCalcolabileException;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public abstract class AnimaleSelvatico implements Comparable<AnimaleSelvatico>, Trattabile, Serializable {
    private String id;
    private String specie;
    private LocalDate dataIngresso;
    private int pesoKg;
    private String stato;
    private static final long serialVersionUID = 1L;

    public AnimaleSelvatico(String id, String specie, LocalDate dataIngresso, int pesoKg, String stato) {
        this.id = id;
        this.specie = specie;
        this.dataIngresso = dataIngresso;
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

    public LocalDate getDataIngresso() {
        return dataIngresso;
    }

    public void setDataIngresso(LocalDate dataIngresso) {
        this.dataIngresso = dataIngresso;
    }

    public int getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(int pesoKg) {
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
        AnimaleSelvatico that = (AnimaleSelvatico) o;
        return pesoKg == that.pesoKg && Objects.equals(id, that.id) && Objects.equals(specie, that.specie) && Objects.equals(dataIngresso, that.dataIngresso) && Objects.equals(stato, that.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, specie, dataIngresso, pesoKg, stato);
    }

    @Override
    public String toString() {
        return "AnimaleSelvatico{" +
                "id='" + id + '\'' +
                ", specie='" + specie + '\'' +
                ", dataIngresso=" + dataIngresso +
                ", pesoKg=" + pesoKg +
                ", stato='" + stato + '\'' +
                '}';
    }

    public abstract double calcolaRecuperabilita() throws RecuperabilitaNonCalcolabileException;

    @Override
    public int compareTo(AnimaleSelvatico altro) {
        return this.getDataIngresso().compareTo(altro.getDataIngresso());
    }

    @Override
    public abstract void tratta();
}
