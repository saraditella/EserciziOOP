package controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class ScommessaTris extends Scommessa {
    private String tipologiaGara;
    private String tipoScommessa;
    private List<String> cavalli;

    public ScommessaTris(String codiceEvento, double sommaPuntata, double quotazioneScommessa, LocalDate data, String tipologiaGara, String tipoScommessa, List<String> cavalli) {
        super(codiceEvento, sommaPuntata, quotazioneScommessa, data);
        this.tipologiaGara = tipologiaGara;
        this.tipoScommessa = tipoScommessa;
        this.cavalli = cavalli;
    }

    public String getTipologiaGara() {
        return tipologiaGara;
    }

    public void setTipologiaGara(String tipologiaGara) {
        this.tipologiaGara = tipologiaGara;
    }

    public String getTipoScommessa() {
        return tipoScommessa;
    }

    public void setTipoScommessa(String tipoScommessa) {
        this.tipoScommessa = tipoScommessa;
    }

    public List<String> getCavalli() {
        return cavalli;
    }

    public void setCavalli(List<String> cavalli) {
        this.cavalli = cavalli;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ScommessaTris that = (ScommessaTris) o;
        return Objects.equals(tipologiaGara, that.tipologiaGara) && Objects.equals(tipoScommessa, that.tipoScommessa) && Objects.equals(cavalli, that.cavalli);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), tipologiaGara, tipoScommessa, cavalli);
    }

    @Override
    public String toString() {
        return "ScommessaTris{" +
                "tipologiaGara='" + tipologiaGara + '\'' +
                ", TipoScommessa='" + tipoScommessa + '\'' +
                ", cavalli=" + cavalli +
                "} " + super.toString();
    }

    public double calcolaVincita() {
        if(this.getTipoScommessa().equalsIgnoreCase("vincente")) {
            return (this.getSommaPuntata() * this.getQuotazioneScommessa()) / this.getCavalli().size();
        } else if(this.getTipoScommessa().equalsIgnoreCase("piazzato")) {
            return (this.getSommaPuntata() * this.getQuotazioneScommessa()/ (this.getCavalli().size()) * 3);
        }
        return 0.0;
    }
}
