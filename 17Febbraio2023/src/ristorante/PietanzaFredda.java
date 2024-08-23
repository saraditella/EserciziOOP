package ristorante;

import java.util.List;
import java.util.Objects;

public class PietanzaFredda extends Pietanza {
    private String tipo;

    public PietanzaFredda(String nome, List<String> ingredienti, int numeroKcal, String tipo) {
        super(nome, ingredienti, numeroKcal);
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "PietanzaFredda{" +
                "tipo='" + tipo + '\'' +
                "} " + super.toString();
    }

    @Override
    public String dammiNome() {
        String nome = "";
        if(tipo.equalsIgnoreCase("Antipasto")) {
            nome = "Antipasto";
        } else if(tipo.equalsIgnoreCase("Dolce")) {
            nome = "Dolce";
        }
        return nome;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        PietanzaFredda that = (PietanzaFredda) o;
        return Objects.equals(tipo, that.tipo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), tipo);
    }

    @Override
    public double dammiCosto() {
        int costo = 0;
        if(this.dammiNome().equals("Antipasto")) {
            costo = 8;
        } else if(this.dammiNome().equals("Dolce")) {
            costo = 6;
        }
        return (double) costo;
    }
}
