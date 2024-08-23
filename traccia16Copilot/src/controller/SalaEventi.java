package controller;

import exceptions.EfficienzaNonCalcolabileException;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Objects;
import java.util.Random;

public class SalaEventi extends SalaConferenze {
    private int capienzaMassima;

    public SalaEventi(String codiceSala, String edificio, LocalDate dataUltimoUtilizzo, String stato, int capienzaMassima) {
        super(codiceSala, edificio, dataUltimoUtilizzo, stato);
        this.capienzaMassima = capienzaMassima;
    }

    public int getCapienzaMassima() {
        return capienzaMassima;
    }

    public void setCapienzaMassima(int capienzaMassima) {
        this.capienzaMassima = capienzaMassima;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SalaEventi that)) return false;
        if (!super.equals(o)) return false;
        return capienzaMassima == that.capienzaMassima;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), capienzaMassima);
    }

    @Override
    public String toString() {
        return "SalaEventi{" +
                "capienzaMassima=" + capienzaMassima +
                "} " + super.toString();
    }

    @Override
    public double calcolaEfficienza() throws EfficienzaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Non utilizzabile")) {
            throw new EfficienzaNonCalcolabileException("Impossibile calcolare l'efficienza di una sala non utilizzabile");
        }
        return this.getCapienzaMassima() * 0.75 / ChronoUnit.DAYS.between(this.getDataUltimoUtilizzo(), LocalDate.now());
    }

    @Override
    public void eseguiTurno() {
        System.out.println("Sala riunione usata per una seduta");
        DayOfWeek oggi = LocalDate.now().getDayOfWeek();
        if (oggi == DayOfWeek.FRIDAY || oggi == DayOfWeek.SATURDAY) {
            this.setCapienzaMassima(Math.max(0, this.getCapienzaMassima() - 10));
        }
    }
}
