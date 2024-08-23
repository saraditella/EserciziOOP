package controller;

import exceptions.ProduttivitaNonCalcolabileException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class ColtivazioneFoglia extends Coltivazione {
    private double superficieFogliare;
    private boolean foglieCommestibili;

    public ColtivazioneFoglia(String id, String nomePianta, LocalDate dataImpianto, double altezzaCm, String stato, double superficieFogliare, boolean foglieCommestibili) {
        super(id, nomePianta, dataImpianto, altezzaCm, stato);
        this.superficieFogliare = superficieFogliare;
        this.foglieCommestibili = foglieCommestibili;
    }

    public double getSuperficieFogliare() {
        return superficieFogliare;
    }

    public void setSuperficieFogliare(double superficieFogliare) {
        this.superficieFogliare = superficieFogliare;
    }

    public boolean isFoglieCommestibili() {
        return foglieCommestibili;
    }

    public void setFoglieCommestibili(boolean foglieCommestibili) {
        this.foglieCommestibili = foglieCommestibili;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ColtivazioneFoglia that = (ColtivazioneFoglia) o;
        return Double.compare(superficieFogliare, that.superficieFogliare) == 0 && foglieCommestibili == that.foglieCommestibili;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), superficieFogliare, foglieCommestibili);
    }

    @Override
    public String toString() {
        return "ColtivazioneFoglia{" +
                "superficieFogliare=" + superficieFogliare +
                ", foglieCommestibili=" + foglieCommestibili +
                "} " + super.toString();
    }

    @Override
    public double calcolaProduttivita() throws ProduttivitaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Estinta")) {
            throw new ProduttivitaNonCalcolabileException("Impossibile calcolare la produzione di una coltivazione estinta");
        }
        return (this.getSuperficieFogliare() / 10) + (this.isFoglieCommestibili() ? 5 : 0);
    }

    @Override
    public void gestisci() {
        Random random = new Random();
        this.setSuperficieFogliare(getSuperficieFogliare() + (random.nextInt(50 - 10 + 1) + 10));
        System.out.println("Coltivazione a foglia gestita");
    }
}
