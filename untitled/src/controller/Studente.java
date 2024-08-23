package controller;

import exceptions.BadDateException;

import java.time.LocalDate;
import java.util.Objects;

public class Studente extends Registrazione{
    public String nomeUniversità;
    String Tipologia;

    public Studente(String nome, String cognome, LocalDate dataDiRegistrazione, String nomeUniversità, String tipologia) throws BadDateException {
        super(nome, cognome, dataDiRegistrazione);
        this.nomeUniversità = nomeUniversità;
        Tipologia = tipologia;
    }

    public String getNomeUniversità() {
        return nomeUniversità;
    }

    public void setNomeUniversità(String nomeUniversità) {
        this.nomeUniversità = nomeUniversità;
    }

    public String getTipologia() {
        return Tipologia;
    }

    public void setTipologia(String tipologia) {
        Tipologia = tipologia;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Studente studente = (Studente) o;
        return Objects.equals(nomeUniversità, studente.nomeUniversità) && Objects.equals(Tipologia, studente.Tipologia);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), nomeUniversità, Tipologia);
    }

    @Override
    public String toString() {
        return "Studente{" +
                "nomeUniversità='" + nomeUniversità + '\'' +
                ", Tipologia='" + Tipologia + '\'' +
                "} " + super.toString();
    }
    @Override
    public boolean isInRitardo() {
        if(this.getDataDiRegistrazione().isAfter(LocalDate.of(2025, 5, 13))) {
            return true;
        }
        return false;
    }

    @Override
    public int calcolaCosto() {
        int costo;
            if(isInRitardo()) {
                costo = 300;
            } else {
                costo = 250;
            }
        return costo;
    }
}
