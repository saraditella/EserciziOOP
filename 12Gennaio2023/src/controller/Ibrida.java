package controller;

import exceptions.AutoSpentaException;

public class Ibrida extends Autovettura {
    public Ibrida(String nome, int numavalli) {
        super(nome, numavalli);
    }

    @Override
    public double getTempoGiro(int km, int numeroCurve, int numeroRettilinei) throws AutoSpentaException {
        if(!isAccesa()) {
            throw new AutoSpentaException("L'auto è spenta.");
        } else {
            double tempoGiro = km*( (double) (numeroCurve * 20 + numeroRettilinei * 40)/ this.getNumCavalli() );
            this.setTempoImpiegato(this.getTempoImpiegato() + tempoGiro);
            return tempoGiro;
        }
    }
}
