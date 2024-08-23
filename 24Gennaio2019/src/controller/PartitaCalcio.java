package controller;

import exceptions.SquadreUgualiException;

import java.util.Objects;
import java.util.Random;

public class PartitaCalcio extends Partita{
    private double costo;

    public PartitaCalcio(Squadra squadra1, Squadra squadra2) throws SquadreUgualiException {
        super(squadra1, squadra2);
        this.costo = 0;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PartitaCalcio that = (PartitaCalcio) o;
        return Double.compare(costo, that.costo) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), costo);
    }

    @Override
    public String toString() {
        return "PartitaCalcio{" +
                "costo=" + costo +
                "} " + super.toString();
    }

    @Override
    public void gioca() {
        Random rand = new Random();
        int goal1 = rand.nextInt(11);
        int goal2 = rand.nextInt(11);
        int[] risultato = new int[]{goal1, goal2};
        setRisultato(risultato);
        getSquadra1().incrementaPartite();
        getSquadra2().incrementaPartite();
        if(goal1 > goal2) {
            getSquadra1().aggiungiPunti(3);

            getSquadra1().addebita(100.0 / 3);
            getSquadra2().addebita((100.0 / 3) * 2);

        } else if( goal1 == goal2) {
            getSquadra1().aggiungiPunti(1);
            getSquadra2().aggiungiPunti(1);

            getSquadra2().addebita(50);
            getSquadra1().addebita(50);

        } else {
            getSquadra2().aggiungiPunti(3);

            getSquadra2().addebita(100.0 / 3.0);
            getSquadra1().addebita((100.0 / 3.0) * 2);
        }
    }
}
