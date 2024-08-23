package ristorante;

import exceptions.InvalidCostException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Ordinazione {
    private List<PietanzaRichiesta> listaPietanze;
    private int numeroTavolo;

    public Ordinazione(List<PietanzaRichiesta> listaPietanze, int numeroTavolo) {
        this.listaPietanze = listaPietanze;
        this.numeroTavolo = numeroTavolo;
    }

    public List<PietanzaRichiesta> getListaPietanze() {
        return listaPietanze;
    }

    public void setListaPietanze(List<PietanzaRichiesta> listaPietanze) {
        this.listaPietanze = listaPietanze;
    }

    public int getNumeroTavolo() {
        return numeroTavolo;
    }

    public void setNumeroTavolo(int numeroTavolo) {
        this.numeroTavolo = numeroTavolo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ordinazione that = (Ordinazione) o;
        return numeroTavolo == that.numeroTavolo && Objects.equals(listaPietanze, that.listaPietanze);
    }

    @Override
    public int hashCode() {
        return Objects.hash(listaPietanze, numeroTavolo);
    }

    @Override
    public String toString() {
        return "Ordinazione{" +
                "listaPietanze=" + listaPietanze +
                ", numeroTavolo=" + numeroTavolo +
                '}';
    }

    public void aggiungiPietanza(PietanzaRichiesta pietanza) {
        for(PietanzaRichiesta p : listaPietanze) {
            if(p.equals(pietanza) && !p.isServita()) {
                p.setQuantita(p.getQuantita() + 1);
            }
        }
        listaPietanze.add(pietanza);
        Comparator<PietanzaRichiesta> comparator = Comparator.comparing(p -> p.getPietanza().getNome());
        listaPietanze.sort(comparator);
    }

    public ArrayList<PietanzaRichiesta> dammiProssimePietanze() {
        ArrayList<PietanzaRichiesta> pietanzeNonServite = new ArrayList<PietanzaRichiesta>();
        pietanzeNonServite = (ArrayList<PietanzaRichiesta>) this.listaPietanze.stream()
                .filter(p -> !p.isServita())
                .collect(Collectors.toList());
        return pietanzeNonServite;
    }

    public double dammiConto() throws InvalidCostException {
        for(PietanzaRichiesta p : listaPietanze) {
            if(!p.isServita()) {
                throw new InvalidCostException("Non puoi chiedere il conto, hai ancora da mangiare. Sei scemo se te ne vai senza farti portare al tavolo la pietanza per cui hai pagato!");
            }
        }
        double conto = 0.0;
        for(PietanzaRichiesta p : listaPietanze) {
            conto += p.getPietanza().dammiCosto() * p.getQuantita();

        }
        return conto;
    }

    public void setPietanzaServito(int i) {
        if(i < 0 || i >= listaPietanze.size()) {
            throw new IndexOutOfBoundsException("Indice non valido");
        }
        if(!listaPietanze.get(i).isServita()) {
            listaPietanze.get(i).setServita(true);
        }

    }
}
