package logic;

import controller.Automezzo;
import exceptions.TargaException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Herz {
    List<Automezzo> automezzi;

    public Herz() {
        this.automezzi = new ArrayList<Automezzo>();
    }

    public List<Automezzo> getAutomezzi() {
        return automezzi;
    }

    public void setAutomezzi(List<Automezzo> automezzi) {
        this.automezzi = automezzi;
    }
    public void aggiungiAutomezzo(Automezzo automezzo) {
        for(Automezzo a : this.automezzi) {
            if(a.getTarga().equals(automezzo.getTarga())) {
                throw new RuntimeException("Automezzo già presente");
            }
        }
        automezzi.add(automezzo);
        automezzi.sort(Comparator.comparing(Automezzo :: getTarga));
    }

    public Automezzo dammiAutomezzoPerTarga(String targa) {
        for(Automezzo a : automezzi) {
            if(a.getTarga().equals(targa)) {
                return a;
            }
        }
        return null;
    }



    public List<Automezzo> dammiAutomezziPerModello(String modello) {
    List<Automezzo> automezziPerModello = new ArrayList<>();
        for(Automezzo a : automezzi) {
             if(a.getModello().equals(modello)) {
               automezziPerModello.add(a);
             }
        }
        return automezziPerModello;
    }

    public List<Automezzo> dammiAutomezziInPrestito() {
        List<Automezzo> automezziInPrestito = new ArrayList<>();
        for(Automezzo a : automezzi) {
            if(!a.isDisponibile()) {
                automezziInPrestito.add(a);
            }
        }
        return automezziInPrestito;
    }

    public void effettuaPrestito(String targa) throws TargaException {
        for(Automezzo a : automezzi ) {
            if(a.getTarga().equals(targa)) {
                a.prestito(LocalDate.now());
                return;
            }
        }
        throw new TargaException("La targa non è presente negli automezzi della lista");
    }

    public double effettuaReso(String targa) throws TargaException {
        for(Automezzo a : automezzi) {
            if(a.getTarga().equals(targa)) {
                return a.reso(LocalDate.now());
            }
        }
        throw new TargaException("Targa non presente nella lista di automezzi considerata");
    }

    public Automezzo dammiAutomezzoPerTargaLambda(String targa) {
        return automezzi.stream()
                .filter(p->p.getTarga().equals(targa))
                .findFirst()
                .orElse(null);
    }

    public List<Automezzo> dammiAutomezziPerModelloLambda(String modello) {
        return automezzi.stream()
                .filter(a->a.getModello().equals(modello))
                .collect(Collectors.toList());
    }

    public List<Automezzo> dammiAutomezziInPrestitoLambda() {
        return automezzi.stream()
                .filter(a->!a.isDisponibile())
                .collect(Collectors.toList());
    }
}
