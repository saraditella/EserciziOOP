package ristorante;

import java.util.List;
import java.util.Objects;

public abstract class Pietanza {
    private String nome;
    private List<String> ingredienti;
    private int numeroKcal;

    public Pietanza(String nome, List<String> ingredienti, int numeroKcal) {
        this.nome = nome;
        this.ingredienti = ingredienti;
        this.numeroKcal = numeroKcal;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<String> getIngredienti() {
        return ingredienti;
    }

    public void setIngredienti(List<String> ingredienti) {
        this.ingredienti = ingredienti;
    }

    public int getNumeroKcal() {
        return numeroKcal;
    }

    public void setNumeroKcal(int numeroKcal) {
        this.numeroKcal = numeroKcal;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pietanza pietanza = (Pietanza) o;
        return numeroKcal == pietanza.numeroKcal && Objects.equals(nome, pietanza.nome) && Objects.equals(ingredienti, pietanza.ingredienti);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, ingredienti, numeroKcal);
    }

    @Override
    public String toString() {
        return "Pietanza{" +
                "nome='" + nome + '\'' +
                ", ingredienti=" + ingredienti +
                ", numeroKcal=" + numeroKcal +
                '}';
    }

    public abstract String dammiNome();
    public abstract double dammiCosto();
}
