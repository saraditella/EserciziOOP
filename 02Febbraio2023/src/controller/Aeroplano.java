package controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class Aeroplano extends Aeromobile{
    private String modello;
    private String codiceVolo;
    private List<String> rotta;
    private int durataVolo;

    public Aeroplano(LocalDate dataUltimaRevisione, LocalDate dataProssimoVolo, int numeroPasseggeriPrenotati, String modello, String codiceVolo, List<String> rotta, int durataVolo) {
        super(dataUltimaRevisione, dataProssimoVolo, numeroPasseggeriPrenotati);
        this.modello = modello;
        this.codiceVolo = codiceVolo;
        this.rotta = rotta;
        this.durataVolo = durataVolo;
    }

    public Aeroplano(String modello, String codiceVolo, List<String> rotta, int durataVolo) {
        this.modello = modello;
        this.codiceVolo = codiceVolo;
        this.rotta = rotta;
        this.durataVolo = durataVolo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Aeroplano aeroplano = (Aeroplano) o;
        return durataVolo == aeroplano.durataVolo && Objects.equals(modello, aeroplano.modello) && Objects.equals(codiceVolo, aeroplano.codiceVolo) && Objects.equals(rotta, aeroplano.rotta);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), modello, codiceVolo, rotta, durataVolo);
    }

    public String getModello() {
        return modello;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public String getCodiceVolo() {
        return codiceVolo;
    }

    public void setCodiceVolo(String codiceVolo) {
        this.codiceVolo = codiceVolo;
    }

    public List<String> getRotta() {
        return rotta;
    }

    public void setRotta(List<String> rotta) {
        this.rotta = rotta;
    }

    public int getDurataVolo() {
        return durataVolo;
    }

    public void setDurataVolo(int durataVolo) {
        this.durataVolo = durataVolo;
    }

    @Override
    public String toString() {
        return "Aeroplano{" +
                "modello='" + modello + '\'' +
                ", codiceVolo='" + codiceVolo + '\'' +
                ", rotta=" + rotta +
                ", durataVolo=" + durataVolo +
                "} " + super.toString();
    }
}
