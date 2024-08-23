package controller;

import exceptions.PopolaritaNonCalcolabileException;
import exceptions.PrestitoNonConsentitoException;

import java.util.Objects;

public abstract class Libro implements Prestabile {
    private int codiceISBN;
    private String titolo;
    private String autore;
    private int numeroPagine;
    private String stato;

    public Libro(int codiceISBN, String titolo, String autore, int numeroPagine, String stato) {
        this.codiceISBN = codiceISBN;
        this.titolo = titolo;
        this.autore = autore;
        this.numeroPagine = numeroPagine;
        this.stato = stato;
    }

    public int getCodiceISBN() {
        return codiceISBN;
    }

    public void setCodiceISBN(int codiceISBN) {
        this.codiceISBN = codiceISBN;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public String getAutore() {
        return autore;
    }

    public void setAutore(String autore) {
        this.autore = autore;
    }

    public int getNumeroPagine() {
        return numeroPagine;
    }

    public void setNumeroPagine(int numeroPagine) {
        this.numeroPagine = numeroPagine;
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
        Libro libro = (Libro) o;
        return codiceISBN == libro.codiceISBN && numeroPagine == libro.numeroPagine && Objects.equals(titolo, libro.titolo) && Objects.equals(autore, libro.autore) && Objects.equals(stato, libro.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceISBN, titolo, autore, numeroPagine, stato);
    }

    @Override
    public String toString() {
        return "Libro{" +
                "codiceISBN=" + codiceISBN +
                ", titolo='" + titolo + '\'' +
                ", autore='" + autore + '\'' +
                ", numeroPagine=" + numeroPagine +
                ", stato='" + stato + '\'' +
                '}';
    }

    public abstract double calcolaPopolarita() throws PopolaritaNonCalcolabileException;

    public abstract void presta() throws PrestitoNonConsentitoException;
}


