package idraulici;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public abstract class Idraulico {
    private int matricola;
    private String cognome;
    private String nome;
    private List<String> interventi;
    private int numeroInterventiEffettuati;

    public Idraulico(int matricola, String cognome, String nome) {
        this.matricola = matricola;
        this.cognome = cognome;
        this.nome = nome;
        this.interventi = new ArrayList<>();
        this.numeroInterventiEffettuati = 0;

    }

    public int getMatricola() {
        return matricola;
    }

    public void setMatricola(int matricola) {
        this.matricola = matricola;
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

    public List<String> getInterventi() {
        return interventi;
    }

    public void setInterventi(List<String> interventi) {
        this.interventi = interventi;
    }

    public int getNumeroInterventiEffettuati() {
        return numeroInterventiEffettuati;
    }

    public void setNumeroInterventiEffettuati(int numeroInterventiEffettuati) {
        this.numeroInterventiEffettuati = numeroInterventiEffettuati;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Idraulico idraulico = (Idraulico) o;
        return matricola == idraulico.matricola && numeroInterventiEffettuati == idraulico.numeroInterventiEffettuati && Objects.equals(cognome, idraulico.cognome) && Objects.equals(nome, idraulico.nome) && Objects.equals(interventi, idraulico.interventi);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matricola, cognome, nome, interventi, numeroInterventiEffettuati);
    }

    @Override
    public String toString() {
        return "Idraulico{" +
                "matricola=" + matricola +
                ", cognome='" + cognome + '\'' +
                ", nome='" + nome + '\'' +
                ", interventi=" + interventi +
                ", numeroInterventiEffettuati=" + numeroInterventiEffettuati +
                '}';
    }

    public void effettuaIntervento(String intervento) {
            if(!this.interventi.contains(intervento)) {
                this.interventi.add(intervento);
            }
            this.numeroInterventiEffettuati++;
    }

}
