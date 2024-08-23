package controller;

import exceptions.AffidabilitaNonCalcolabileException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.Random;

public class BiciMeccanica extends BiciclettaCondivisa {
    private int chilometriPercorsi;

    public BiciMeccanica(String codiceBici, String stazioneCorrente, LocalDate dataUltimaManutenzione, String stato, int chilometriPercorsi) {
        super(codiceBici, stazioneCorrente, dataUltimaManutenzione, stato);
        this.chilometriPercorsi = chilometriPercorsi;
    }

    public int getChilometriPercorsi() {
        return chilometriPercorsi;
    }

    public void setChilometriPercorsi(int chilometriPercorsi) {
        this.chilometriPercorsi = chilometriPercorsi;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BiciMeccanica that)) return false;
        if (!super.equals(o)) return false;
        return chilometriPercorsi == that.chilometriPercorsi;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), chilometriPercorsi);
    }

    @Override
    public String toString() {
        return "BiciMeccanica{" +
                "chilometriPercorsi=" + chilometriPercorsi +
                "} " + super.toString();
    }

    @Override
    public double calcolaAffidabilita() throws AffidabilitaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Guasta")) {
            throw new AffidabilitaNonCalcolabileException("Impossibile calcolare l'affidabilita di una bici guasta");
        }
        return 1000.0 / (this.getChilometriPercorsi() + ChronoUnit.DAYS.between(this.getDataUltimaManutenzione(), LocalDate.now()));
    }

    @Override
    public void eseguiTurno() {
        Random random = new Random();
        System.out.println("Giro eseguito per la bici meccanica");
        this.setChilometriPercorsi(this.getChilometriPercorsi() + (random.nextInt(15) + 1));
    }
}
