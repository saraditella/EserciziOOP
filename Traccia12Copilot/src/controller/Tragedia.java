package controller;

import exceptions.GradimentoNonCalcolabileException;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class Tragedia extends Spettacolo {
    private int numeroMortiInScena;
    private boolean autoreClassico;

    public Tragedia(String codiceSpettacolo, String titolo, LocalDate dataRapresentazione, int durataMinuti, String stato, int numeroMortiInScena, boolean autoreClassico) {
        super(codiceSpettacolo, titolo, dataRapresentazione, durataMinuti, stato);
        this.numeroMortiInScena = numeroMortiInScena;
        this.autoreClassico = autoreClassico;
    }

    public int getNumeroMortiInScena() {
        return numeroMortiInScena;
    }

    public void setNumeroMortiInScena(int numeroMortiInScena) {
        this.numeroMortiInScena = numeroMortiInScena;
    }

    public boolean isAutoreClassico() {
        return autoreClassico;
    }

    public void setAutoreClassico(boolean autoreClassico) {
        this.autoreClassico = autoreClassico;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tragedia tragedia)) return false;
        if (!super.equals(o)) return false;
        return numeroMortiInScena == tragedia.numeroMortiInScena && autoreClassico == tragedia.autoreClassico;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroMortiInScena, autoreClassico);
    }

    @Override
    public String toString() {
        return "Tragedia{" +
                "numeroMortiInScena=" + numeroMortiInScena +
                ", autoreClassico=" + autoreClassico +
                "} " + super.toString();
    }

    @Override
    public double calcolaGradimento() throws GradimentoNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Annullato")) {
            throw new GradimentoNonCalcolabileException("Impossibile calcolare il gradimento di un evento annullato");
        }
        return (this.getNumeroMortiInScena() * 3) + (this.isAutoreClassico() ? 10 : 0);
    }

    @Override
    public void prova() {
        System.out.println("Tragedia provata");
        DayOfWeek oggi = LocalDate.now().getDayOfWeek();
        if (oggi == DayOfWeek.MONDAY || oggi == DayOfWeek.THURSDAY) {
            this.setNumeroMortiInScena(this.getNumeroMortiInScena() + 1);
        }
    }
}
