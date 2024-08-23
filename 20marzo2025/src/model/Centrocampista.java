package model;

import exceptions.AzioneException;
import exceptions.EnergiaEsauritaException;

import java.io.Serializable;
import java.util.Objects;

public class Centrocampista extends Giocatore implements Serializable {
    private int creativita;
    private static final long serialVersionUID = 1L;

    public Centrocampista(String nome, int energia, int creativita) {
        super(nome, energia);
        this.creativita = creativita;
    }

    @Override
    public void eseguiAzione(Giocatore g) throws AzioneException {
        if(g == this || this.getEnergia() == 0) {
            throw new AzioneException("Azione rivolta verso sé stessi oppure il giocatore non ha energia");
        }
        g.recuperaEnergia(this.creativita/3);
    }

    public int getCreativita() {
        return creativita;
    }

    public void setCreativita(int creativita) {
        this.creativita = creativita;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Centrocampista that = (Centrocampista) o;
        return creativita == that.creativita;
    }

    @Override
    public String toString() {
        return "Centrocampista{" +
                "creativita=" + creativita +
                "} " + super.toString();
    }
}
