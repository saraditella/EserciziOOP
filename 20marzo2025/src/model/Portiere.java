package model;

import exceptions.AzioneException;

import java.io.Serializable;
import java.util.Objects;

public class Portiere extends Giocatore implements Cloneable, Serializable {
    private int riflessi;
    private static final long serialVersionUID = 1L;

    public Portiere(String nome, int energia, int riflessi) {
        super(nome, energia);
        this.riflessi = riflessi;
    }

    @Override
    public void eseguiAzione(Giocatore g) throws AzioneException {
        //g == this verifica l'identità
        if(g == this || this.getEnergia() == 0) {
            throw new AzioneException("Azione rivolta verso sé stessi oppure il giocatore non ha energia");
        }
        g.riduciEnergia(this.riflessi/2);
    }

    public int getRiflessi() {
        return riflessi;
    }

    public void setRiflessi(int riflessi) {
        this.riflessi = riflessi;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Portiere portiere = (Portiere) o;
        return riflessi == portiere.riflessi;
    }

    @Override
    public String toString() {
        return "Portiere{" +
                "riflessi=" + riflessi +
                "} " + super.toString();
    }

}
