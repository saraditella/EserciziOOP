package controller;

import exceptions.ProduttivitaNonCalcolabileException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class ColtivazioneFrutto extends Coltivazione {
    private int numeroFrutti;
    private String coloreFrutti;

    public ColtivazioneFrutto(String id, String nomePianta, LocalDate dataImpianto, double altezzaCm, String stato, int numeroFrutti, String coloreFrutti) {
        super(id, nomePianta, dataImpianto, altezzaCm, stato);
        this.numeroFrutti = numeroFrutti;
        this.coloreFrutti = coloreFrutti;
    }

    public int getNumeroFrutti() {
        return numeroFrutti;
    }

    public void setNumeroFrutti(int numeroFrutti) {
        this.numeroFrutti = numeroFrutti;
    }

    public String getColoreFrutti() {
        return coloreFrutti;
    }

    public void setColoreFrutti(String coloreFrutti) {
        this.coloreFrutti = coloreFrutti;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ColtivazioneFrutto that = (ColtivazioneFrutto) o;
        return numeroFrutti == that.numeroFrutti && Objects.equals(coloreFrutti, that.coloreFrutti);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroFrutti, coloreFrutti);
    }

    @Override
    public String toString() {
        return "ColtivazioneFrutto{" +
                "numeroFrutti=" + numeroFrutti +
                ", coloreFrutti='" + coloreFrutti + '\'' +
                "} " + super.toString();
    }

    @Override
    public double calcolaProduttivita() throws ProduttivitaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Estinta")) {
            throw new ProduttivitaNonCalcolabileException("Impossibile calcolare la produzione di una coltivazione estinta");
        }
        return (this.getNumeroFrutti() * 1.2) + this.getColoreFrutti().length();
    }

    @Override
    public void gestisci() {
        Random random = new Random();
        this.setNumeroFrutti(getNumeroFrutti() + random.nextInt(5) + 1);
        System.out.println("Coltivazione da frutto gestita");
    }
}
