package controller;

import exceptions.SquadreUgualiException;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Objects;

public abstract class Partita {
    private Squadra squadra1;
    private Squadra squadra2;
    private int[] risultato;
    private LocalDate data;

    public Partita(Squadra squadra1, Squadra squadra2) throws SquadreUgualiException {
        if(squadra1.equals(squadra2)) {
            throw new SquadreUgualiException("Le squadre devono essere diverse");
        }
        this.squadra1 = squadra1;
        this.squadra2 = squadra2;
        this.risultato = new int[]{0, 0};
        this.data = LocalDate.now();
    }

    public Squadra getSquadra1() {
        return squadra1;
    }

    public void setSquadra1(Squadra squadra1) {
        this.squadra1 = squadra1;
    }

    public Squadra getSquadra2() {
        return squadra2;
    }

    public void setSquadra2(Squadra squadra2) {
        this.squadra2 = squadra2;
    }

    public int[] getRisultato() {
        return risultato;
    }

    public void setRisultato(int[] risultato) {
        this.risultato = risultato;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Partita partita = (Partita) o;
        return Objects.equals(squadra1, partita.squadra1) && Objects.equals(squadra2, partita.squadra2) && Objects.deepEquals(risultato, partita.risultato) && Objects.equals(data, partita.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(squadra1, squadra2, Arrays.hashCode(risultato), data);
    }

    @Override
    public String toString() {
        return "Partita{" +
                "squadra1=" + squadra1 +
                ", squadra2=" + squadra2 +
                ", risultato=" + risultato +
                ", data=" + data +
                '}';
    }

    public abstract void gioca();
}
