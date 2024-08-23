package logic;

import controller.Concerto;
import controller.EventoCulturale;
import controller.Mostra;
import exceptions.AttrattivitaNonCalcolabileException;
import exceptions.EventoDuplicatoException;
import exceptions.LimiteEventiAttiviException;

import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class GestoreEventi {
    private String nomeOrganizzatore;
    private int numeroMassimoEventi;
    List<EventoCulturale> eventi;

    public GestoreEventi(String nomeOrganizzatore, int numeroMassimoEventi) {
        this.nomeOrganizzatore = nomeOrganizzatore;
        this.numeroMassimoEventi = numeroMassimoEventi;
        this.eventi = new ArrayList<>();
    }

    public String getNomeOrganizzatore() {
        return nomeOrganizzatore;
    }

    public void setNomeOrganizzatore(String nomeOrganizzatore) {
        this.nomeOrganizzatore = nomeOrganizzatore;
    }

    public int getNumeroMassimoEventi() {
        return numeroMassimoEventi;
    }

    public void setNumeroMassimoEventi(int numeroMassimoEventi) {
        this.numeroMassimoEventi = numeroMassimoEventi;
    }

    public List<EventoCulturale> getEventi() {
        return eventi;
    }

    public void setEventi(List<EventoCulturale> eventi) {
        this.eventi = eventi;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GestoreEventi that = (GestoreEventi) o;
        return numeroMassimoEventi == that.numeroMassimoEventi && Objects.equals(nomeOrganizzatore, that.nomeOrganizzatore) && Objects.equals(eventi, that.eventi);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeOrganizzatore, numeroMassimoEventi, eventi);
    }

    @Override
    public String toString() {
        return "GestoreEventi{" +
                "nomeOrganizzatore='" + nomeOrganizzatore + '\'' +
                ", numeroMassimoEventi=" + numeroMassimoEventi +
                ", eventi=" + eventi +
                '}';
    }

    public void aggiungiEvento(EventoCulturale e) {
        for(EventoCulturale evento : this.getEventi()) {
            if(evento.getCodiceEvento().equals(e.getCodiceEvento())) {
                throw new EventoDuplicatoException("Levento con questo codice è gia presente");
            }
        }
        this.getEventi().add(e);
        this.getEventi().sort(EventoCulturale::compareTo);
    }

    public void aggiungiEventoComparator(EventoCulturale e) {
        for(EventoCulturale evento : this.getEventi()) {
            if(evento.getCodiceEvento().equals(e.getCodiceEvento())) {
                throw new EventoDuplicatoException("Levento con questo codice è gia presente");
            }
        }
        this.getEventi().add(e);
        this.getEventi().sort(Comparator.comparingInt(EventoCulturale::getPostiDisponibili));
    }

    public List<EventoCulturale> filtraEventi(Predicate<EventoCulturale> p) {
        return this.getEventi().stream().filter(p).collect(Collectors.toList());
    }

    public void rimuoviEventiVecchi(LocalDate limite) {
        this.getEventi().removeIf(e->e.getDataEvento().isBefore(limite));
    }

    public void avviaEventi() throws LimiteEventiAttiviException {
        int numeroEventiInCorso = 0;
        for(EventoCulturale e : getEventi()) {
            if(e.getStato().equalsIgnoreCase("In corso")) {
                numeroEventiInCorso++;
            }
        }
        for(EventoCulturale e : getEventi()) {
            if(e.getStato().equalsIgnoreCase("Programmati")) {
                if(numeroEventiInCorso < this.getNumeroMassimoEventi()) {
                    e.setStato("In corso");
                    numeroEventiInCorso++;
                } else {
                    throw new LimiteEventiAttiviException("Superato il numero di eventi attivi possibili per questo gestore");
                }
            }
        }
    }

    public double calcolaAttrattivitaTotale() {
        return this.getEventi().stream().filter(e->e.getStato().equalsIgnoreCase("Attivo")).mapToDouble(e-> {
            try {
                return e.calcolaAttrattivita();
            } catch (AttrattivitaNonCalcolabileException ex) {
                System.err.println(ex.getMessage());
            }
            return 0;
        }).sum();
    }

    public EventoCulturale cercaEvento(String codiceEvento) {
        return this.getEventi().stream().filter(e -> e.getCodiceEvento().equalsIgnoreCase(codiceEvento)).findFirst().orElse(null);
    }

    public void prenotaEvento(int i) {
        EventoCulturale evento = this.getEventi().get(i);
        evento.prenota();
    }

    public void salvaSuFileDat(String fileName) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this.getEventi());
        }
    }

    public static List<EventoCulturale> caricaDaFileDat(String fileName) throws IOException, ClassNotFoundException {
        List<EventoCulturale> eventiCaricati = new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            eventiCaricati = (List<EventoCulturale>) ois.readObject();
            return eventiCaricati;
        }
    }

    public void salvaSuFileTesto(String fileName) throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for(EventoCulturale evento : this.getEventi()) {
                if(evento instanceof Concerto c) {
                    writer.write("Concerto" + "," + c.getCodiceEvento() + "," + c.getTitolo() + "," + c.getDataEvento() + "," + c.getPostiDisponibili() + "," + c.getStato() + "," + c.getGenereMusicale() + "," + c.getDurataMinuti());
                } else if( evento instanceof Mostra m) {
                    writer.write("Mostra" + "," + m.getCodiceEvento() + "," + m.getTitolo() + "," + m.getDataEvento() + "," + m.getPostiDisponibili() + "," + m.getStato() + "," +m.getNumeroOpere() + "," + m.getCuratore());
                }
                writer.newLine();
            }
        }
    }

    public static List<EventoCulturale> caricaDaFileTesto(String fileName) throws IOException {
        List<EventoCulturale> eventiCaricati = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while((line = reader.readLine()) != null) {
                String[] split = line.split(",");
                String tipo = split[0];
                String codice = split[1];
                String titolo = split[2];
                LocalDate data = LocalDate.parse(split[3]);
                int postiDisponibili = Integer.parseInt(split[4]);
                String stato = split[5];

                if(tipo.equalsIgnoreCase("Concerto")) {
                    String genere = split[6];
                    int durata = Integer.parseInt(split[7]);
                    Concerto concerto = new Concerto(codice, titolo, data, postiDisponibili, stato, genere, durata);
                    eventiCaricati.add(concerto);
                } else if(tipo.equalsIgnoreCase("Mostra")) {
                    int numeroOpere = Integer.parseInt(split[6]);
                    String curatore = split[7];
                    Mostra mostra = new Mostra(codice, titolo, data, postiDisponibili, stato, numeroOpere, curatore);
                    eventiCaricati.add(mostra);
                }
            }
        }
        return eventiCaricati;
    }
}
