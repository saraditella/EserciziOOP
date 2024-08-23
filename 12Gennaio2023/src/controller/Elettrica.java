package controller;

import exceptions.AutoSpentaException;

public class Elettrica extends Autovettura {
    public Elettrica(String nome, int numavalli) {
        super(nome, numavalli);
    }

    @Override
    public double getTempoGiro(int km, int numeroCurve, int numeroRettilinei) throws AutoSpentaException {
        if(!isAccesa()) {
            throw new AutoSpentaException("L'auto è spenta");
        } else {
            double tempoGiro = km * ( (double) (numeroCurve * 15 + numeroRettilinei * 45)/this.getNumCavalli());
            this.setTempoImpiegato(this.getTempoImpiegato() + tempoGiro);
            return tempoGiro;
        }
    }
}
