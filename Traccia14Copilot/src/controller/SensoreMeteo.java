package controller;

import exceptions.AffidabilitaNonCalcolabileException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.Random;

public class SensoreMeteo extends SensoreAmbientale {
    private int numeroLettureValide;

    public SensoreMeteo(String codiceSensore, String ubicazione, LocalDate dataUltimaCalibrazione, String stato, int numeroLettureValide) {
        super(codiceSensore, ubicazione, dataUltimaCalibrazione, stato);
        this.numeroLettureValide = numeroLettureValide;
    }

    public int getNumeroLettureValide() {
        return numeroLettureValide;
    }

    public void setNumeroLettureValide(int numeroLettureValide) {
        this.numeroLettureValide = numeroLettureValide;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SensoreMeteo that)) return false;
        if (!super.equals(o)) return false;
        return numeroLettureValide == that.numeroLettureValide;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroLettureValide);
    }

    @Override
    public String toString() {
        return "SensoreMeteo{" +
                "numeroLettureValide=" + numeroLettureValide +
                "} " + super.toString();
    }

    @Override
    public double calcolaAffidabilita() throws AffidabilitaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Guasto")) {
            throw new AffidabilitaNonCalcolabileException("Impossibile calcolare l'affidabilità di un Sensore Guasto");
        }
        return (double) this.getNumeroLettureValide() / (ChronoUnit.DAYS.between(this.getDataUltimaCalibrazione(), LocalDate.now()));
    }

    public void riduciNumeroLetture(int numeroLetture) {
        if(numeroLetture > this.getNumeroLettureValide()) {
            throw new RuntimeException("Impossibile sottrarre un numero maggiore delle letture consentite");
        }
        this.setNumeroLettureValide(this.getNumeroLettureValide() - numeroLettureValide);
    }

    @Override
    public void eseguiCiclo() {
        Random rand = new Random();
        System.out.println("Sensore meteo ha eseguito il ciclo");
        this.riduciNumeroLetture(rand.nextInt(5) + 1);
    }
}
