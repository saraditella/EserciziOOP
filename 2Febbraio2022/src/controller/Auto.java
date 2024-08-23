package controller;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Auto extends Automezzo {
    public Auto(String marca, String modello, int numeroCavalli, String targa) {
        super(marca, modello, numeroCavalli, targa);
    }


    @Override
    public double reso(LocalDate data) {
        long giorniTrascorsi = ChronoUnit.DAYS.between(this.getDataPrestito(), data);
        this.setDisponibile(true);
        this.setDataPrestito(null);
        return (double) 3 * giorniTrascorsi * this.getNumeroCavalli();
    }

    @Override
    public String toString() {
        return "Auto{} " + super.toString();
    }
}
