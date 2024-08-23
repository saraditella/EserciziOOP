package controller;

import exceptions.ProduttivitaNonCalcolabileException;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;

public abstract class Coltivazione implements Comparable<Coltivazione>, Gestibile, Serializable {
    private String id;
    private String nomePianta;
    private LocalDate dataImpianto;
    private double altezzaCm;
    private String stato; //"Attiva", "In manutenzione", "Raccolta", "Estinta"
    private static final long serialVersionUID = 1L;

    public Coltivazione(String id, String nomePianta, LocalDate dataImpianto, double altezzaCm, String stato) {
        this.id = id;
        this.nomePianta = nomePianta;
        this.dataImpianto = dataImpianto;
        this.altezzaCm = altezzaCm;
        this.stato = stato;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNomePianta() {
        return nomePianta;
    }

    public void setNomePianta(String nomePianta) {
        this.nomePianta = nomePianta;
    }

    public LocalDate getDataImpianto() {
        return dataImpianto;
    }

    public void setDataImpianto(LocalDate dataImpianto) {
        this.dataImpianto = dataImpianto;
    }

    public double getAltezzaCm() {
        return altezzaCm;
    }

    public void setAltezzaCm(double altezzaCm) {
        this.altezzaCm = altezzaCm;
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
        if (o == null || getClass() != o.getClass()) return false;
        Coltivazione that = (Coltivazione) o;
        return Double.compare(altezzaCm, that.altezzaCm) == 0 && Objects.equals(id, that.id) && Objects.equals(nomePianta, that.nomePianta) && Objects.equals(dataImpianto, that.dataImpianto) && Objects.equals(stato, that.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nomePianta, dataImpianto, altezzaCm, stato);
    }

    @Override
    public String toString() {
        return "Coltivazione{" +
                "id='" + id + '\'' +
                ", nomePianta='" + nomePianta + '\'' +
                ", dataImpianto=" + dataImpianto +
                ", altezzaCm=" + altezzaCm +
                ", stato='" + stato + '\'' +
                '}';
    }

    public abstract double calcolaProduttivita() throws ProduttivitaNonCalcolabileException;

    public int compareTo(Coltivazione altra) {
        return this.getDataImpianto().compareTo(altra.getDataImpianto());
    }

    @Override
    public abstract void gestisci();
}
