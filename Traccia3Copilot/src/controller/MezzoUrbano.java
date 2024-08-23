package controller;

import exceptions.EfficienzaNonCalcolabileException;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public abstract class MezzoUrbano implements Comparable<MezzoUrbano>, Operabile, Serializable {
    private int codiceMezzo;
    private int linea;
    private LocalDate dataUltimaRevisione;
    private String stato;
    private static final long SerialVersionUID = 1L;

    public MezzoUrbano(int codiceMezzo, int linea, LocalDate dataUltimaRevisione, String stato) {
        if(dataUltimaRevisione.isAfter(LocalDate.now())) {
            throw new RuntimeException("La data di revisione deve essere antecedente alla data odierna");
        }
        this.codiceMezzo = codiceMezzo;
        this.linea = linea;
        this.dataUltimaRevisione = dataUltimaRevisione;
        this.stato = stato;
    }

    public int getCodiceMezzo() {
        return codiceMezzo;
    }

    public void setCodiceMezzo(int codiceMezzo) {
        this.codiceMezzo = codiceMezzo;
    }

    public int getLinea() {
        return linea;
    }

    public void setLinea(int linea) {
        this.linea = linea;
    }

    public LocalDate getDataUltimaRevisione() {
        return dataUltimaRevisione;
    }

    public void setDataUltimaRevisione(LocalDate dataUltimaRevisione) {
        if(dataUltimaRevisione.isAfter(LocalDate.now())) {
            throw new RuntimeException("La data di revisione deve essere antecedente alla data odierna");
        }
        this.dataUltimaRevisione = dataUltimaRevisione;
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
        MezzoUrbano that = (MezzoUrbano) o;
        return codiceMezzo == that.codiceMezzo && linea == that.linea && Objects.equals(dataUltimaRevisione, that.dataUltimaRevisione) && Objects.equals(stato, that.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceMezzo, linea, dataUltimaRevisione, stato);
    }

    @Override
    public String toString() {
        return "MezzoUrbano{" +
                "codiceMezzo=" + codiceMezzo +
                ", linea=" + linea +
                ", dataUltimaRevisione=" + dataUltimaRevisione +
                ", stato='" + stato + '\'' +
                '}';
    }

    public abstract double calcolaEfficienza() throws EfficienzaNonCalcolabileException;

    @Override
    public int compareTo(MezzoUrbano altro) {
        return this.getDataUltimaRevisione().compareTo(altro.getDataUltimaRevisione());
    }

    public abstract void eseguiCorsa();
}
