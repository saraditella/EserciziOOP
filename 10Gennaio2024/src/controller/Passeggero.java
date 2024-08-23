package controller;

import exceptions.LimitePuntiFedeltaException;

import java.util.Objects;

public abstract class Passeggero {
    private String cognome;
    private String nome;
    private int puntiFedelta;
    private int annoIscrizionePianoFedelta;

    public Passeggero(String cognome, String nome, int puntiFedelta, int annoIscrizionePianoFedelta) {
        this.cognome = cognome;
        this.nome = nome;
        this.puntiFedelta = puntiFedelta;
        this.annoIscrizionePianoFedelta = annoIscrizionePianoFedelta;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getPuntiFedelta() {
        return puntiFedelta;
    }

    public void setPuntiFedelta(int puntiFedelta) {
        this.puntiFedelta = puntiFedelta;
    }

    public int getAnnoIscrizionePianoFedelta() {
        return annoIscrizionePianoFedelta;
    }

    public void setAnnoIscrizionePianoFedelta(int annoIscrizionePianoFedelta) {
        this.annoIscrizionePianoFedelta = annoIscrizionePianoFedelta;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Passeggero that = (Passeggero) o;
        return puntiFedelta == that.puntiFedelta && annoIscrizionePianoFedelta == that.annoIscrizionePianoFedelta && Objects.equals(cognome, that.cognome) && Objects.equals(nome, that.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cognome, nome, puntiFedelta, annoIscrizionePianoFedelta);
    }

    @Override
    public String toString() {
        return "Passeggero{" +
                "cognome='" + cognome + '\'' +
                ", nome='" + nome + '\'' +
                ", puntiFedelta=" + puntiFedelta +
                ", annoIscrizionePianoFedelta=" + annoIscrizionePianoFedelta +
                '}';
    }

    public abstract void guadagnaPunti(int miglia) throws LimitePuntiFedeltaException;
}
