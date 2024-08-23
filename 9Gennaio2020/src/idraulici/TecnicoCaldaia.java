package idraulici;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TecnicoCaldaia extends Idraulico {
    private List<String> caseCostruttrici;
    private int numeroRiparazioni;
    private int giudizioClienti;

    public TecnicoCaldaia(int matricola, String cognome, String nome) {
        super(matricola, cognome, nome);
        this.caseCostruttrici = new ArrayList<>();
        this.numeroRiparazioni = 0;
        this.giudizioClienti = 0;
    }

    public List<String> getCaseCostruttrici() {
        return caseCostruttrici;
    }

    public void setCaseCostruttrici(List<String> caseCostruttrici) {
        this.caseCostruttrici = caseCostruttrici;
    }

    public int getNumeroRiparazioni() {
        return numeroRiparazioni;
    }

    public void setNumeroRiparazioni(int numeroRiparazioni) {
        this.numeroRiparazioni = numeroRiparazioni;
    }

    public int getGiudizioClienti() {
        return giudizioClienti;
    }

    public void setGiudizioClienti(int giudizioClienti) {
        this.giudizioClienti = (this.giudizioClienti * this.getNumeroRiparazioni() + giudizioClienti )/this.numeroRiparazioni + 1;
        this.numeroRiparazioni++;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        TecnicoCaldaia that = (TecnicoCaldaia) o;
        return numeroRiparazioni == that.numeroRiparazioni && giudizioClienti == that.giudizioClienti && Objects.equals(caseCostruttrici, that.caseCostruttrici);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), caseCostruttrici, numeroRiparazioni, giudizioClienti);
    }

    @Override
    public String toString() {
        return "TecnicoCaldaia{" +
                "caseCostruttrici=" + caseCostruttrici +
                ", numeroRiparazioni=" + numeroRiparazioni +
                ", giudizioClienti=" + giudizioClienti +
                "} " + super.toString();
    }

    public void effettuaIntervento(String marcaCaldaia, int giudizioClienti) {
       if (this.caseCostruttrici.contains(marcaCaldaia)) {
               this.setGiudizioClienti(giudizioClienti);
       } else {
               throw new RuntimeException("L'idraulico non ha la certificazione per la marca specificata");
       }
    }
}
