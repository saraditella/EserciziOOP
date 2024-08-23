package controller;

import exceptions.GradimentoNonCalcolabileException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class Commedia extends Spettacolo {
    private int numeroAtti;
    private String genereComico;

    public Commedia(String codiceSpettacolo, String titolo, LocalDate dataRapresentazione, int durataMinuti, String stato, int numeroAtti, String genereComico) {
        super(codiceSpettacolo, titolo, dataRapresentazione, durataMinuti, stato);
        this.numeroAtti = numeroAtti;
        this.genereComico = genereComico;
    }

    public int getNumeroAtti() {
        return numeroAtti;
    }

    public void setNumeroAtti(int numeroAtti) {
        this.numeroAtti = numeroAtti;
    }

    public String getGenereComico() {
        return genereComico;
    }

    public void setGenereComico(String genereComico) {
        this.genereComico = genereComico;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Commedia commedia)) return false;
        if (!super.equals(o)) return false;
        return numeroAtti == commedia.numeroAtti && Objects.equals(genereComico, commedia.genereComico);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroAtti, genereComico);
    }

    @Override
    public String toString() {
        return "Commedia{" +
                "numeroAtti=" + numeroAtti +
                ", genereComico='" + genereComico + '\'' +
                "} " + super.toString();
    }

    @Override
    public double calcolaGradimento() throws GradimentoNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Annullato")) {
            throw new GradimentoNonCalcolabileException("Impossibile calcolare il gradimento di un evento annullato");
        }
        return (this.getNumeroAtti() * 2) + this.getGenereComico().length();
    }

    @Override
    public void prova() {
        Random random = new Random();
        System.out.println("Commedia provata");
        this.setNumeroAtti(this.getNumeroAtti() + random.nextInt(2) + 1);
    }
}
