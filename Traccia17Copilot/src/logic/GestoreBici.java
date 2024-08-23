package logic;

import controller.BiciElettrica;
import controller.BiciMeccanica;
import controller.BiciclettaCondivisa;
import exceptions.AffidabilitaNonCalcolabileException;
import exceptions.BiciDuplicataException;
import exceptions.LimiteBiciAttiveException;

import java.io.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class GestoreBici {
    private String nomeServizio;
    private int numeroMassimoDisponibili;
    private List<BiciclettaCondivisa> bici;

    public GestoreBici(String nomeServizio, int numeroMassimoDisponibili) {
        this.nomeServizio = nomeServizio;
        this.numeroMassimoDisponibili = numeroMassimoDisponibili;
        this.bici = new ArrayList<>();
    }

    public String getNomeServizio() {
        return nomeServizio;
    }

    public void setNomeServizio(String nomeServizio) {
        this.nomeServizio = nomeServizio;
    }

    public int getNumeroMassimoDisponibili() {
        return numeroMassimoDisponibili;
    }

    public void setNumeroMassimoDisponibili(int numeroMassimoDisponibili) {
        this.numeroMassimoDisponibili = numeroMassimoDisponibili;
    }

    public List<BiciclettaCondivisa> getBici() {
        return bici;
    }

    public void setBici(List<BiciclettaCondivisa> bici) {
        this.bici = bici;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GestoreBici that)) return false;
        return numeroMassimoDisponibili == that.numeroMassimoDisponibili && Objects.equals(nomeServizio, that.nomeServizio) && Objects.equals(bici, that.bici);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeServizio, numeroMassimoDisponibili, bici);
    }

    @Override
    public String toString() {
        return "GestoreBici{" +
                "nomeServizio='" + nomeServizio + '\'' +
                ", numeroMassimoDisponibili=" + numeroMassimoDisponibili +
                ", bici=" + bici +
                '}';
    }

    public void aggiungiBici(BiciclettaCondivisa b) {
        for(BiciclettaCondivisa biciclettaCondivisa : this.getBici()) {
            if(biciclettaCondivisa.getCodiceBici().equals(b.getCodiceBici())) {
                throw new BiciDuplicataException("La bici con questo codice esiste già");
            }
            this.getBici().add(b);
            this.getBici().sort(Comparator.comparing(BiciclettaCondivisa::getCodiceBici));
        }
    }

    public void attivaBici() throws LimiteBiciAttiveException {
        int numero = 0;
        for(BiciclettaCondivisa b : this.getBici()) {
            if(b.getStato().equalsIgnoreCase("In uso")) {
                numero++;
            }
        }
        for(BiciclettaCondivisa b : this.getBici()) {
            if(b.getStato().equalsIgnoreCase("Disponibile")) {
                if(numero < this.getNumeroMassimoDisponibili()) {
                    b.setStato("In uso");
                    numero++;
                } else {
                    throw new LimiteBiciAttiveException("Superato il limite di bici in uso");
                }
            }
        }
    }

    public List<BiciclettaCondivisa> filtraBici(Predicate<BiciclettaCondivisa> p) {
        return this.getBici().stream().filter(p).collect(Collectors.toList());
    }

    public void rimuoviBiciVecchie(LocalDate limite) {
        this.getBici().removeIf(b -> b.getDataUltimaManutenzione().isBefore(limite));
    }

    public double calcolaAffidabilitaTotale() {
        return this.getBici().stream().filter(b -> b.getStato().equalsIgnoreCase("In uso")). mapToDouble(b -> {
            try {
                return b.calcolaAffidabilita();
            } catch (AffidabilitaNonCalcolabileException e) {
                System.err.println(e.getMessage());
            }
            return 0;
        }).sum();
    }

    public BiciclettaCondivisa cercaBici(String codice) {
        return this.getBici().stream().filter(b -> b.getCodiceBici().equals(codice)).findFirst().orElse(null);
    }

    public DayOfWeek visualizzaGiornoUtilizzo(BiciclettaCondivisa b) {
        return b.getDataUltimaManutenzione().getDayOfWeek();
    }

    public long visualizzaGiorniDaUtilizzo(BiciclettaCondivisa b) {
        return ChronoUnit.DAYS.between(b.getDataUltimaManutenzione(), LocalDate.now());
    }

    public void salvaSuFileSerializzato(String fileName) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this.getBici());
        }
    }

    public static List<BiciclettaCondivisa> caricaDaFileSerializzato(String fileName) throws IOException, ClassNotFoundException {
        List<BiciclettaCondivisa> lista = new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            lista = (List<BiciclettaCondivisa>) ois.readObject();
        }
        return lista;
    }


    public void salvaSuFileTesto(String fileName) throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for(BiciclettaCondivisa b : this.getBici()) {
                if(b instanceof BiciMeccanica m) {
                    writer.write("BiciMeccanica" + "," + m.getCodiceBici() + "," + m.getStazioneCorrente() + "," + m.getDataUltimaManutenzione() + "," + m.getStato() + "," + m.getChilometriPercorsi());
                } else if (b instanceof BiciElettrica el) {
                    writer.write("BiciElettrica" + "," + el.getCodiceBici() + "," + el.getStazioneCorrente() + "," + el.getDataUltimaManutenzione() + "," + el.getStato() + "," + el.getLivelloBatteria());
                }
                writer.newLine();
            }
        }
    }

    public static List<BiciclettaCondivisa> caricaDaFileTesto(String fileName) throws IOException {
        List<BiciclettaCondivisa> lista = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] split = line.split(",");
                String tipo = split[0];
                String codiceBici = split[1];
                String stazione = split[2];
                LocalDate data = LocalDate.parse(split[3]);
                String stato = split[4];
                if(tipo.equalsIgnoreCase("BiciMeccanica")) {
                    int chilometri = Integer.parseInt(split[5]);
                    BiciMeccanica m = new BiciMeccanica(codiceBici, stazione, data, stato, chilometri);
                    lista.add(m);
                } else if( tipo.equalsIgnoreCase("BiciElettrica")) {
                    int livelloBatteria = Integer.parseInt(split[5]);
                    BiciElettrica el = new BiciElettrica(codiceBici, stazione, data, stato, livelloBatteria);
                    lista.add(el);
                }
            }
        }
        return lista;
    }
 }
