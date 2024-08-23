package idraulici;

import exceptions.IdraulicoNonAbilitatoException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class PortaleIdraulici {
    private List<Idraulico> idraulici;

    public PortaleIdraulici() {
        this.idraulici = new ArrayList<>();
    }

    public List<Idraulico> getIdraulici() {
        return idraulici;
    }

    public void setIdraulici(List<Idraulico> idraulici) {
        this.idraulici = idraulici;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PortaleIdraulici that = (PortaleIdraulici) o;
        return Objects.equals(idraulici, that.idraulici);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idraulici);
    }

    public void aggiungiIdraulico(Idraulico i) {
        this.idraulici.add(i);
        this.idraulici.sort(Comparator.comparingInt(Idraulico::getNumeroInterventiEffettuati).reversed());
    }

    public void effettuaInterventoPerMatricola(int matricola, String intervento) throws IdraulicoNonAbilitatoException {
        for(Idraulico i : idraulici) {
            if(i.getMatricola() == matricola) {
                if(i.getInterventi().contains(intervento)) {
                    i.effettuaIntervento(intervento);
                } else {
                    throw new IdraulicoNonAbilitatoException("L'idraulico in questione non è abilitato a svolgere questa mansione");
                }
                return; //trovato l'idraulico esco
            }
        }
    }

    public Idraulico getIdraulicoConPiuInterventi() {
        if(idraulici.isEmpty()) {
            return null;
        }
        return idraulici.stream().max(Comparator.comparingInt(Idraulico::getNumeroInterventiEffettuati))
                .orElse(null);
    }

    public List<TecnicoCaldaia> ricercaIdraulicoPerMarca(String marca) {
        List<TecnicoCaldaia> idraulico = new ArrayList<>();
        for(Idraulico i : idraulici) {
            if(i instanceof TecnicoCaldaia t) {
                if(t.getCaseCostruttrici().contains(marca)) {
                    idraulico.add(t);
                }
            }
        }
        return idraulico;
    }
}
