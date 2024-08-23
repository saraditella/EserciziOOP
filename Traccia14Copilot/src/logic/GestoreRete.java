package logic;

import controller.SensoreAmbientale;
import controller.SensoreMeteo;
import controller.SensoreQualitaAria;
import exceptions.AffidabilitaNonCalcolabileException;
import exceptions.LimiteSensoriAttiviException;
import exceptions.SensoreDuplicatoException;

import java.io.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class GestoreRete {
   private String nomeRete;
   private int numeroMassimoAttivi;
   private List<SensoreAmbientale> sensori;

    public GestoreRete(String nomeRete, int numeroMassimoAttivi) {
        this.nomeRete = nomeRete;
        this.numeroMassimoAttivi = numeroMassimoAttivi;
        this.sensori = new ArrayList<>();
    }

    public String getNomeRete() {
        return nomeRete;
    }

    public void setNomeRete(String nomeRete) {
        this.nomeRete = nomeRete;
    }

    public int getNumeroMassimoAttivi() {
        return numeroMassimoAttivi;
    }

    public void setNumeroMassimoAttivi(int numeroMassimoAttivi) {
        this.numeroMassimoAttivi = numeroMassimoAttivi;
    }

    public List<SensoreAmbientale> getSensori() {
        return sensori;
    }

    public void setSensori(List<SensoreAmbientale> sensori) {
        this.sensori = sensori;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GestoreRete that)) return false;
        return numeroMassimoAttivi == that.numeroMassimoAttivi && Objects.equals(nomeRete, that.nomeRete) && Objects.equals(sensori, that.sensori);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeRete, numeroMassimoAttivi, sensori);
    }

    @Override
    public String toString() {
        return "GestoreRete{" +
                "nomeRete='" + nomeRete + '\'' +
                ", numeroMassimoAttivi=" + numeroMassimoAttivi +
                ", sensori=" + sensori +
                '}';
    }

    public void aggiungiSensore(SensoreAmbientale s) {
        for(SensoreAmbientale sensoreAmbientale : this.getSensori()) {
            if(s.getCodiceSensore().equals(sensoreAmbientale.getCodiceSensore())) {
                throw new SensoreDuplicatoException("Il sensore con questo codice esiste già");
            }
        }
        this.getSensori().add(s);
        this.getSensori().sort(Comparator.comparing(SensoreAmbientale::getCodiceSensore));
    }

    public void attivaSensori() {
        int attivi = 0;
        for(SensoreAmbientale s : this.getSensori()) {
            if(s.getStato().equalsIgnoreCase("Attivo")) {
                attivi++;
            }
        }

        for(SensoreAmbientale s : this.getSensori()) {
            if(attivi < this.getNumeroMassimoAttivi()) {
                if(s.getStato().equalsIgnoreCase("In calibrazione")) {
                    s.setStato("Attivo");
                    attivi++;
                } else {
                    throw new LimiteSensoriAttiviException("Superato il limite di sensori attivi");
                }
            }
        }
    }

    public List<SensoreAmbientale> filtraSensori(Predicate<SensoreAmbientale> p) {
        return this.getSensori().stream().filter(p).collect(Collectors.toList());
    }

    public void rimuoviSensoriVecchi(LocalDate limite) {
        this.getSensori().removeIf(s -> s.getDataUltimaCalibrazione().isBefore(limite));
    }

    public double calcolaAffidabilitaTotale() {
        return this.getSensori().stream().filter(s -> s.getStato().equalsIgnoreCase("Attivo")).mapToDouble(s -> {
            try {
                return s.calcolaAffidabilita();
            } catch (AffidabilitaNonCalcolabileException e) {
                System.err.println(e.getMessage());
            }
            return 0;
        }).sum();
    }

    public SensoreAmbientale cercaSensore(String codice) {
        return this.getSensori().stream().filter(s -> s.getCodiceSensore().equals(codice)).findFirst().orElse(null);
    }

    public DayOfWeek MostraGiornoCalibrazione(SensoreAmbientale s) {
        return s.getDataUltimaCalibrazione().getDayOfWeek();
    }

    public long MostrGiorniCalibrazione(SensoreAmbientale s) {
        return ChronoUnit.DAYS.between(s.getDataUltimaCalibrazione(), LocalDate.now());
    }

    public void salvaSuSerializzato(String fileName) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this.getSensori());
        }
    }

    public static List<SensoreAmbientale> CaricaDaSerializzato(String fileName) throws IOException, ClassNotFoundException {
        List<SensoreAmbientale> lista = new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            lista = (List<SensoreAmbientale>) ois.readObject();
        }

        return lista;
    }

    public void salvaSuTesto(String fileName) throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for(SensoreAmbientale s : this.getSensori()) {
                if(s instanceof SensoreMeteo m) {
                    writer.write("SensoreMeteo" + "," + m.getCodiceSensore() + "," + m.getUbicazione() + "," + m.getDataUltimaCalibrazione() + "," + m.getStato() + "," + m.getNumeroLettureValide());
                } else if(s instanceof SensoreQualitaAria q) {
                    writer.write("SensoreQualitaAria" + "," + q.getCodiceSensore() + "," + q.getUbicazione() + "," + q.getDataUltimaCalibrazione() + "," + q.getStato() + "," + q.getNumeroParametriMonitorati());
                }
                writer.newLine();
            }
        }
    }

    public static List<SensoreAmbientale> CaricaDaTesto(String fileName) throws IOException {
        List<SensoreAmbientale> lista = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] split = line.split(",");
                String tipo = split[0];
                String codice = split[1];
                String ubicazione = split[2];
                LocalDate data = LocalDate.parse(split[3]);
                String stato = split[4];
                if(tipo.equalsIgnoreCase("SensoreMeteo")) {
                    int numeroLetture = Integer.parseInt(split[5]);
                    SensoreMeteo m = new SensoreMeteo(codice, ubicazione, data, stato, numeroLetture);
                    lista.add(m);
                } else if(tipo.equalsIgnoreCase("SensoreQualitaAria")) {
                    int numeroParametri = Integer.parseInt(split[5]);
                    SensoreQualitaAria q = new SensoreQualitaAria(codice, ubicazione, data, stato, numeroParametri);
                    lista.add(q);
                }
            }
        }

        return lista;
    }
}
