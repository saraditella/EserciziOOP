package controller;

import exceptions.AttrattivitaNonCalcolabileException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class Mostra extends EventoCulturale{
    private int numeroOpere;
    private String curatore;

    public Mostra(String codiceEvento, String titolo, LocalDate dataEvento, int postiDisponibili, String stato, int numeroOpere, String curatore) {
        super(codiceEvento, titolo, dataEvento, postiDisponibili, stato);
        this.numeroOpere = numeroOpere;
        this.curatore = curatore;
    }

    public int getNumeroOpere() {
        return numeroOpere;
    }

    public void setNumeroOpere(int numeroOpere) {
        this.numeroOpere = numeroOpere;
    }

    public String getCuratore() {
        return curatore;
    }

    public void setCuratore(String curatore) {
        this.curatore = curatore;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Mostra mostra = (Mostra) o;
        return numeroOpere == mostra.numeroOpere && Objects.equals(curatore, mostra.curatore);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroOpere, curatore);
    }

    @Override
    public double calcolaAttrattivita() throws AttrattivitaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Annullato")) {
            throw new AttrattivitaNonCalcolabileException("Impossibile calcolare l'attrattività per un evento annullato");
        }
        return ((double) this.getNumeroOpere() * 0.5) + curatore.length();
    }

    @Override
    public void prenota() {
        Random rand = new Random();
        this.setPostiDisponibili(this.getPostiDisponibili() - rand.nextInt(3) + 1);
        if(this.getPostiDisponibili() <= 0) {
            this.setStato("Concluso");
        }
    }
}
