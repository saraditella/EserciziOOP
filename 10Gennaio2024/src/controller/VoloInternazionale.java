package controller;

import exceptions.ClasseIndisponibileException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class VoloInternazionale extends Volo {
    public VoloInternazionale(String codiceVolo, int durataVolo, LocalDate data, int postiDisponibiliEconomy, int postiDisponibiliBusiness, int miglia) {
        super(codiceVolo, durataVolo, data, postiDisponibiliEconomy, postiDisponibiliBusiness, miglia);
    }

    @Override
    public int calcolaPrezzoBiglietto(String classe) throws ClasseIndisponibileException {
        if(classe.equalsIgnoreCase("Economy") && this.getPostiDisponibiliBusiness() <= 0) {
            throw new ClasseIndisponibileException("Posti insufficienti nella classe Economy");
        } else if(classe.equalsIgnoreCase("Business") && this.getPostiDisponibiliBusiness() > 0) {
            throw new ClasseIndisponibileException("Posti insufficienti nella classe Business");
        }
        int costo = 0;
        if(classe.equalsIgnoreCase("Economy")) {
            costo = 100 * getDurataVolo();
        } else if (classe.equalsIgnoreCase("Business")) {
            costo = 150 * getDurataVolo();
        }

        LocalDate oggi = LocalDate.now();
        long giorniDifferenza = ChronoUnit.DAYS.between(oggi, this.getData());

        if(giorniDifferenza >= 90) {
            costo -= (int) (costo * 0.2);
        }
        this.riduciPostiDisponibili(classe);
        return costo;
    }
}
