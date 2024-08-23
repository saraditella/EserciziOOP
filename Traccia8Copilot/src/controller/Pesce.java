package controller;

import exceptions.AttrattivitaNonCalcolabileException;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class Pesce extends CreaturaAcquatica {
    private String tipoAcqua;
    private double velocitaNuoto;

    public Pesce(String id, String specie, LocalDate dataArrivo, double pesoKg, String stato, String tipoAcqua, double velocitaNuoto) {
        super(id, specie, dataArrivo, pesoKg, stato);
        this.tipoAcqua = tipoAcqua;
        this.velocitaNuoto = velocitaNuoto;
    }

    public String getTipoAcqua() {
        return tipoAcqua;
    }

    public void setTipoAcqua(String tipoAcqua) {
        this.tipoAcqua = tipoAcqua;
    }

    public double getVelocitaNuoto() {
        return velocitaNuoto;
    }

    public void setVelocitaNuoto(double velocitaNuoto) {
        this.velocitaNuoto = velocitaNuoto;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Pesce pesce = (Pesce) o;
        return Double.compare(velocitaNuoto, pesce.velocitaNuoto) == 0 && Objects.equals(tipoAcqua, pesce.tipoAcqua);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), tipoAcqua, velocitaNuoto);
    }

    @Override
    public String toString() {
        return "Pesce{" +
                "tipoAcqua='" + tipoAcqua + '\'' +
                ", velocitaNuoto=" + velocitaNuoto +
                "} " + super.toString();
    }

    @Override
    public double calcolaAttrattivita() throws AttrattivitaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Deceduta")) {
            throw new AttrattivitaNonCalcolabileException("Impossibile calcolare l'attrattività di una creatura morta");
        }
        return this.getVelocitaNuoto() * 2 + (this.getTipoAcqua().equalsIgnoreCase("Salata")? 5 : 3);
    }

    @Override
    public void gestisci() {
        Random rand = new Random();
        this.setVelocitaNuoto(this.getVelocitaNuoto() + (rand.nextDouble() * (2.0 - 0.5)));
        System.out.println("Pesce gestito");
    }
}
