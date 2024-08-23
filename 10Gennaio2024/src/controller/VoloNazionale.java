package controller;

import exceptions.ClasseIndisponibileException;

import java.time.LocalDate;

public class VoloNazionale extends Volo{
    public VoloNazionale(String codiceVolo, int durataVolo, LocalDate data, int postiDisponibiliEconomy, int postiDisponibiliBusiness, int miglia) {
        super(codiceVolo, durataVolo, data, postiDisponibiliEconomy, postiDisponibiliBusiness, miglia);
    }

    @Override
    public int calcolaPrezzoBiglietto(String classe) throws ClasseIndisponibileException {
        if(classe.equalsIgnoreCase("Economy") && getPostiDisponibiliEconomy() <= 0) {
            throw new ClasseIndisponibileException("Nessun posto in Economy disponibile");
        } else if(classe.equalsIgnoreCase("Business") && getPostiDisponibiliBusiness() <= 0) {
            throw new ClasseIndisponibileException("Nessun posto in Business disponibile");
        }
        int costo = 0;
        if(classe.equalsIgnoreCase("Economy")) {
            if(this.getPostiDisponibiliEconomy() <= 30) {
                costo = 40;
            } else {
                costo = 60;
            }
        } else if(classe.equalsIgnoreCase("Business")) {
            costo = 100;
        }
        riduciPostiDisponibili(classe);
        return costo;
    }
}
