package controller;

import exceptions.AffidabilitaNonCalcolabileException;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public abstract class BiciclettaCondivisa implements Comparable<BiciclettaCondivisa>, Operabile, Serializable {
    private String codiceBici;
    private String stazioneCorrente;
    private LocalDate dataUltimaManutenzione;
    private String stato;
    private static final long serialVersionUID = 1L;

    public BiciclettaCondivisa(String codiceBici, String stazioneCorrente, LocalDate dataUltimaManutenzione, String stato) {
        this.codiceBici = codiceBici;
        this.stazioneCorrente = stazioneCorrente;
        this.dataUltimaManutenzione = dataUltimaManutenzione;
        this.stato = stato;
    }

    public String getCodiceBici() {
        return codiceBici;
    }

    public void setCodiceBici(String codiceBici) {
        this.codiceBici = codiceBici;
    }

    public String getStazioneCorrente() {
        return stazioneCorrente;
    }

    public void setStazioneCorrente(String stazioneCorrente) {
        this.stazioneCorrente = stazioneCorrente;
    }

    public LocalDate getDataUltimaManutenzione() {
        return dataUltimaManutenzione;
    }

    public void setDataUltimaManutenzione(LocalDate dataUltimaManutenzione) {
        this.dataUltimaManutenzione = dataUltimaManutenzione;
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
        if (!(o instanceof BiciclettaCondivisa that)) return false;
        return Objects.equals(codiceBici, that.codiceBici) && Objects.equals(stazioneCorrente, that.stazioneCorrente) && Objects.equals(dataUltimaManutenzione, that.dataUltimaManutenzione) && Objects.equals(stato, that.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceBici, stazioneCorrente, dataUltimaManutenzione, stato);
    }

    @Override
    public String toString() {
        return "BiciclettaCondivisa{" +
                "codiceBici='" + codiceBici + '\'' +
                ", stazioneCorrente='" + stazioneCorrente + '\'' +
                ", dataUltimaManutenzione=" + dataUltimaManutenzione +
                ", stato='" + stato + '\'' +
                '}';
    }

    public abstract double calcolaAffidabilita() throws AffidabilitaNonCalcolabileException;

    @Override
    public int compareTo(BiciclettaCondivisa b) {
        return this.getDataUltimaManutenzione().compareTo(b.getDataUltimaManutenzione());
    }

    @Override
    public abstract void eseguiTurno();
}
