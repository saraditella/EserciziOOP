package ristorante;

import exceptions.QuantitaException;

import java.util.Objects;

public class PietanzaRichiesta{
    private Pietanza pietanza;
    private int quantita;
    private boolean servita;

    public PietanzaRichiesta(Pietanza pietanza, int quantita, boolean servita) {
        this.pietanza = pietanza;
        this.quantita = quantita;
        this.servita = servita;
    }

    public Pietanza getPietanza() {
        return pietanza;
    }

    public void setPietanza(Pietanza pietanza) {
        if(this.quantita < 0) {
            throw new QuantitaException("Una quantità negativa non può essere aggiunta");
        }
        this.pietanza = pietanza;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public boolean isServita() {
        return servita;
    }

    public void setServita(boolean servita) {
        this.servita = servita;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PietanzaRichiesta that = (PietanzaRichiesta) o;
        return quantita == that.quantita && servita == that.servita && Objects.equals(pietanza, that.pietanza);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pietanza, quantita, servita);
    }

    @Override
    public String toString() {
        return "PietanzaRichiesta{" +
                "pietanza=" + pietanza +
                ", quantita=" + quantita +
                ", servita=" + servita +
                '}';
    }
}
