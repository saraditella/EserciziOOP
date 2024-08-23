package controller;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Moto extends Automezzo {
    public Moto(String marca, String modello, int numeroCavalli, String targa) {
        super(marca, modello, numeroCavalli, targa);
    }

    @Override
    public double reso(LocalDate data) {
        long giorniTrascorsi = ChronoUnit.DAYS.between(this.getDataPrestito(), data);
        this.setDisponibile(true);

        double costo = 0.0;
        for(int i = 0; i <  giorniTrascorsi; i++) {
            DayOfWeek giorno = this.getDataPrestito().plusDays(i).getDayOfWeek();
            if (giorno == DayOfWeek.SATURDAY || giorno == DayOfWeek.SUNDAY) {
                costo += 30;
            } else {
                costo += 20;
            }
        }
        this.setDataPrestito(null);
        return costo;
    }

    @Override
    public String toString() {
        return "Moto{} " + super.toString();
    }
}
