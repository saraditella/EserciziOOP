package logic;

import controller.SalaConferenze;
import controller.SalaEventi;
import controller.SalaRiunioni;
import exceptions.EfficienzaNonCalcolabileException;
import exceptions.SalaDuplicataException;

import java.io.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class GestoreSale {
    private String nomeAzienda;
    private int numeroMassimoDisponibili;
    private List<SalaConferenze> sale;

    public GestoreSale(String nomeAzienda, int numeroMassimoDisponibili) {
        this.nomeAzienda = nomeAzienda;
        this.numeroMassimoDisponibili = numeroMassimoDisponibili;
        this.sale = new ArrayList<>();
    }

    public String getNomeAzienda() {
        return nomeAzienda;
    }

    public void setNomeAzienda(String nomeAzienda) {
        this.nomeAzienda = nomeAzienda;
    }

    public int getNumeroMassimoDisponibili() {
        return numeroMassimoDisponibili;
    }

    public void setNumeroMassimoDisponibili(int numeroMassimoDisponibili) {
        this.numeroMassimoDisponibili = numeroMassimoDisponibili;
    }

    public List<SalaConferenze> getSale() {
        return sale;
    }

    public void setSale(List<SalaConferenze> sale) {
        this.sale = sale;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GestoreSale that)) return false;
        return numeroMassimoDisponibili == that.numeroMassimoDisponibili && Objects.equals(nomeAzienda, that.nomeAzienda) && Objects.equals(sale, that.sale);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeAzienda, numeroMassimoDisponibili, sale);
    }

    @Override
    public String toString() {
        return "GestoreSale{" +
                "nomeAzienda='" + nomeAzienda + '\'' +
                ", numeroMassimoDisponibili=" + numeroMassimoDisponibili +
                ", sale=" + sale +
                '}';
    }

    public void aggiungiSala(SalaConferenze s) {
        for(SalaConferenze salaConferenze : this.getSale()) {
            if(salaConferenze.getCodiceSala().equals(s.getCodiceSala())) {
                throw new SalaDuplicataException("La sala con questo codice esiste già");
            }
        }
        this.getSale().add(s);
        this.getSale().sort(Comparator.comparing(SalaConferenze::getCodiceSala));
    }

    public void attivaSale() {
        this.getSale().stream().filter(s -> s.getStato().equalsIgnoreCase("Disponibile")).forEach(s -> s.setStato("Prenotata"));
    }

    public List<SalaConferenze> filtraSale(Predicate<SalaConferenze> p) {
        return this.getSale().stream().filter(p).collect(Collectors.toList());
    }

    public void rimuoviSaleVecchie(LocalDate limite) {
        this.getSale().removeIf(s -> s.getDataUltimoUtilizzo().isBefore(limite));
    }

    public double calcolaEfficienzaTotale() {
        return this.getSale().stream().filter(s -> s.getStato().equalsIgnoreCase("Disponibile")).mapToDouble(s -> {
            try {
                return s.calcolaEfficienza();
            } catch (EfficienzaNonCalcolabileException e) {
                System.err.println(e.getMessage());
            }
            return 0;
        }).sum();
    }

    public SalaConferenze cercaSala(String codice) {
        return this.getSale().stream().filter(s -> s.getCodiceSala().equals(codice)).findFirst().orElse(null);
    }

    public DayOfWeek visualizzaDataUtilizzo(SalaConferenze s) {
        return s.getDataUltimoUtilizzo().getDayOfWeek();
    }

    public long visualizzaGiorniDaUltimoUtilizzo(SalaConferenze s) {
        return ChronoUnit.DAYS.between(s.getDataUltimoUtilizzo(), LocalDate.now());
    }

    public void salvaSuFileSerializzato(String fileName) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this.getSale());
        }
    }

    public static List<SalaConferenze> caricaDaFileSerializzato(String fileName) throws IOException, ClassNotFoundException {
        List<SalaConferenze> lista = new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            lista = (List<SalaConferenze>) ois.readObject();
        }
        return lista;
    }

    public void salvaSuFileTesto(String fileName) throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (SalaConferenze s : this.getSale()) {
                if (s instanceof SalaRiunioni r) {
                    writer.write("SalaRiunioni" + "," + r.getCodiceSala() + "," + r.getEdificio() + "," + r.getDataUltimoUtilizzo() + "," + r.getStato() + r.getNumeroSedute());
                } else if(s instanceof SalaEventi e) {
                    writer.write("SalaEventi" + "," + e.getCodiceSala() + "," + e.getEdificio() + "," + e.getDataUltimoUtilizzo() + "," + e.getStato() + e.getCapienzaMassima());
                }
                writer.newLine();
            }
        }
    }

    public static List<SalaConferenze> caricaDaFileTesto(String fileName) throws IOException {
        List<SalaConferenze> list = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] split = line.split(",");
                String tipo = split[0];
                String codice = split[1];
                String edificio = split[2];
                LocalDate data = LocalDate.parse(split[3]);
                String stato = split[4];
                if(tipo.equalsIgnoreCase("SalaRiunioni")) {
                    int numeroSedute = Integer.parseInt(split[5]);
                    SalaRiunioni r = new SalaRiunioni(codice, edificio, data, stato, numeroSedute);
                    list.add(r);
                } else if(tipo.equalsIgnoreCase("SalaEventi")) {
                    int capienzaMassima = Integer.parseInt(split[5]);
                    SalaEventi e = new SalaEventi(codice, edificio, data, stato, capienzaMassima);
                    list.add(e);
                } else {
                    throw new RuntimeException("Tipo non valido");
                }
            }
        }
        return list;
    }
 }
