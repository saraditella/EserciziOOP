package controller;

import exceptions.AffidabilitaNonCalcolabileException;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.Random;

public class SensoreQualitaAria extends SensoreAmbientale {
    private int numeroParametriMonitorati;

    public SensoreQualitaAria(String codiceSensore, String ubicazione, LocalDate dataUltimaCalibrazione, String stato, int numeroParametriMonitorati) {
        super(codiceSensore, ubicazione, dataUltimaCalibrazione, stato);
        this.numeroParametriMonitorati = numeroParametriMonitorati;
    }

    public int getNumeroParametriMonitorati() {
        return numeroParametriMonitorati;
    }

    public void setNumeroParametriMonitorati(int numeroParametriMonitorati) {
        this.numeroParametriMonitorati = numeroParametriMonitorati;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SensoreQualitaAria that)) return false;
        if (!super.equals(o)) return false;
        return numeroParametriMonitorati == that.numeroParametriMonitorati;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroParametriMonitorati);
    }

    @Override
    public String toString() {
        return "SensoreQualitaAria{" +
                "numeroParametriMonitorati=" + numeroParametriMonitorati +
                "} " + super.toString();
    }

    @Override
    public double calcolaAffidabilita() throws AffidabilitaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Guasto")) {
            throw new AffidabilitaNonCalcolabileException("Impossibile calcolare l'affidabilità di un Sensore Guasto");
        }
        return (double) this.getNumeroParametriMonitorati() * 12 / (ChronoUnit.DAYS.between(this.getDataUltimaCalibrazione(), LocalDate.now()));
    }

    public void riduciNumeroParametri(int numeroParametri) {
        if(numeroParametri > this.getNumeroParametriMonitorati()) {
            throw new RuntimeException("Numero dei parametri da ridurre è maggiore dei parametri monitorati");
        }
        this.setNumeroParametriMonitorati(this.getNumeroParametriMonitorati() - numeroParametri);
    }

    @Override
    public void eseguiCiclo() {
        Random rand = new Random();
        System.out.println("Sensore per la qualità dell'aria ha eseguito il ciclo");
        DayOfWeek oggi = LocalDate.now().getDayOfWeek();
        if(oggi == DayOfWeek.SATURDAY || oggi == DayOfWeek.SUNDAY) {
            this.riduciNumeroParametri(1);
        }
    }
}
