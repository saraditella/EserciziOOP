package noleggio;

import exceptions.BadIdException;

import java.util.Objects;

public class Noleggio {
    private Film film;
    private int documentoDiIdentificazione;
    private int ritardoDiConsegnaFilm;


    public Noleggio(Film film, int documentoDiIdentificazione, int ritardoDiConsegnaFilm) throws BadIdException {
        this.film = film;

        if(documentoDiIdentificazione < 0) {
            throw new BadIdException("Il documento di identificazione non può essere un numero negativo");
        }
        this.documentoDiIdentificazione = documentoDiIdentificazione;
        this.ritardoDiConsegnaFilm = ritardoDiConsegnaFilm;
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        this.film = film;
    }

    public int getDocumentoDiIdentificazione() {
        return documentoDiIdentificazione;
    }

    public void setDocumentoDiIdentificazione(int documentoDiIdentificazione) throws BadIdException {
        if( documentoDiIdentificazione < 0) {
            throw new BadIdException("Il documento di didentificazione non può essere un numero negativo");
        }
        this.documentoDiIdentificazione = documentoDiIdentificazione;
    }

    public int getRitardoDiConsegnaFilm() {
        return ritardoDiConsegnaFilm;
    }

    public void setRitardoDiConsegnaFilm(int ritardoDiConsegnaFilm) {
        this.ritardoDiConsegnaFilm = ritardoDiConsegnaFilm;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Noleggio noleggio = (Noleggio) o;
        return documentoDiIdentificazione == noleggio.documentoDiIdentificazione && ritardoDiConsegnaFilm == noleggio.ritardoDiConsegnaFilm && Objects.equals(film, noleggio.film);
    }

    @Override
    public int hashCode() {
        return Objects.hash(film, documentoDiIdentificazione, ritardoDiConsegnaFilm);
    }

    @Override
    public String toString() {
        return "Noleggio{" +
                "film=" + film +
                ", documentoDiIdentificazione=" + documentoDiIdentificazione +
                ", ritardoDiConsegnaFilm=" + ritardoDiConsegnaFilm +
                '}';
    }

    public double calcolaPenali() {
        return this.getFilm().calcolaPenaleRitardo(ritardoDiConsegnaFilm);
    }
}
