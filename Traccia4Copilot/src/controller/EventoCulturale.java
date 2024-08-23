package controller;

import exceptions.AttrattivitaNonCalcolabileException;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.Objects;

public abstract class EventoCulturale implements Comparable<EventoCulturale>, Prenotabile {
    private String codiceEvento;
    private String titolo;
    private LocalDate dataEvento;
    private int postiDisponibili;
    private String stato;

    public EventoCulturale(String codiceEvento, String titolo, LocalDate dataEvento, int postiDisponibili, String stato) {
        this.codiceEvento = codiceEvento;
        this.titolo = titolo;
        this.dataEvento = dataEvento;
        this.postiDisponibili = postiDisponibili;
        this.stato = stato;
    }

    public String getCodiceEvento() {
        return codiceEvento;
    }

    public void setCodiceEvento(String codiceEvento) {
        this.codiceEvento = codiceEvento;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public LocalDate getDataEvento() {
        return dataEvento;
    }

    public void setDataEvento(LocalDate dataEvento) {
        this.dataEvento = dataEvento;
    }

    public int getPostiDisponibili() {
        return postiDisponibili;
    }

    public void setPostiDisponibili(int postiDisponibili) {
        this.postiDisponibili = postiDisponibili;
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
        EventoCulturale that = (EventoCulturale) o;
        return postiDisponibili == that.postiDisponibili && Objects.equals(codiceEvento, that.codiceEvento) && Objects.equals(titolo, that.titolo) && Objects.equals(dataEvento, that.dataEvento) && Objects.equals(stato, that.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceEvento, titolo, dataEvento, postiDisponibili, stato);
    }

    @Override
    public String toString() {
        return "EventoCulturale{" +
                "codiceEvento='" + codiceEvento + '\'' +
                ", titolo='" + titolo + '\'' +
                ", dataEvento=" + dataEvento +
                ", postiDisponibili=" + postiDisponibili +
                ", stato='" + stato + '\'' +
                '}';
    }

    @Override
    public int compareTo(EventoCulturale c) {
        return this.getDataEvento().compareTo(c.getDataEvento());
    }

    public abstract double calcolaAttrattivita() throws AttrattivitaNonCalcolabileException;

    @Override
    public abstract void prenota();
}
