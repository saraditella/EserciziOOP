package controller;

import exceptions.LimitePuntiFedeltaException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PasseggeroBusiness extends Passeggero {
    public PasseggeroBusiness(String cognome, String nome, int puntiFedelta, int annoIscrizionePianoFedelta) {
        super(cognome, nome, puntiFedelta, annoIscrizionePianoFedelta);
    }

    @Override
    public void guadagnaPunti(int miglia) throws LimitePuntiFedeltaException {
        int puntiBase = (miglia/100)*5;
        if(miglia < 5000) {
            this.setPuntiFedelta(this.getPuntiFedelta() + puntiBase);
        } else {
            this.setPuntiFedelta( (int) (this.getPuntiFedelta() + (puntiBase * 1.25)));
        }

        if(this.getPuntiFedelta() > 10000) {
            throw new LimitePuntiFedeltaException("Raggiunto il numero massimo di punti ottenibili");
        }

    }
}
