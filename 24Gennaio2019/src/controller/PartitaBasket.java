package controller;

import exceptions.SquadreUgualiException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class PartitaBasket extends Partita {
    private int tempiSupplementari;

    public PartitaBasket(Squadra squadra1, Squadra squadra2) throws SquadreUgualiException {
        super(squadra1, squadra2);
        this.tempiSupplementari = 0;
    }

    public int getTempiSupplementari() {
        return tempiSupplementari;
    }

    public void setTempiSupplementari(int tempiSupplementari) {
        this.tempiSupplementari = tempiSupplementari;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PartitaBasket that = (PartitaBasket) o;
        return tempiSupplementari == that.tempiSupplementari;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), tempiSupplementari);
    }

    @Override
    public String toString() {
        return "PartitaBasket{" +
                "tempiSupplementari=" + tempiSupplementari +
                "} " + super.toString();
    }

    public void aggiungiSupplementari() {
        this.tempiSupplementari++;
    }

    @Override
    public void gioca() {
        Random rand = new Random();
        int punti1 = rand.nextInt(80 - 60 + 1) + 60;
        int punti2 = rand.nextInt(80 - 60 + 1) + 60;
        int[] risultato =  new int[] {punti1, punti2};
        this.setRisultato(risultato);
        while(punti1 == punti2) {
            punti1 += rand.nextInt(21);
            punti2 += rand.nextInt(21);
            this.aggiungiSupplementari();
        }
        if(punti1 > punti2) {
            this.getSquadra1().aggiungiPunti(2);
        } else {
            this.getSquadra2().aggiungiPunti(2);
        }
        this.getSquadra1().incrementaPartite();
        this.getSquadra2().incrementaPartite();

    }
}
