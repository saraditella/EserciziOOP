package controller;

import java.util.Objects;

public abstract class Animale {
    private String nome;
    private double peso;
    private int zampe;
    private int numeroInvocazioni;

    public Animale(String nome, double peso, int zampe) {
        this.nome = nome;
        this.peso = peso;
        this.zampe = zampe;
        this.numeroInvocazioni = 0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int getZampe() {
        return zampe;
    }

    public void setZampe(int zampe) {
        this.zampe = zampe;
    }

    public int getNumeroInvocazioni() {
        return numeroInvocazioni;
    }

    public void setNumeroInvocazioni(int numeroInvocazioni) {
        this.numeroInvocazioni = numeroInvocazioni;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Animale animale = (Animale) o;
        return Double.compare(peso, animale.peso) == 0 && zampe == animale.zampe && Objects.equals(nome, animale.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, peso, zampe);
    }

    @Override
    public String toString() {
        return "Animale{" +
                "nome='" + nome + '\'' +
                ", peso=" + peso +
                ", zampe=" + zampe +
                '}';
    }
    public abstract boolean vuoiMangiare();
    public  void mangia() {
        if(vuoiMangiare()) {
            this.setNumeroInvocazioni(0);
        }
    }
}
