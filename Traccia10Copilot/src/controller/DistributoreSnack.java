package controller;

import exceptions.EfficienzaNonCalcolabileException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class DistributoreSnack extends DistributoreAutomatico {
    private int numeroSnack;
    private String tipoSnack;

    public DistributoreSnack(String id, String localizzazione, LocalDate dataInstallazione, String stato, int numeroSnack, String tipoSnack) {
        super(id, localizzazione, dataInstallazione, stato);
        this.numeroSnack = numeroSnack;
        this.tipoSnack = tipoSnack;
    }

    public int getNumeroSnack() {
        return numeroSnack;
    }

    public void setNumeroSnack(int numeroSnack) {
        this.numeroSnack = numeroSnack;
    }

    public String getTipoSnack() {
        return tipoSnack;
    }

    public void setTipoSnack(String tipoSnack) {
        this.tipoSnack = tipoSnack;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DistributoreSnack that)) return false;
        if (!super.equals(o)) return false;
        return numeroSnack == that.numeroSnack && Objects.equals(tipoSnack, that.tipoSnack);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroSnack, tipoSnack);
    }

    @Override
    public String toString() {
        return "DistributoreSnack{" +
                "numeroSnack=" + numeroSnack +
                ", tipoSnack='" + tipoSnack + '\'' +
                "} " + super.toString();
    }

    @Override
    public double calcolaEfficienza() throws EfficienzaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Disattivato")) {
            throw new EfficienzaNonCalcolabileException("Impossibile calcolare l'efficienza di un distributore non attivo");
        }
        return (this.getNumeroSnack() * 0.8) + this.getTipoSnack().length();
    }

    @Override
    public void ricarica() {
        Random random = new Random();
        this.setNumeroSnack(this.getNumeroSnack() + (random.nextInt(20 - 5 + 1) + 5));
        System.out.println("Distributore di bevande ricaricato");
    }
}
