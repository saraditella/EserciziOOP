package controller;

import exceptions.RischioNonCalcolabileException;

import java.util.Objects;
import java.util.Random;

public class MissioneOrbitale extends MissioneSpaziale {
    private int altitudineOrbita;

    public MissioneOrbitale(String nome, int distanzaObiettivo, int durata, String stato, int altitudineOrbita) {
        super(nome, distanzaObiettivo, durata, stato);
        this.altitudineOrbita = altitudineOrbita;
    }

    public int getAltitudineOrbita() {
        return altitudineOrbita;
    }

    public void setAltitudineOrbita(int altitudineOrbita) {
        this.altitudineOrbita = altitudineOrbita;
    }

    @Override
    public String toString() {
        return "MissioneOrbitale{" +
                "altitudineOrbita=" + altitudineOrbita +
                "} " + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        MissioneOrbitale that = (MissioneOrbitale) o;
        return altitudineOrbita == that.altitudineOrbita;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), altitudineOrbita);
    }

    @Override
    public double calcolaRischio() throws RischioNonCalcolabileException {
        if (!this.getStato().equalsIgnoreCase("In corso")) {
            throw new RischioNonCalcolabileException("Impossibile calcolare il rischio");
        }
        double rischio = this.getDurata() * 365 * 0.01;
        if (this.getAltitudineOrbita() < 33) {
            rischio += 0.1;
        } else {
            rischio += 0.2;
        }
        return rischio;
    }

    @Override
    public void esplora() {
        Random rand = new Random();
        this.setAltitudineOrbita(rand.nextInt(100-(-100) + 1 ) + (-100));
        this.setDistanzaObiettivo(getDistanzaObiettivo() - (rand.nextInt(200 - 100 + 1) + 100));
    }
}

