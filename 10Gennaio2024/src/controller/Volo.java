package controller;

import exceptions.ClasseIndisponibileException;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Volo {
    private String codiceVolo;
    private int durataVolo;
    private LocalDate data;
    private int postiDisponibiliEconomy;
    private int postiDisponibiliBusiness;
    private int miglia;

    public Volo(String codiceVolo, int durataVolo, LocalDate data, int postiDisponibiliEconomy, int postiDisponibiliBusiness, int miglia) {
        this.codiceVolo = codiceVolo;
        this.durataVolo = durataVolo;
        this.data = data;
        this.postiDisponibiliEconomy = postiDisponibiliEconomy;
        this.postiDisponibiliBusiness = postiDisponibiliBusiness;
        this.miglia = miglia;
    }

    public String getCodiceVolo() {
        return codiceVolo;
    }

    public void setCodiceVolo(String codiceVolo) {
        this.codiceVolo = codiceVolo;
    }

    public int getDurataVolo() {
        return durataVolo;
    }

    public void setDurataVolo(int durataVolo) {
        this.durataVolo = durataVolo;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public int getPostiDisponibiliEconomy() {
        return postiDisponibiliEconomy;
    }

    public void setPostiDisponibiliEconomy(int postiDisponibiliEconomy) {
        this.postiDisponibiliEconomy = postiDisponibiliEconomy;
    }

    public int getPostiDisponibiliBusiness() {
        return postiDisponibiliBusiness;
    }

    public void setPostiDisponibiliBusiness(int postiDisponibiliBusiness) {
        this.postiDisponibiliBusiness = postiDisponibiliBusiness;
    }

    public int getMiglia() {
        return miglia;
    }

    public void setMiglia(int miglia) {
        this.miglia = miglia;
    }

    public void riduciPostiDisponibili(String classe) {
        if(classe.equalsIgnoreCase("Economy")) {
            this.postiDisponibiliEconomy--;
        } else if (classe.equalsIgnoreCase("Business")) {
            this.postiDisponibiliBusiness--;
        }
    }


    @Override
    public String toString() {
        return "Volo{" +
                "codiceVolo='" + codiceVolo + '\'' +
                ", durataVolo=" + durataVolo +
                ", data=" + data +
                ", postiDisponibiliEconomy=" + postiDisponibiliEconomy +
                ", postiDisponibiliBusiness=" + postiDisponibiliBusiness +
                ", miglia=" + miglia +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Volo volo = (Volo) o;
        return durataVolo == volo.durataVolo && postiDisponibiliEconomy == volo.postiDisponibiliEconomy && postiDisponibiliBusiness == volo.postiDisponibiliBusiness && miglia == volo.miglia && Objects.equals(codiceVolo, volo.codiceVolo) && Objects.equals(data, volo.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceVolo, durataVolo, data, postiDisponibiliEconomy, postiDisponibiliBusiness, miglia);
    }

    public abstract int calcolaPrezzoBiglietto(String classe) throws ClasseIndisponibileException;
}
