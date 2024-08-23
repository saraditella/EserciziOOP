package controller;

import exceptions.RischioNonCalcolabileException;

import java.util.Objects;
import java.util.Random;

public class MissioneScientifica extends MissioneSpaziale{
    private int distanzaPostazione;

    public MissioneScientifica(String nome, int distanzaObiettivo, int durata, String stato, int distanzaPostazione) {
        super(nome, distanzaObiettivo, durata, stato);
        this.distanzaPostazione = distanzaPostazione;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        MissioneScientifica that = (MissioneScientifica) o;
        return distanzaPostazione == that.distanzaPostazione;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), distanzaPostazione);
    }

    public int getDistanzaPostazione() {
        return distanzaPostazione;
    }

    public void setDistanzaPostazione(int distanzaPostazione) {
        this.distanzaPostazione = distanzaPostazione;
    }

    @Override
    public String toString() {
        return "MissioneScientifica{" +
                "distanzaPostazione=" + distanzaPostazione +
                "} " + super.toString();
    }

    @Override
    public double calcolaRischio() throws RischioNonCalcolabileException {
        if(!this.getStato().equalsIgnoreCase("In corso")) {
            throw new RischioNonCalcolabileException("Rischio non calcolabile");
        }

      return (this.getDistanzaPostazione() * 0.0005) + (this.getDurata() * 365 * 0.2);
    }

    @Override
    public void esplora() {
        Random rand = new Random();
        this.setDistanzaPostazione(this.getDistanzaPostazione() + (rand.nextInt((-200) - (-500) +1) + (-500)));
    }
}
