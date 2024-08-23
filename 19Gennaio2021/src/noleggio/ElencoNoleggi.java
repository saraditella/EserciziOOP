package noleggio;

import exceptions.BadIdException;

import java.util.*;
import java.util.stream.Collectors;

public class ElencoNoleggi {
    List<Noleggio> noleggi;

    public ElencoNoleggi() throws BadIdException {
        this.noleggi = new ArrayList<>();
    }

    public List<Noleggio> getNoleggi() {
        return noleggi;
    }

    public void setNoleggi(List<Noleggio> noleggi) {
        this.noleggi = noleggi;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ElencoNoleggi that = (ElencoNoleggi) o;
        return Objects.equals(noleggi, that.noleggi);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(noleggi);
    }

    @Override
    public String toString() {
        return "ElencoNoleggi{" +
                "noleggi=" + noleggi +
                '}';
    }

    public void aggiungiNoleggio(Noleggio n) throws BadIdException {
        for(Noleggio noleggio : noleggi) {
            if(n.getDocumentoDiIdentificazione() == noleggio.getDocumentoDiIdentificazione()) {
                throw new BadIdException("Il documento di identificazione già in uso");
            }
        }

        this.noleggi.add(n);
        this.noleggi.sort(Comparator.comparing(Noleggio::getDocumentoDiIdentificazione));
    }

    public double calcolaPenaliRitardo() {
        double totalePenali = 0.0;
        for(Noleggio noleggio : noleggi) {
            totalePenali += noleggio.calcolaPenali();
        }
        return totalePenali;
    }

    public double calcolaPenaliRitardoLambda() {
        return this.noleggi.stream()
                .mapToDouble(Noleggio::calcolaPenali)
                .sum();
    }

    public ArrayList<Noleggio> cerca(String t) {
        ArrayList<Noleggio> noleggiConUnCertoTitolo = null;
        for(Noleggio noleggio : noleggi) {
            if(noleggio.getFilm().getTitolo().equalsIgnoreCase(t)) {
               noleggiConUnCertoTitolo.add(noleggio);
            }
        }
        return noleggiConUnCertoTitolo;
    }

    public ArrayList<Noleggio> cercaLambda(String t) {
        return noleggi.stream()
                .filter(noleggio -> noleggio.getFilm().getTitolo().equalsIgnoreCase(t))
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
