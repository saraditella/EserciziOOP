package controller;

import exceptions.ImpattoNonCalcolabileException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class ColoniaAmbientale extends ColoniaBio {
    private int capacitaDepurativa;
    private String tipoAmbiente;

    public ColoniaAmbientale(String codiceColonia, String nome, LocalDate dataInoculo, int durataCrescitaOre, String stato, int capacitaDepurativa, String tipoAmbiente) {
        super(codiceColonia, nome, dataInoculo, durataCrescitaOre, stato);
        this.capacitaDepurativa = capacitaDepurativa;
        this.tipoAmbiente = tipoAmbiente;
    }

    public int getCapacitaDepurativa() {
        return capacitaDepurativa;
    }

    public void setCapacitaDepurativa(int capacitaDepurativa) {
        this.capacitaDepurativa = capacitaDepurativa;
    }

    public String getTipoAmbiente() {
        return tipoAmbiente;
    }

    public void setTipoAmbiente(String tipoAmbiente) {
        this.tipoAmbiente = tipoAmbiente;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ColoniaAmbientale that)) return false;
        if (!super.equals(o)) return false;
        return capacitaDepurativa == that.capacitaDepurativa && Objects.equals(tipoAmbiente, that.tipoAmbiente);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), capacitaDepurativa, tipoAmbiente);
    }

    @Override
    public String toString() {
        return "ColoniaAmbientale{" +
                "capacitaDepurativa=" + capacitaDepurativa +
                ", tipoAmbiente='" + tipoAmbiente + '\'' +
                "} " + super.toString();
    }

    @Override
    public double calcolaImpatto() throws ImpattoNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Sospesa")) {
            throw new ImpattoNonCalcolabileException("Impossibile calcolare l'impatto di una colonia sospesa");
        }
        return this.getCapacitaDepurativa() * 4 + this.getTipoAmbiente().length();
    }

    @Override
    public void test() {
        Random rand = new Random();
        this.setCapacitaDepurativa(this.getCapacitaDepurativa() + (rand.nextInt(3) + 1));
        System.out.println("Colonia ambientale testata");
    }
}
