package controller;

import exceptions.EfficienzaNonCalcolabileException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class DistributoreBevande extends DistributoreAutomatico {
    private int numeroLattine;
    private double temperaturaInterna;

    public DistributoreBevande(String id, String localizzazione, LocalDate dataInstallazione, String stato, int numeroLattine, double temperaturaInterna) {
        super(id, localizzazione, dataInstallazione, stato);
        this.numeroLattine = numeroLattine;
        this.temperaturaInterna = temperaturaInterna;
    }

    public int getNumeroLattine() {
        return numeroLattine;
    }

    public void setNumeroLattine(int numeroLattine) {
        this.numeroLattine = numeroLattine;
    }

    public double getTemperaturaInterna() {
        return temperaturaInterna;
    }

    public void setTemperaturaInterna(double temperaturaInterna) {
        this.temperaturaInterna = temperaturaInterna;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DistributoreBevande that)) return false;
        if (!super.equals(o)) return false;
        return numeroLattine == that.numeroLattine && Double.compare(temperaturaInterna, that.temperaturaInterna) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroLattine, temperaturaInterna);
    }

    @Override
    public String toString() {
        return "DistributoreBevande{" +
                "numeroLattine=" + numeroLattine +
                ", temperaturaInterna=" + temperaturaInterna +
                "} " + super.toString();
    }

    @Override
    public double calcolaEfficienza() throws EfficienzaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Disattivato")) {
            throw new EfficienzaNonCalcolabileException("Impossibile calcolare l'efficienza di un distributore non attivo");
        }
        return ((double) this.getNumeroLattine() / 10) + (this.getTemperaturaInterna() < 6 ? 5 : 2);
    }

    @Override
    public void ricarica() {
        Random random = new Random();
        this.setNumeroLattine(this.getNumeroLattine() + (random.nextInt(30 - 10 + 1) + 10));
        System.out.println("Distributore di bevande ricaricato");
    }
}
