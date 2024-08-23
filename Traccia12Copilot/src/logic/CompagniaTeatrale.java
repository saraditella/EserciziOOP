package logic;

import controller.Commedia;
import controller.Spettacolo;
import controller.Tragedia;
import exceptions.GradimentoNonCalcolabileException;
import exceptions.LimiteSpettacoliAttiviException;
import exceptions.SpettacoloDuplicatoException;
import org.xml.sax.SAXParseException;

import java.io.*;
import java.sql.Statement;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class CompagniaTeatrale {
    private String nomeCompagnia;
    private int numeroMassimoSpettacoli;
    private List<Spettacolo> spettacoli;

    public CompagniaTeatrale(String nomeCompagnia, int numeroMassimoSpettacoli) {
        this.nomeCompagnia = nomeCompagnia;
        this.numeroMassimoSpettacoli = numeroMassimoSpettacoli;
        this.spettacoli = new ArrayList<>();
    }

    public String getNomeCompagnia() {
        return nomeCompagnia;
    }

    public void setNomeCompagnia(String nomeCompagnia) {
        this.nomeCompagnia = nomeCompagnia;
    }

    public int getNumeroMassimoSpettacoli() {
        return numeroMassimoSpettacoli;
    }

    public void setNumeroMassimoSpettacoli(int numeroMassimoSpettacoli) {
        this.numeroMassimoSpettacoli = numeroMassimoSpettacoli;
    }

    public List<Spettacolo> getSpettacoli() {
        return spettacoli;
    }

    public void setSpettacoli(List<Spettacolo> spettacoli) {
        this.spettacoli = spettacoli;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CompagniaTeatrale that)) return false;
        return numeroMassimoSpettacoli == that.numeroMassimoSpettacoli && Objects.equals(nomeCompagnia, that.nomeCompagnia) && Objects.equals(spettacoli, that.spettacoli);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeCompagnia, numeroMassimoSpettacoli, spettacoli);
    }

    @Override
    public String toString() {
        return "CompagniaTeatrale{" +
                "nomeCompagnia='" + nomeCompagnia + '\'' +
                ", numeroMassimoSpettacoli=" + numeroMassimoSpettacoli +
                ", spettacoli=" + spettacoli +
                '}';
    }

    public void aggiungiSpettacolo(Spettacolo s) {
        for(Spettacolo spettacolo : this.getSpettacoli()) {
            if(s.getCodiceSpettacolo().equals(spettacolo.getCodiceSpettacolo())){
                throw new SpettacoloDuplicatoException("Spettacolo già esistente");
            }
        }
        this.getSpettacoli().add(s);
        this.getSpettacoli().sort(Comparator.comparing(Spettacolo::getTitolo));
    }

    public void avviaTournee() throws LimiteSpettacoliAttiviException {
        int numero = 0;
        for(Spettacolo s : this.getSpettacoli()) {
            if(s.getStato().equalsIgnoreCase("Im tournée")) {
                numero++;
            }
        }

        for(Spettacolo s : this.getSpettacoli()) {
            if(numero < this.getNumeroMassimoSpettacoli()) {
                if(s.getStato().equalsIgnoreCase("Programmato")) {
                    s.setStato("In tournée");
                    numero++;
                }
            } else {
                throw new LimiteSpettacoliAttiviException("Superato limite spettacoli attivi");
                }
            }
        }

    public List<Spettacolo> filtraSpettacoli(Predicate<Spettacolo> p) {
        return this.getSpettacoli().stream().filter(p).collect(Collectors.toList());
    }

    public void rimuoviSpettacoliVecchi(LocalDate limite) {
        this.getSpettacoli().removeIf(s -> s.getDataRapresentazione().isBefore(limite));
    }

    public double calcolaGradimentoTotale() {
        return this.getSpettacoli().stream().filter(s -> s.getStato().equalsIgnoreCase("Attivo")).mapToDouble(s -> {
            try {
                return s.calcolaGradimento();
            } catch (GradimentoNonCalcolabileException e) {
                System.err.println(e.getMessage());
            }
            return 0;
        }).sum();
    }

    public Spettacolo cercaSpettacolo(String codice) {
        return this.getSpettacoli().stream().filter(s -> s.getCodiceSpettacolo().equals(codice)).findFirst().orElse(null);
    }

    public void provaSpettacolo(int i) {
        this.getSpettacoli().get(i).prova();
    }

    public DayOfWeek visualizzaGiornoRappresentazione(Spettacolo s) {
        return s.getDataRapresentazione().getDayOfWeek();
    }

    public long visualizzaGiorniTraInizioEOggi(Spettacolo s) {
        return ChronoUnit.DAYS.between(s.getDataRapresentazione(), LocalDate.now());
    }

    public void salvaSuFileSerializzato(String fileName) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this.getSpettacoli());
        }
    }

    public static List<Spettacolo> caricaDaFileSerializzato(String fileName) throws IOException, ClassNotFoundException {
        List<Spettacolo> spettacoli = new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            spettacoli = (List<Spettacolo>) ois.readObject();
        }
        return spettacoli;
    }

    public void salvaSuFileTesto(String fileName) throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for(Spettacolo s : this.getSpettacoli()) {
                if(s instanceof Commedia c) {
                    writer.write("Commedia" + "," + c.getCodiceSpettacolo() + "," + c.getTitolo() + "," + c.getDataRapresentazione() + "," + c.getDurataMinuti() + "," + c.getStato() + c.getNumeroAtti() + c.getGenereComico());
                } else if(s instanceof Tragedia t) {
                    writer.write("Tragedia" + "," + t.getCodiceSpettacolo() + "," + t.getTitolo() + "," + t.getDataRapresentazione() + "," + t.getDurataMinuti() + "," + t.getStato() + t.getNumeroMortiInScena() + t.isAutoreClassico());
                }
                writer.newLine();
            }
        }
    }

    public static List<Spettacolo> caricaDaFileTesto(String fileName) throws IOException {
        List<Spettacolo>list = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while((line = reader.readLine()) != null) {
                String[] split = line.split(",");
                String tipo = split[0];
                String codice = split[1];
                String titolo = split[2];
                LocalDate data = LocalDate.parse(split[3]);
                int durata = Integer.parseInt(split[4]);
                String stato = split[5];
                if(tipo.equalsIgnoreCase("Commedia")) {
                    int numeroAtti = Integer.parseInt(split[6]);
                    String genere = split[7];
                    Commedia c = new Commedia(codice, titolo, data, durata, stato, numeroAtti, genere);
                    list.add(c);
                }
                else if(tipo.equalsIgnoreCase("Tragedia")) {
                    int numeroMorti = Integer.parseInt(split[6]);
                    boolean autore = Boolean.parseBoolean(split[7]);
                    Tragedia t = new Tragedia(codice, titolo, data, durata, stato, numeroMorti, autore);
                    list.add(t);
                }
            }
        }
        return list;
    }

}
