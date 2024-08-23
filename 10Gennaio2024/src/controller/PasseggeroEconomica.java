package controller;

import exceptions.LimitePuntiFedeltaException;

import java.time.LocalDate;

public class PasseggeroEconomica extends Passeggero {

    public PasseggeroEconomica(String cognome, String nome, int puntiFedelta, int annoIscrizionePianoFedelta) {
        super(cognome, nome, puntiFedelta, annoIscrizionePianoFedelta);
    }

    @Override
    public void guadagnaPunti(int miglia) throws LimitePuntiFedeltaException {
        int annoCorrente = LocalDate.now().getYear();
        int puntiBase = miglia/100;
        if((annoCorrente - getAnnoIscrizionePianoFedelta()) < 10) {
            this.setPuntiFedelta(getPuntiFedelta() + puntiBase);
        } else {
            this.setPuntiFedelta(getPuntiFedelta() + (puntiBase * 2));
        }
        if(this.getPuntiFedelta() > 10000) {
            throw new LimitePuntiFedeltaException("Raggiunto il limite massimo di punti ottenibili");
        }
    }
}
