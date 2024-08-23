package controller;

import exceptions.BadDateException;

import java.time.LocalDate;
import java.util.Objects;

public class Membro extends Registrazione {
    private String nomeAzienda;
    private int numeroTessera;

    public Membro(String nome, String cognome, LocalDate dataDiRegistrazione, String nomeAzienda, int numeroTessera) throws BadDateException {
        super(nome, cognome, dataDiRegistrazione);
        this.nomeAzienda = nomeAzienda;
        this.numeroTessera = numeroTessera;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Membro membro = (Membro) o;
        return numeroTessera == membro.numeroTessera && Objects.equals(nomeAzienda, membro.nomeAzienda);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), nomeAzienda, numeroTessera);
    }

    @Override
    public String toString() {
        return "Membro{" +
                "nomeAzienda='" + nomeAzienda + '\'' +
                ", numeroTessera=" + numeroTessera +
                "} " + super.toString();
    }

    @Override
    public boolean isInRitardo() {
        if(this.getDataDiRegistrazione().isAfter(LocalDate.of(2025, 5, 18)))  {
            return true;
        }
        return false;
    }

    @Override
    public int calcolaCosto() {
        int costo;
            if(this.isInRitardo()) {
                costo = 550;
            } else {
                costo = 500;
            }
        return costo;
    }
}
