package noleggio;

import java.util.Objects;

public abstract class Film {
    public int codiceIdentificativo;
    public String titolo;

    public Film(int codiceIdentificativo, String titolo) {
        this.codiceIdentificativo = codiceIdentificativo;
        this.titolo = titolo;
    }

    public int getCodiceIdentificativo() {
        return codiceIdentificativo;
    }

    public void setCodiceIdentificativo(int codiceIdentificativo) {
        this.codiceIdentificativo = codiceIdentificativo;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Film film = (Film) o;
        return Objects.equals(codiceIdentificativo, film.codiceIdentificativo) && Objects.equals(titolo, film.titolo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceIdentificativo, titolo);
    }

    @Override
    protected Film clone() throws CloneNotSupportedException {
        return (Film) super.clone();
    }

    public double calcolaPenaleRitardo(int giorniRitardo) {
        return 2 * giorniRitardo;
    }
}
