package controller;

import exceptions.AffidabilitaNonCalcolabileException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.Random;

public class SensoreTemperatura extends DispositivoSmart {
    private double precisione;

    public SensoreTemperatura(String idDispositivo, String ambiente, LocalDate dataUltimaManutenzione, String stato, double precisione) {
        super(idDispositivo, ambiente, dataUltimaManutenzione, stato);
        this.precisione = precisione;
    }

    public double getPrecisione() {
        return precisione;
    }

    public void setPrecisione(double precisione) {
        this.precisione = precisione;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SensoreTemperatura that)) return false;
        if (!super.equals(o)) return false;
        return Double.compare(precisione, that.precisione) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), precisione);
    }

    @Override
    public String toString() {
        return "SensoreTemperatura{" +
                "precisione=" + precisione +
                "} " + super.toString();
    }

    @Override
    public double calcolaAffidabilita() throws AffidabilitaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Disattivato")) {
            throw new AffidabilitaNonCalcolabileException("Impossibile calcolare l'affidabilià di un dispositivo disattivato");
        }
        return this.getPrecisione() / ChronoUnit.DAYS.between(this.getDataUltimaManutenzione(), LocalDate.now());
    }

    @Override
    public void eseguiCicloOperativo() {
        Random rand = new Random();
        System.out.println("Sensore di temperatura avviato per il ciclo operativo");
        this.setPrecisione(this.getPrecisione() - (0.1 + (rand.nextDouble()) * (0.5 - 0.1)));
    }
}
