package logic;

import controller.Autovettura;
import exceptions.AutoSpentaException;
import exceptions.InsertionException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class GranPrix {
    private List<Autovettura> autovetture;
    private int numeroGiri;
    private int kmGiro;
    private int numeroCurve;
    private int numeroRettilinei;

    public GranPrix(int numeroGiri, int kmGiro, int numeroCurve, int numeroRettilinei) {
        this.autovetture = new ArrayList<Autovettura>();
        this.numeroGiri = numeroGiri;
        this.kmGiro = kmGiro;
        this.numeroCurve = numeroCurve;
        this.numeroRettilinei = numeroRettilinei;
    }

    public List<Autovettura> getAutovetture() {
        return autovetture;
    }

    public void setAutovetture(List<Autovettura> autovetture) {
        this.autovetture = autovetture;
    }

    public int getNumeroGiri() {
        return numeroGiri;
    }

    public void setNumeroGiri(int numeroGiri) {
        this.numeroGiri = numeroGiri;
    }

    public int getKmGiro() {
        return kmGiro;
    }

    public void setKmGiro(int kmGiro) {
        this.kmGiro = kmGiro;
    }

    public int getNumeroCurve() {
        return numeroCurve;
    }

    public void setNumeroCurve(int numeroCurve) {
        this.numeroCurve = numeroCurve;
    }

    public int getNumeroRettilinei() {
        return numeroRettilinei;
    }

    public void setNumeroRettilinei(int numeroRettilinei) {
        this.numeroRettilinei = numeroRettilinei;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GranPrix granPrix = (GranPrix) o;
        return numeroGiri == granPrix.numeroGiri && kmGiro == granPrix.kmGiro && numeroCurve == granPrix.numeroCurve && numeroRettilinei == granPrix.numeroRettilinei && Objects.equals(autovetture, granPrix.autovetture);
    }

    @Override
    public int hashCode() {
        return Objects.hash(autovetture, numeroGiri, kmGiro, numeroCurve, numeroRettilinei);
    }

    public void aggiungiVettura(Autovettura a) {
        for(Autovettura autovettura : this.autovetture) {
            if(autovettura.getNome().equalsIgnoreCase(a.getNome())) {
                throw new InsertionException("L'autovettura con questo nome è già presente");
            }
        }
        autovetture.add(a);
        Comparator<Autovettura> comparator = Comparator.comparingInt(Autovettura::getNumCavalli);
        autovetture.sort(comparator);
    }

    public void avviaMotori() {
        autovetture.forEach(Autovettura::start);
    }

    public void pitStop(int i) {
        if(i < 0 || i >= autovetture.size()) {
            throw new IllegalArgumentException("L'indice passato come parametro non è valido");
        }
        autovetture.get(i).setTempoImpiegato(autovetture.get(i).getTempoImpiegato() + 2);
    }

    public void effettuaGiro() throws AutoSpentaException {
        for(Autovettura a : this.autovetture) {
            double tempoGiro = a.getTempoGiro(this.getKmGiro(), this.getNumeroCurve(), this.getNumeroRettilinei());
            a.setTempoImpiegato(a.getTempoImpiegato() + tempoGiro);
        }
    }
}
