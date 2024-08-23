package logic;

import controller.Autobus;
import controller.MezzoUrbano;
import controller.Tram;
import exceptions.EfficienzaNonCalcolabileException;
import exceptions.LimiteMezziAttivi;
import exceptions.MezzoDuplicatoException;

import java.io.*;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class GestoreTrasporti {
    private String nomeCompagnia;
    private int numeroMassimoMezzi;
    private List<MezzoUrbano> mezzi;

    public GestoreTrasporti(String nomeCompagnia, int numeroMassimoMezzi) {
        this.nomeCompagnia = nomeCompagnia;
        this.numeroMassimoMezzi = numeroMassimoMezzi;
        this.mezzi = new ArrayList<>();
    }

    public String getNomeCompagnia() {
        return nomeCompagnia;
    }

    public void setNomeCompagnia(String nomeCompagnia) {
        this.nomeCompagnia = nomeCompagnia;
    }

    public int getNumeroMassimoMezzi() {
        return numeroMassimoMezzi;
    }

    public void setNumeroMassimoMezzi(int numeroMassimoMezzi) {
        this.numeroMassimoMezzi = numeroMassimoMezzi;
    }

    public List<MezzoUrbano> getMezzi() {
        return mezzi;
    }

    public void setMezzi(List<MezzoUrbano> mezzi) {
        this.mezzi = mezzi;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GestoreTrasporti that = (GestoreTrasporti) o;
        return numeroMassimoMezzi == that.numeroMassimoMezzi && Objects.equals(nomeCompagnia, that.nomeCompagnia) && Objects.equals(mezzi, that.mezzi);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeCompagnia, numeroMassimoMezzi, mezzi);
    }

    @Override
    public String toString() {
        return "GestoreTrasporti{" +
                "nomeCompagnia='" + nomeCompagnia + '\'' +
                ", numeroMassimoMezzi=" + numeroMassimoMezzi +
                ", mezzi=" + mezzi +
                '}';
    }

    public void aggiungiMezzo(MezzoUrbano m) {
        for(MezzoUrbano mezzo : this.getMezzi()) {
            if(mezzo.getCodiceMezzo() == m.getCodiceMezzo()) {
                throw new MezzoDuplicatoException("Il mezzo con il codice " + mezzo.getCodiceMezzo() + " è già presente in " + this.getNomeCompagnia() + ".");
            }
        }
        this.getMezzi().add(m);
        this.getMezzi().sort(MezzoUrbano::compareTo);
    }

    public void aggiungiMezzoComparing(MezzoUrbano m) {
        for(MezzoUrbano mezzo : this.getMezzi()) {
            if(mezzo.getCodiceMezzo() == m.getCodiceMezzo()) {
                throw new MezzoDuplicatoException("Il mezzo con il codice " + mezzo.getCodiceMezzo() + " è già presente in " + this.getNomeCompagnia() + ".");
            }
        }
        this.getMezzi().add(m);
        this.getMezzi().sort(Comparator.comparingInt(MezzoUrbano::getCodiceMezzo));
    }

    public void attivaMezzi() throws LimiteMezziAttivi {
        int numeroMezziInServizio = 0;
        for(MezzoUrbano mezzo : this.getMezzi()) {
            if(mezzo.getStato().equalsIgnoreCase("In servizio")){}
            numeroMezziInServizio++;
        }

        for(MezzoUrbano mezzo : this.getMezzi()) {
            if(numeroMezziInServizio < this.getNumeroMassimoMezzi()) {
                if (mezzo.getStato().equalsIgnoreCase("In manutenzione")) {
                    mezzo.setStato("In servizio");
                    numeroMezziInServizio++;
                }
            } else {
                throw new LimiteMezziAttivi("Superato il limite di mezzi attivi per il gestore:  " + this.getNomeCompagnia() + ".");
            }
        }
    }

    public List<MezzoUrbano> filtraMezzi(Predicate<MezzoUrbano> predicate) {
        List<MezzoUrbano> listaFiltrata = this.getMezzi().stream().filter(predicate).collect(Collectors.toList());
        listaFiltrata.sort(Comparator.comparingInt(MezzoUrbano::getLinea));
        return listaFiltrata;
    }

    public void rimuoviMezziVecchi(LocalDate limite) {
        this.getMezzi().removeIf(m->m.getDataUltimaRevisione().isBefore(limite));
    }

    public double calcolaEfficienzaTotale() {
        return this.getMezzi()
                .stream()
                .filter(m -> m.getStato().equalsIgnoreCase("In servizio"))
                .mapToDouble(m -> {
                    try {
                        return m.calcolaEfficienza();
                    } catch (EfficienzaNonCalcolabileException e) {
                        System.err.println(e.getMessage());
                    }
                    return 0;
                })
                .sum();
    }

    public MezzoUrbano cercaMezzo(int codice) {
        return this.getMezzi().stream().filter(m->m.getCodiceMezzo() == codice).findFirst().orElse(null);
    }

    public void salvaSuFileDat(String filename) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this.getMezzi());
        }
    }

    public static List<MezzoUrbano> caricaDaFileDat(String fileName) throws IOException, ClassNotFoundException {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            List<MezzoUrbano> mezziCaricati = (List<MezzoUrbano>) ois.readObject();
            return mezziCaricati;
        }
    }

    public void salvaSuFileTesto(String fileName) throws IOException {
        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileName))) {
            for(MezzoUrbano mezzo : this.getMezzi()) {
                if(mezzo instanceof Autobus) {
                    Autobus autobus = (Autobus) mezzo;
                    bufferedWriter.write("Autobus" + "," + autobus.getCodiceMezzo() + "," + autobus.getLinea() + "," + autobus.getDataUltimaRevisione() + "," + autobus.getStato() + "," + autobus.getNumeroPosti() + "\n");
                } else if(mezzo instanceof Tram) {
                    Tram tram = (Tram) mezzo;
                    bufferedWriter.write("Tram" + "," + tram.getCodiceMezzo() + "," + tram.getLinea() + "," + tram.getDataUltimaRevisione() + "," + tram.getStato() + "," + tram.getNumeroCarrozze() + "\n");
                }
            }
        }
    }

    public static List<MezzoUrbano> caricaDaFileTesto(String fileName) throws IOException {
        List<MezzoUrbano> mezziCaricati = new ArrayList<>();
        try(BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName))) {
            String line;

            while((line = bufferedReader.readLine()) != null) {
                String[] split = line.split(",");
                String tipo = split[0];
                int codiceMezzo = Integer.parseInt(split[1]);
                int linea = Integer.parseInt(split[2]);
                LocalDate data = LocalDate.parse(split[3]);
                String stato = split[4];
                if(tipo.equalsIgnoreCase("Autobus")) {
                    int numeroPosti = Integer.parseInt(split[5]);
                    Autobus autobus = new Autobus(codiceMezzo, linea, data, stato, numeroPosti);
                    mezziCaricati.add(autobus);
                } else if(tipo.equalsIgnoreCase("Tram")) {
                    int numeroCarrozze = Integer.parseInt(split[5]);
                    Tram tram = new Tram(codiceMezzo, linea, data, stato, numeroCarrozze);
                    mezziCaricati.add(tram);
                }
            }
        }
        return mezziCaricati;
    }
}
