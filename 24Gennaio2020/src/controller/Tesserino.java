package controller;

import exceptions.TesserinoScadutoException;

import java.util.Objects;

public abstract class Tesserino {
    private String codice;
    private String nome;
    private String cognome;
    private boolean attivo;

    public Tesserino(String codice, String nome, String cognome) {
        this.codice = codice;
        this.nome = nome;
        this.cognome = cognome;
        this.attivo = false;
    }

    public String getCodice() {
        return codice;
    }

    public void setCodice(String codice) {
        this.codice = codice;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public boolean isAttivo() {
        return attivo;
    }

    public void setAttivo(boolean attivo) {
        this.attivo = attivo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tesserino tesserino = (Tesserino) o;
        return attivo == tesserino.attivo && Objects.equals(codice, tesserino.codice) && Objects.equals(nome, tesserino.nome) && Objects.equals(cognome, tesserino.cognome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codice, nome, cognome, attivo);
    }

    @Override
    public String toString() {
        return "Tesserino{" +
                "codice='" + codice + '\'' +
                ", nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", attivo=" + attivo +
                '}';
    }

    public void attiva() {
        if(this.isAttivo()) {
            throw new RuntimeException("Il tesserino è già attivo");
        }
        this.setAttivo(true);
    }

    public void disattiva() {
        if(!this.isAttivo()) {
            throw new RuntimeException("Il tesserino non si può disattivare perché ancora attivo");
        }
        this.setAttivo(false);
    }

    public abstract double paga() throws TesserinoScadutoException;
}
