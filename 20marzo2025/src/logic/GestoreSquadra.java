package logic;

import exceptions.AzioneException;
import exceptions.GiocatoreException;
import exceptions.NomeDuplicatoException;
import model.Giocatore;

import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class GestoreSquadra implements Serializable{
    private String nome;
    private int massimoGiocatori;
    private List<Giocatore> giocatori;
    //private int numeroGiocatori;  -> non serve. usa direttamente giocatori.size() per evitare inconsistenza
    private static final long serialVersionUID = 1L;

    public GestoreSquadra(String nome, int massimoGiocatori) {
        this.nome = nome;
        this.massimoGiocatori = massimoGiocatori;
        giocatori = new ArrayList<>();
        //this.numeroGiocatori = 0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getMassimoGiocatori() {
        return massimoGiocatori;
    }

    public void setMassimoGiocatori(int massimoGiocatori) {
        this.massimoGiocatori = massimoGiocatori;
    }

    public List<Giocatore> getGiocatori() {
        return giocatori;
    }

    public void setGiocatori(List<Giocatore> giocatori) {
        this.giocatori = giocatori;
    }

    public void addGiocatore(Giocatore g) throws NomeDuplicatoException, GiocatoreException {
        if (this.giocatori.size() == this.massimoGiocatori) {
            throw new GiocatoreException("Raggiunto il massimo numero di giocatori");
        }

        for( Giocatore giocatore : giocatori ) {
            if(giocatore.getNome().equals(g.getNome())) {
                throw new NomeDuplicatoException("Nome duplicato");
            }
        }
        giocatori.add(g);
        //this.numeroGiocatori++;

    }

    public Giocatore scegliGiocatore(List<Giocatore> giocatori) {
        if(giocatori == null || giocatori.isEmpty() ) {
            throw new IllegalArgumentException("Lista dei giocatori vuota");
        }
        Random rand = new Random();
        int index = rand.nextInt(giocatori.size());
        return giocatori.get(index);
    }

    //se usi try catch inutile usare throws
    public List<String> eseguiPartita(GestoreSquadra gs) {
        //cronaca della partita
        List<String> eventi = new ArrayList<>();

        List<Giocatore> attivisquadraAttacco = this.giocatori.stream()
                .filter(g -> g.getEnergia() > 0)
                .collect(Collectors.toList());

        List<Giocatore> attiviSquadraDifesa = gs.giocatori.stream()
                .filter(g -> g.getEnergia() > 0).collect(Collectors.toList());

        //ci sono due squadre: turnazione
        boolean turnoThis = true; //ogni ciclo si inverte

        while (!attivisquadraAttacco.isEmpty() && !attiviSquadraDifesa.isEmpty()) {
            Giocatore attaccante;
            Giocatore bersaglio;

            if (turnoThis) {
                attaccante = scegliGiocatore(attivisquadraAttacco);
                bersaglio = scegliGiocatore(attiviSquadraDifesa);
            } else {
                attaccante = scegliGiocatore(attiviSquadraDifesa);
                bersaglio = scegliGiocatore(attivisquadraAttacco);
            }

            try {
                attaccante.eseguiAzione(bersaglio);
                eventi.add(attaccante.getNome() + " ha colpito " + bersaglio.getNome() + " (energia residua: " + bersaglio.getEnergia() + ")");
            } catch (AzioneException e) {
                eventi.add(attaccante.getNome() + " ha fallito: " + e.getMessage());
            }
            //aggiorna le liste di giocatori attivi di entrambe le squadre
            attivisquadraAttacco = this.filtraGiocatori(g -> g.getEnergia() > 0);
            attiviSquadraDifesa = gs.filtraGiocatori(g -> g.getEnergia() > 0);

            //rimuovi giocatori deboli dalla lista interna di entrambe le squadre
            this.rimuoviGiocatoriDeboli();
            gs.rimuoviGiocatoriDeboli();

            turnoThis = !turnoThis;
        }

        if(attivisquadraAttacco.isEmpty()) {
            eventi.add("Vince la squadra " + gs.getNome());
        } else {
            eventi.add("Vince la squadra " + this.getNome());
        }

        return eventi;
    }

    public List<Giocatore> filtraGiocatori(Predicate<Giocatore> criterio) {
            return this.giocatori.stream()
                    .filter(criterio)
                    .collect(Collectors.toList());
    }

    public void rimuoviGiocatoriDeboli() {
        this.giocatori.removeIf(g -> g.getEnergia() <= 0);

    }

    public void rimuoviGiocatoriDeboliiterativa() {
        Iterator<Giocatore> it = this.giocatori.iterator();
        while(it.hasNext()) {
            Giocatore g = it.next();
            if(g.getEnergia() <= 0) {
                it.remove();
            }
        }
    }

    public static void salvaSquadraBinario(GestoreSquadra squadra, String nomeFile) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(nomeFile))) {
            out.writeObject(squadra);
        }
    }

    public static GestoreSquadra caricaSquadraBinario(String nomeFile) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(nomeFile))) {
            return (GestoreSquadra) in.readObject();
        }
    }
}
