package controller;

import exceptions.AffidabilitaNonCalcolabileException;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public abstract class DispositivoSmart implements Serializable, Comparable<DispositivoSmart>, Operabile {
    private String idDispositivo;
    private String ambiente;
    private LocalDate dataUltimaManutenzione;
    private String stato; //"Attivo", "In manutenzione", "Disattivato"
    private static final long serialVersioneUID = 1L;
    public DispositivoSmart(String idDispositivo, String ambiente, LocalDate dataUltimaManutenzione, String stato) {
        this.idDispositivo = idDispositivo;
        this.ambiente = ambiente;
        this.dataUltimaManutenzione = dataUltimaManutenzione;
        this.stato = stato;
    }

    public String getIdDispositivo() {
        return idDispositivo;
    }

    public void setIdDispositivo(String idDispositivo) {
        this.idDispositivo = idDispositivo;
    }

    public String getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(String ambiente) {
        this.ambiente = ambiente;
    }

    public LocalDate getDataUltimaManutenzione() {
        return dataUltimaManutenzione;
    }

    public void setDataUltimaManutenzione(LocalDate dataUltimaManutenzione) {
        this.dataUltimaManutenzione = dataUltimaManutenzione;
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
        if (!(o instanceof DispositivoSmart that)) return false;
        return Objects.equals(idDispositivo, that.idDispositivo) && Objects.equals(ambiente, that.ambiente) && Objects.equals(dataUltimaManutenzione, that.dataUltimaManutenzione) && Objects.equals(stato, that.stato);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idDispositivo, ambiente, dataUltimaManutenzione, stato);
    }

    @Override
    public String toString() {
        return "DispositivoSmart{" +
                "idDispositivo='" + idDispositivo + '\'' +
                ", ambiente='" + ambiente + '\'' +
                ", dataUltimaManutenzione=" + dataUltimaManutenzione +
                ", stato='" + stato + '\'' +
                '}';
    }

    @Override
    public int compareTo(DispositivoSmart d) {
        return this.getDataUltimaManutenzione().compareTo(d.getDataUltimaManutenzione());
    }

    public abstract double calcolaAffidabilita() throws AffidabilitaNonCalcolabileException;

    @Override
    public abstract void eseguiCicloOperativo();
}
