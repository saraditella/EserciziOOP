package controller;

import exceptions.EfficienzaNonCalcolabileException;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public abstract class DistributoreAutomatico implements Serializable, Comparable<DistributoreAutomatico>, Ricaricabile {
    private String id;
    private String localizzazione;
    private LocalDate dataInstallazione;
    private String stato; //"Attivo", "In manutenzione", "Disattivato"
    private static final long serialVersionUID = 1L;

    public DistributoreAutomatico(String id, String localizzazione, LocalDate dataInstallazione, String stato) {
        this.id = id;
        this.localizzazione = localizzazione;
        this.dataInstallazione = dataInstallazione;
        this.stato = stato;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLocalizzazione() {
        return localizzazione;
    }

    public void setLocalizzazione(String localizzazione) {
        this.localizzazione = localizzazione;
    }

    public LocalDate getDataInstallazione() {
        return dataInstallazione;
    }

    public void setDataInstallazione(LocalDate dataInstallazione) {
        this.dataInstallazione = dataInstallazione;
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
        if (!(o instanceof DistributoreAutomatico that)) return false;
        return Objects.equals(id, that.id) && Objects.equals(localizzazione, that.localizzazione) && Objects.equals(dataInstallazione, that.dataInstallazione) && Objects.equals(stato, that.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, localizzazione, dataInstallazione, stato);
    }

    @Override
    public String toString() {
        return "DistributoreAutomatico{" +
                "id='" + id + '\'' +
                ", localizzazione='" + localizzazione + '\'' +
                ", dataInstallazione=" + dataInstallazione +
                ", stato='" + stato + '\'' +
                '}';
    }

    public abstract double calcolaEfficienza() throws EfficienzaNonCalcolabileException;

    @Override
    public int compareTo(DistributoreAutomatico altro) {
        return this.getDataInstallazione().compareTo(altro.getDataInstallazione());
    }

    @Override
    public abstract void ricarica();
}
