package controller;

import generic.Selettore;

public class NomeCompresoSelettore implements Selettore<ContoBancario> {
    private String inizio;
    private String fine;

    public NomeCompresoSelettore(String inizio, String fine) {
        this.inizio = inizio;
        this.fine = fine;
    }

    @Override
    public boolean seleziona(ContoBancario conto) {
        String nome = String.valueOf(conto.getIntestatario());
        return nome.compareToIgnoreCase(inizio) >= 0 && nome.compareToIgnoreCase(fine) <= 0;
    }
}
