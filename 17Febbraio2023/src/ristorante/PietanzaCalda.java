package ristorante;

import java.util.List;
import java.util.Objects;

public class PietanzaCalda extends Pietanza {
    private int tempoDiCottura;
    private int peso;

    public PietanzaCalda(String nome, List<String> ingredienti, int numeroKcal, int tempoDiCottura, int peso) {
        super(nome, ingredienti, numeroKcal);
        this.tempoDiCottura = tempoDiCottura;
        this.peso = peso;
    }

    public int getTempoDiCottura() {
        return tempoDiCottura;
    }

    public void setTempoDiCottura(int tempoDiCottura) {
        this.tempoDiCottura = tempoDiCottura;
    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PietanzaCalda that = (PietanzaCalda) o;
        return tempoDiCottura == that.tempoDiCottura && peso == that.peso;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), tempoDiCottura, peso);
    }

    @Override
    public String toString() {
        return "PietanzaCalda{" +
                "tempoDiCottura=" + tempoDiCottura +
                ", peso=" + peso +
                "} " + super.toString();
    }

    @Override
    public String dammiNome() {
        return "Pietanza Calda: " + this.getNome();
    }

    @Override
    public double dammiCosto() {
        return (double) 40 * this.getPeso();
    }
}
