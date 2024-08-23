package controller;

import exceptions.EfficienzaNonCalcolabileException;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public abstract class SalaConferenze implements Serializable, Comparable<SalaConferenze>, Operabile {
    private String codiceSala;
    private String edificio;
    private LocalDate dataUltimoUtilizzo;
    private String stato; //"Disponibile", "Prenotata", "Non utilizzabile"
    private static final long serialVersionUID = 1L;

    public SalaConferenze(String codiceSala, String edificio, LocalDate dataUltimoUtilizzo, String stato) {
        this.codiceSala = codiceSala;
        this.edificio = edificio;
        this.dataUltimoUtilizzo = dataUltimoUtilizzo;
        this.stato = stato;
    }

    public String getCodiceSala() {
        return codiceSala;
    }

    public void setCodiceSala(String codiceSala) {
        this.codiceSala = codiceSala;
    }

    public String getEdificio() {
        return edificio;
    }

    public void setEdificio(String edificio) {
        this.edificio = edificio;
    }

    public LocalDate getDataUltimoUtilizzo() {
        return dataUltimoUtilizzo;
    }

    public void setDataUltimoUtilizzo(LocalDate dataUltimoUtilizzo) {
        this.dataUltimoUtilizzo = dataUltimoUtilizzo;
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
        if (!(o instanceof SalaConferenze that)) return false;
        return Objects.equals(codiceSala, that.codiceSala) && Objects.equals(edificio, that.edificio) && Objects.equals(dataUltimoUtilizzo, that.dataUltimoUtilizzo) && Objects.equals(stato, that.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceSala, edificio, dataUltimoUtilizzo, stato);
    }

    @Override
    public String toString() {
        return "SalaConferenze{" +
                "codiceSala='" + codiceSala + '\'' +
                ", edificio='" + edificio + '\'' +
                ", dataUltimoUtilizzo=" + dataUltimoUtilizzo +
                ", stato='" + stato + '\'' +
                '}';
    }

    @Override
    public int compareTo(SalaConferenze altra) {
        return this.getDataUltimoUtilizzo().compareTo(altra.getDataUltimoUtilizzo());
    }

    public abstract double calcolaEfficienza() throws EfficienzaNonCalcolabileException;

    @Override
    public abstract void eseguiTurno();
}
