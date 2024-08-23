package controller;

import exceptions.AutoSpentaException;

public class Benzina extends Autovettura{
    public Benzina(String nome, int numCavalli) {
        super(nome, numCavalli);
    }

    @Override
    public double getTempoGiro(int km, int numeroCurve, int numeroRettilinei) throws AutoSpentaException{
       if(!this.isAccesa()) {
           throw new AutoSpentaException("L'auto è spenta");
       } else {
           double tempoGiro = km * ((double) (numeroCurve * 30 + numeroRettilinei * 30) / this.getNumCavalli());
           this.setTempoImpiegato(this.getTempoImpiegato() + tempoGiro);
           return tempoGiro;
       }
    }
}
