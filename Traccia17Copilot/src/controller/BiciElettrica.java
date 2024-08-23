package controller;

import exceptions.AffidabilitaNonCalcolabileException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.Random;

public class BiciElettrica extends BiciclettaCondivisa {
    private int livelloBatteria;

    public BiciElettrica(String codiceBici, String stazioneCorrente, LocalDate dataUltimaManutenzione, String stato, int livelloBatteria) {
        super(codiceBici, stazioneCorrente, dataUltimaManutenzione, stato);
        this.livelloBatteria = livelloBatteria;
    }

    public int getLivelloBatteria() {
        return livelloBatteria;
    }

    public void setLivelloBatteria(int livelloBatteria) {
        this.livelloBatteria = livelloBatteria;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BiciElettrica that)) return false;
        if (!super.equals(o)) return false;
        return livelloBatteria == that.livelloBatteria;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), livelloBatteria);
    }

    @Override
    public String toString() {
        return "BiciElettrica{" +
                "livelloBatteria=" + livelloBatteria +
                "} " + super.toString();
    }

    @Override
    public double calcolaAffidabilita() throws AffidabilitaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Guasta")) {
            throw new AffidabilitaNonCalcolabileException("Impossibile calcolare l'affidabilita di una bici guasta");
        }
        return (double) this.getLivelloBatteria() /  ChronoUnit.DAYS.between(this.getDataUltimaManutenzione(), LocalDate.now());
    }

    @Override
    public void eseguiTurno() {
        Random random = new Random();
        System.out.println("Giro eseguito per la bici elettrica");
        this.setLivelloBatteria(this.getLivelloBatteria() + (random.nextInt(20 - 5 + 1 ) + 5));
    }
}
