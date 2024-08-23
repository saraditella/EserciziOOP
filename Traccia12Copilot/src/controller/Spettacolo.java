package controller;

import exceptions.GradimentoNonCalcolabileException;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public abstract class Spettacolo implements Comparable<Spettacolo>, Serializable, Provabile {
    private String codiceSpettacolo;
    private String titolo;
    private LocalDate dataRapresentazione;
    private int durataMinuti;
    private String stato; //"Programmato", "In tournée", "Concluso", "Annullato"
    private static final long serialVersionUID = 1L;

    public Spettacolo(String codiceSpettacolo, String titolo, LocalDate dataRapresentazione, int durataMinuti, String stato) {
        this.codiceSpettacolo = codiceSpettacolo;
        this.titolo = titolo;
        this.dataRapresentazione = dataRapresentazione;
        this.durataMinuti = durataMinuti;
        this.stato = stato;
    }

    public String getCodiceSpettacolo() {
        return codiceSpettacolo;
    }

    public void setCodiceSpettacolo(String codiceSpettacolo) {
        this.codiceSpettacolo = codiceSpettacolo;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public LocalDate getDataRapresentazione() {
        return dataRapresentazione;
    }

    public void setDataRapresentazione(LocalDate dataRapresentazione) {
        this.dataRapresentazione = dataRapresentazione;
    }

    public int getDurataMinuti() {
        return durataMinuti;
    }

    public void setDurataMinuti(int durataMinuti) {
        this.durataMinuti = durataMinuti;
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
        if (!(o instanceof Spettacolo that)) return false;
        return durataMinuti == that.durataMinuti && Objects.equals(codiceSpettacolo, that.codiceSpettacolo) && Objects.equals(titolo, that.titolo) && Objects.equals(dataRapresentazione, that.dataRapresentazione) && Objects.equals(stato, that.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceSpettacolo, titolo, dataRapresentazione, durataMinuti, stato);
    }

    @Override
    public String toString() {
        return "Spettacolo{" +
                "codiceSpettacolo='" + codiceSpettacolo + '\'' +
                ", titolo='" + titolo + '\'' +
                ", dataRapresentazione=" + dataRapresentazione +
                ", durataMinuti=" + durataMinuti +
                ", stato='" + stato + '\'' +
                '}';
    }

    @Override
    public int compareTo(Spettacolo altro) {
        return this.getDataRapresentazione().compareTo(altro.getDataRapresentazione());
    }

    public abstract double calcolaGradimento() throws GradimentoNonCalcolabileException;

    @Override
    public abstract void prova();
}
