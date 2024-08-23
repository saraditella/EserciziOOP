package controller;

import exceptions.PopolaritaNonCalcolabileException;
import exceptions.PrestitoNonConsentitoException;

import java.util.Objects;

public class Romanzo extends Libro{
    private String genere;

    public Romanzo(int codiceISBN, String titolo, String autore, int numeroPagine, String stato, String genere) {
        super(codiceISBN, titolo, autore, numeroPagine, stato);
        this.genere = genere;
    }

    public String getGenere() {
        return genere;
    }

    public void setGenere(String genere) {
        this.genere = genere;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Romanzo romanzo = (Romanzo) o;
        return Objects.equals(genere, romanzo.genere);
    }

    @Override
    public String toString() {
        return "Romanzo{" +
                "genere='" + genere + '\'' +
                "} " + super.toString();
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), genere);
    }

    @Override
    public double calcolaPopolarita() throws PopolaritaNonCalcolabileException {
        if(!this.getStato().equalsIgnoreCase("Disponibile") || !this.getStato().equalsIgnoreCase("In prestito")) {
            throw new PopolaritaNonCalcolabileException("Non si può calcolare la popolarità di un libro ritirato o smarrito");
        }
        return ((double) this.getNumeroPagine()) / (10 + genere.length());
    }

    @Override
    public void presta() throws PrestitoNonConsentitoException {
        if(this.getStato().equalsIgnoreCase("In prestito") || this.getStato().equalsIgnoreCase("Non disponibile")) {
            throw new PrestitoNonConsentitoException("Il libro è già in prestito o non disponibile");
        }
        this.setStato("In prestito");
        System.out.println("Il genere del libro '" + this.getTitolo() + "' è:" + this.getGenere());
    }
}
