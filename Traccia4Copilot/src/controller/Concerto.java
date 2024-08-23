package controller;

import exceptions.AttrattivitaNonCalcolabileException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class Concerto extends EventoCulturale {
    private String genereMusicale;
    private int durataMinuti;

    public Concerto(String codiceEvento, String titolo, LocalDate dataEvento, int postiDisponibili, String stato, String genereMusicale, int durataMinuti) {
        super(codiceEvento, titolo, dataEvento, postiDisponibili, stato);
        this.genereMusicale = genereMusicale;
        this.durataMinuti = durataMinuti;
    }

    public String getGenereMusicale() {
        return genereMusicale;
    }

    public void setGenereMusicale(String genereMusicale) {
        this.genereMusicale = genereMusicale;
    }

    public int getDurataMinuti() {
        return durataMinuti;
    }

    public void setDurataMinuti(int durataMinuti) {
        this.durataMinuti = durataMinuti;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Concerto concerto = (Concerto) o;
        return durataMinuti == concerto.durataMinuti && Objects.equals(genereMusicale, concerto.genereMusicale);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), genereMusicale, durataMinuti);
    }

    @Override
    public String toString() {
        return "Concerto{" +
                "genereMusicale='" + genereMusicale + '\'' +
                ", durataMinuti=" + durataMinuti +
                "} " + super.toString();
    }

    @Override
    public double calcolaAttrattivita() throws AttrattivitaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Annullato")) {
            throw new AttrattivitaNonCalcolabileException("Impossibile calcolare l'attrattività per un evento annullato");
        }
        return ((double) this.getDurataMinuti()) / (10 + this.getGenereMusicale().length());
    }

    @Override
    public void prenota() {
        Random rand = new Random();
        this.setPostiDisponibili(this.getPostiDisponibili() - rand.nextInt(5) + 1);
        if(this.getPostiDisponibili() <= 0) {
            this.setStato("Concluso");
        }
    }
}
