package controller;

import java.util.Objects;

public class TesserinoPersonale extends Tesserino {
    private String facolta;
    private double sommaSpesa;
    private String categoria;

    public TesserinoPersonale(String codice, String nome, String cognome, String facolta, double sommaSpesa, String categoria) {
        super(codice, nome, cognome);
        this.facolta = facolta;
        this.sommaSpesa = sommaSpesa;
        this.categoria = categoria;
    }

    public String getFacolta() {
        return facolta;
    }

    public void setFacolta(String facolta) {
        this.facolta = facolta;
    }

    public double getSommaSpesa() {
        return sommaSpesa;
    }

    public void setSommaSpesa(double sommaSpesa) {
        this.sommaSpesa = sommaSpesa;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        TesserinoPersonale that = (TesserinoPersonale) o;
        return Double.compare(sommaSpesa, that.sommaSpesa) == 0 && Objects.equals(facolta, that.facolta) && Objects.equals(categoria, that.categoria);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), facolta, sommaSpesa, categoria);
    }

    @Override
    public String toString() {
        return "TesserinoPersonale{" +
                "facolta='" + facolta + '\'' +
                ", sommaSpesa=" + sommaSpesa +
                ", categoria='" + categoria + '\'' +
                "} " + super.toString();
    }

    @Override
    public double paga() {
        double sommaSpesa = 0.0;
        if(getCategoria().equalsIgnoreCase("Docente")) {
            sommaSpesa = 1.60;
        } else if(this.getCategoria().equalsIgnoreCase("Amministrativo")) {
            sommaSpesa = 4.0;
        }

        return sommaSpesa;
    }

    public void cambiaCategoria() {
        if(this.getCategoria().equalsIgnoreCase("Docente")) {
            this.setCategoria("Amministrativo");
        } else if(this.getCategoria().equalsIgnoreCase("Amministrativo")) {
            this.setCategoria("Docente");
        }
    }
}
