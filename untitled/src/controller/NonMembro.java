package controller;

import exceptions.BadDateException;

import java.time.LocalDate;
import java.util.Objects;

public class NonMembro extends Registrazione {
    String nomeAzienda;

    public NonMembro(String nome, String cognome, LocalDate dataDiRegistrazione, String nomeAzienda) throws BadDateException {
        super(nome, cognome, dataDiRegistrazione);
        this.nomeAzienda = nomeAzienda;
    }

    public String getNomeAzienda() {
        return nomeAzienda;
    }

    public void setNomeAzienda(String nomeAzienda) {
        this.nomeAzienda = nomeAzienda;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        NonMembro nonMembro = (NonMembro) o;
        return Objects.equals(nomeAzienda, nonMembro.nomeAzienda);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), nomeAzienda);
    }

    @Override
    public String toString() {
        return "NonMembro{" +
                "nomeAzienda='" + nomeAzienda + '\'' +
                "} " + super.toString();
    }

    @Override
    public boolean isInRitardo() {
        if(this.getDataDiRegistrazione().isAfter(LocalDate.of(2025, 5, 20))) {
            return true;
        }
        return false;
    }

    @Override
    public int calcolaCosto() {
        int costo;
        if(this.isInRitardo()) {
           costo = 650;
        } else {
            costo = 600;
        }
        return costo;
    }
}
