package controller;

import exceptions.PopolaritaNonCalcolabileException;
import exceptions.PrestitoNonConsentitoException;

import java.util.Objects;

public class Saggio extends Libro {
    private String ambito;

    public Saggio(int codiceISBN, String titolo, String autore, int numeroPagine, String stato, String ambito) {
        super(codiceISBN, titolo, autore, numeroPagine, stato);
        this.ambito = ambito;
    }

    public String getAmbito() {
        return ambito;
    }

    public void setAmbito(String ambito) {
        this.ambito = ambito;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Saggio saggio = (Saggio) o;
        return Objects.equals(ambito, saggio.ambito);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), ambito);
    }

    @Override
    public String toString() {
        return "Saggio{" +
                "ambito='" + ambito + '\'' +
                "} " + super.toString();
    }

    @Override
    public double calcolaPopolarita() throws PopolaritaNonCalcolabileException {
        if(!this.getStato().equalsIgnoreCase("Disponibile") || !this.getStato().equalsIgnoreCase("In prestito")) {
            throw new PopolaritaNonCalcolabileException("Non si può calcolare la popolarità di un libro ritirato o smarrito");
        }
        return ((double) this.getNumeroPagine()) / (10 + ambito.length());
    }

    @Override
    public void presta() throws PrestitoNonConsentitoException {
        if(this.getStato().equalsIgnoreCase("In prestito") || this.getStato().equalsIgnoreCase("Non disponibile")) {
           throw new PrestitoNonConsentitoException("Il libro è già in prestito o non disponibile");
        }
        this.setStato("In prestito");
        System.out.println("l'ambito del libro '" + this.getTitolo() + "' è:" + this.getAmbito());
    }

}
