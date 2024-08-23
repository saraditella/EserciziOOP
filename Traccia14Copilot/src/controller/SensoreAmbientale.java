package controller;

import exceptions.AffidabilitaNonCalcolabileException;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public abstract class SensoreAmbientale implements Comparable<SensoreAmbientale>, Operabile, Serializable {
    private String codiceSensore;
    private String ubicazione;
    private LocalDate dataUltimaCalibrazione;
    private String stato;
    private static final long serialVersionUID = 1L;

    public SensoreAmbientale(String codiceSensore, String ubicazione, LocalDate dataUltimaCalibrazione, String stato) {
        this.codiceSensore = codiceSensore;
        this.ubicazione = ubicazione;
        this.dataUltimaCalibrazione = dataUltimaCalibrazione;
        this.stato = stato;
    }

    public String getCodiceSensore() {
        return codiceSensore;
    }

    public void setCodiceSensore(String codiceSensore) {
        this.codiceSensore = codiceSensore;
    }

    public String getUbicazione() {
        return ubicazione;
    }

    public void setUbicazione(String ubicazione) {
        this.ubicazione = ubicazione;
    }

    public LocalDate getDataUltimaCalibrazione() {
        return dataUltimaCalibrazione;
    }

    public void setDataUltimaCalibrazione(LocalDate dataUltimaCalibrazione) {
        this.dataUltimaCalibrazione = dataUltimaCalibrazione;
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
        if (!(o instanceof SensoreAmbientale that)) return false;
        return Objects.equals(codiceSensore, that.codiceSensore) && Objects.equals(ubicazione, that.ubicazione) && Objects.equals(dataUltimaCalibrazione, that.dataUltimaCalibrazione) && Objects.equals(stato, that.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceSensore, ubicazione, dataUltimaCalibrazione, stato);
    }

    @Override
    public String toString() {
        return "SensoreAmbientale{" +
                "codiceSensore='" + codiceSensore + '\'' +
                ", ubicazione='" + ubicazione + '\'' +
                ", dataUltimaCalibrazione=" + dataUltimaCalibrazione +
                ", stato='" + stato + '\'' +
                '}';
    }

    public int compareTo(SensoreAmbientale s) {
        return this.getDataUltimaCalibrazione().compareTo(s.getDataUltimaCalibrazione());
    }

    public abstract double calcolaAffidabilita() throws AffidabilitaNonCalcolabileException;

    @Override
    public abstract void eseguiCiclo();
}
