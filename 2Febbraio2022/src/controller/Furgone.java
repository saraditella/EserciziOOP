package controller;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Furgone extends Automezzo {
    public Furgone(String marca, String modello, int numeroCavalli, String targa) {
        super(marca, modello, numeroCavalli, targa);
    }

    @Override
    public double reso(LocalDate data) {
        long giorniTrascorsi = ChronoUnit.DAYS.between(this.getDataPrestito(), data);
        this.setDisponibile(true);
        this.setDataPrestito(null);
        double costo = 0.0;
        if(this.getMarca().equals("Fiat")) {
            costo = 30;
        } else if(this.getMarca().equals("Citroen")) {
            costo = 35;
        } else if(this.getMarca().equals("Ford")) {
            costo = 40;
        }
        return costo * giorniTrascorsi;
    }

    @Override
    public String toString() {
        return "Furgone{} " + super.toString();
    }
}
