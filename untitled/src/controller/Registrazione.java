package controller;

import exceptions.BadDateException;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Registrazione {
    private String nome;
    private String cognome;
    private LocalDate dataDiRegistrazione;

    public Registrazione(String nome, String cognome, LocalDate dataDiRegistrazione) throws BadDateException {
        if (dataDiRegistrazione.isAfter(LocalDate.of(2025, 9, 1))) {
            throw new BadDateException("La data non può essere successiva al 1-09-2025");
        }
        this.nome = nome;
        this.cognome = cognome;
        this.dataDiRegistrazione = dataDiRegistrazione;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public LocalDate getDataDiRegistrazione() {
        return dataDiRegistrazione;
    }

    public void setDataDiRegistrazione(LocalDate dataDiRegistrazione) throws BadDateException {
        if (dataDiRegistrazione.isAfter(LocalDate.of(2025, 9, 1))) {
            throw new BadDateException("La data non può essere successiva al 1-09-2025");
        }
        this.dataDiRegistrazione = dataDiRegistrazione;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Registrazione that = (Registrazione) o;
        return Objects.equals(nome, that.nome) && Objects.equals(cognome, that.cognome) && Objects.equals(dataDiRegistrazione, that.dataDiRegistrazione);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, cognome, dataDiRegistrazione);
    }

    @Override
    public String toString() {
        return "Registrazione{" +
                "nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", dataDiRegistrazione=" + dataDiRegistrazione +
                '}';
    }

    public abstract boolean isInRitardo();

    public abstract int calcolaCosto();
}