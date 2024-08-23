package controller;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Automezzo {
    private String marca;
    private String modello;
    private int numeroCavalli;
    private String targa;
    private LocalDate dataPrestito;
    private boolean disponibile;

    public Automezzo(String marca, String modello, int numeroCavalli, String targa) {
        this.marca = marca;
        this.modello = modello;
        this.numeroCavalli = numeroCavalli;
        this.targa = targa;
        this.dataPrestito = null;
        this.disponibile = true;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModello() {
        return modello;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public int getNumeroCavalli() {
        return numeroCavalli;
    }

    public void setNumeroCavalli(int numeroCavalli) {
        this.numeroCavalli = numeroCavalli;
    }

    public String getTarga() {
        return targa;
    }

    public void setTarga(String targa) {
        this.targa = targa;
    }

    public LocalDate getDataPrestito() {
        return dataPrestito;
    }

    public void setDataPrestito(LocalDate dataPrestito) {
        this.dataPrestito = dataPrestito;
    }

    public boolean isDisponibile() {
        return disponibile;
    }

    public void setDisponibile(boolean disponibile) {
        this.disponibile = disponibile;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Automezzo automezzo = (Automezzo) o;
        return numeroCavalli == automezzo.numeroCavalli && Objects.equals(marca, automezzo.marca) && Objects.equals(modello, automezzo.modello) && Objects.equals(targa, automezzo.targa);
    }

    @Override
    public int hashCode() {
        return Objects.hash(marca, modello, numeroCavalli, targa);
    }

    @Override
    public String toString() {
        return "Automezzo{" +
                "marca='" + marca + '\'' +
                ", modello='" + modello + '\'' +
                ", numeroCavalli=" + numeroCavalli +
                ", targa='" + targa + '\'' +
                '}';
    }

    public void prestito(LocalDate data) {
        if (this.isDisponibile()) {
            this.setDataPrestito(data);
            this.setDisponibile(false);
        }
    }

    public abstract double reso(LocalDate data);
}
