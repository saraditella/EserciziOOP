package model;

import exceptions.AzioneException;
import exceptions.EnergiaEsauritaException;

import java.io.Serializable;
import java.util.Objects;

public class Attaccante extends Giocatore implements Serializable {
    private int potenzaTiro;
    private static final long serialVersionUID = 1L;

    public Attaccante(String nome, int energia, int potenzaTiro) {
        super(nome, energia);
        this.potenzaTiro = potenzaTiro;
    }

    public void eseguiAzione(Giocatore g) throws AzioneException {
        if(g == this || this.getEnergia() == 0) {
            throw new AzioneException("Azione rivolta verso sé stessi oppure il giocatore non ha energia");
        }
        g.riduciEnergia(this.potenzaTiro/2);
    }

    public int getPotenzaTiro() {
        return potenzaTiro;
    }

    public void setPotenzaTiro(int potenzaTiro) {
        this.potenzaTiro = potenzaTiro;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Attaccante that = (Attaccante) o;
        return potenzaTiro == that.potenzaTiro;
    }

    @Override
    public String toString() {
        return "Attaccante{" +
                "potenzaTiro=" + potenzaTiro +
                "} " + super.toString();
    }
}
