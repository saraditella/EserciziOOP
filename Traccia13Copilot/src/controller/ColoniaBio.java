package controller;

import exceptions.ImpattoNonCalcolabileException;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public abstract class ColoniaBio implements Serializable, Comparable<ColoniaBio>, Testabile {
    private String codiceColonia;
    private String nome;
    private LocalDate dataInoculo;
    private int durataCrescitaOre;
    private String stato;

    public ColoniaBio(String codiceColonia, String nome, LocalDate dataInoculo, int durataCrescitaOre, String stato) {
        this.codiceColonia = codiceColonia;
        this.nome = nome;
        this.dataInoculo = dataInoculo;
        this.durataCrescitaOre = durataCrescitaOre;
        this.stato = stato;
    }

    public String getCodiceColonia() {
        return codiceColonia;
    }

    public void setCodiceColonia(String codiceColonia) {
        this.codiceColonia = codiceColonia;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataInoculo() {
        return dataInoculo;
    }

    public void setDataInoculo(LocalDate dataInoculo) {
        this.dataInoculo = dataInoculo;
    }

    public int getDurataCrescitaOre() {
        return durataCrescitaOre;
    }

    public void setDurataCrescitaOre(int durataCrescitaOre) {
        this.durataCrescitaOre = durataCrescitaOre;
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
        if (!(o instanceof ColoniaBio that)) return false;
        return durataCrescitaOre == that.durataCrescitaOre && Objects.equals(codiceColonia, that.codiceColonia) && Objects.equals(nome, that.nome) && Objects.equals(dataInoculo, that.dataInoculo) && Objects.equals(stato, that.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceColonia, nome, dataInoculo, durataCrescitaOre, stato);
    }

    @Override
    public String toString() {
        return "ColoniaBio{" +
                "codiceColonia='" + codiceColonia + '\'' +
                ", nome='" + nome + '\'' +
                ", dataInoculo=" + dataInoculo +
                ", durataCrescitaOre=" + durataCrescitaOre +
                ", stato='" + stato + '\'' +
                '}';
    }

    @Override
    public int compareTo(ColoniaBio a) {
        return this.getDataInoculo().compareTo(a.getDataInoculo());
    }

    public abstract double calcolaImpatto() throws ImpattoNonCalcolabileException;

    @Override
    public abstract void test();
}
