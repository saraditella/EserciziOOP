package controller;

import exceptions.PotenzaNonCalcolabileException;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public abstract class UnitaNavale implements Comparable<UnitaNavale>, Operabile, Serializable {
    private String codiceUnita;
    private String nome;
    private LocalDate dataVaro;
    private String stato;
    public static final long serialVersionUID = 1L;

    public UnitaNavale(String codiceUnita, String nome, LocalDate dataVaro, String stato) {
        this.codiceUnita = codiceUnita;
        this.nome = nome;
        this.dataVaro = dataVaro;
        this.stato = stato;
    }

    public String getCodiceUnita() {
        return codiceUnita;
    }

    public void setCodiceUnita(String codiceUnita) {
        this.codiceUnita = codiceUnita;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataVaro() {
        return dataVaro;
    }

    public void setDataVaro(LocalDate dataVaro) {
        this.dataVaro = dataVaro;
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UnitaNavale that = (UnitaNavale) o;
        return Objects.equals(codiceUnita, that.codiceUnita) && Objects.equals(nome, that.nome) && Objects.equals(dataVaro, that.dataVaro) && Objects.equals(stato, that.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceUnita, nome, dataVaro, stato);
    }

    @Override
    public String toString() {
        return "UnitaNavale{" +
                "codiceUnita='" + codiceUnita + '\'' +
                ", nome='" + nome + '\'' +
                ", dataVaro=" + dataVaro +
                ", stato='" + stato + '\'' +
                '}';
    }

    public abstract double calcolaPotenza() throws PotenzaNonCalcolabileException;

    @Override
    public int compareTo(UnitaNavale altra) {
        return this.getDataVaro().compareTo(altra.getDataVaro());
    }

    @Override
    public abstract void eseguiMissione();
}
