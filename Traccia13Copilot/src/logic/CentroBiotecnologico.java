package logic;

import controller.ColoniaAmbientale;
import controller.ColoniaBio;
import controller.ColoniaIndustriale;
import exceptions.ColoniaDuplicataException;
import exceptions.ImpattoNonCalcolabileException;
import exceptions.LimiteColonieAttiveException;

import java.io.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class CentroBiotecnologico {
    private String nomeCentro;
    private int numeroMassimoColonie;
    private List<ColoniaBio> colonie;

    public CentroBiotecnologico(String nomeCentro, int numeroMassimoColonie) {
        this.nomeCentro = nomeCentro;
        this.numeroMassimoColonie = numeroMassimoColonie;
        this.colonie = new ArrayList<>();
    }

    public String getNomeCentro() {
        return nomeCentro;
    }

    public void setNomeCentro(String nomeCentro) {
        this.nomeCentro = nomeCentro;
    }

    public int getNumeroMassimoColonie() {
        return numeroMassimoColonie;
    }

    public void setNumeroMassimoColonie(int numeroMassimoColonie) {
        this.numeroMassimoColonie = numeroMassimoColonie;
    }

    public List<ColoniaBio> getColonie() {
        return colonie;
    }

    public void setColonie(List<ColoniaBio> colonie) {
        this.colonie = colonie;
    }

    public void aggiungiColonia(ColoniaBio c) {
        for(ColoniaBio coloniaBio : this.getColonie()) {
            if(coloniaBio.getCodiceColonia().equals(c.getCodiceColonia())) {
                throw new ColoniaDuplicataException("La colonia con questo codice esiste già");
            }
        }
        this.getColonie().add(c);
        this.getColonie().sort(Comparator.comparing(ColoniaBio::getCodiceColonia));

    }

    public void avviaSviluppo() throws LimiteColonieAttiveException {
        int numero = 0;
        for(ColoniaBio c : this.getColonie()) {
            if(c.getStato().equalsIgnoreCase("In sviluppo")) {
                numero++;
            }
        }

        for(ColoniaBio c : this.getColonie()) {
            if(numero < this.getNumeroMassimoColonie()) {
                if(c.getStato().equalsIgnoreCase("Attiva")) {
                    c.setStato("In sviluppo");
                    numero++;
                }
            } else {
                throw new LimiteColonieAttiveException("Superato il limite di colonie attive possibili");
            }
        }
    }

    public List<ColoniaBio> filtraColonie(Predicate<ColoniaBio> p) {
        return this.getColonie().stream().filter(p).collect(Collectors.toList());
    }

    public void rimuoviColonieVecchie(LocalDate limite) {
        this.getColonie().removeIf(c -> c.getDataInoculo().isBefore(limite));
    }

    public double calcolaImpattoTotale() {
        return this.getColonie().stream().filter(c -> c.getStato().equalsIgnoreCase("Attiva")).mapToDouble(c -> {
            try {
                return c.calcolaImpatto();
            } catch (ImpattoNonCalcolabileException e) {
                throw new RuntimeException(e);
            }
        }).sum();
    }

    public ColoniaBio cercaColonia(String codice) {
        return this.getColonie().stream().filter(c -> c.getCodiceColonia().equalsIgnoreCase(codice)).findFirst().orElse(null);

    }


    public DayOfWeek visualizzaGiornoInoculo(ColoniaBio c) {
        return c.getDataInoculo().getDayOfWeek();
    }

    public long visualizzarangeGiorni(ColoniaBio c) {
        return ChronoUnit.DAYS.between(c.getDataInoculo(), LocalDate.now());
    }

    public void salvaSuFileSerializzato(String fileName) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this.getColonie());
        }
    }

    public static List<ColoniaBio> caricaDaFileSerializzato(String fileName) throws IOException, ClassNotFoundException {
        List<ColoniaBio> colonia = new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            colonia = (List<ColoniaBio>) ois.readObject();
        }
       return colonia;
    }

    public void salvaSuFileTesto(String fileName) throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for(ColoniaBio c : this.getColonie()) {
                if(c instanceof ColoniaAmbientale a) {
                    writer.write("ColoniaAmbientale" + "," + a.getCodiceColonia() + "," + c.getNome() + "," +a.getDurataCrescitaOre() + "," + a.getStato() + "," + a.getCapacitaDepurativa() + "," + a.getTipoAmbiente());
                } else if(c instanceof ColoniaIndustriale i) {
                    writer.write("ColoniaAmbientale" + "," + i.getCodiceColonia() + "," + i.getNome() + "," + i.getDurataCrescitaOre() + "," + i.getStato() + "," + i.getEfficienzaProduzione() + "," + i.isUsoBioreattore());
                }
                writer.newLine();
            }
        }
    }

    public static List<ColoniaBio> caricaFileTitolo(String fileName) throws IOException {
        List<ColoniaBio> colonie = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] split = line.split(",");
                String tipo = split[0];
                String codiceColonia = split[1];
                String nome = split[2];
                LocalDate data = LocalDate.parse(split[3]);
                int durata = Integer.parseInt(split[4]);
                String stato = split[5];
                 if(tipo.equalsIgnoreCase("ColoniaAmbientale")) {
                     int capacita = Integer.parseInt(split[6]);
                     String tipoAmbiente = split[7];
                     ColoniaAmbientale c = new ColoniaAmbientale(codiceColonia, nome, data, durata, stato, capacita, tipoAmbiente);
                     colonie.add(c);
                 } else if(tipo.equalsIgnoreCase("ColoniaIndustriale")) {
                     int efficienza = Integer.parseInt(split[6]);
                     Boolean usoBioreattore = Boolean.parseBoolean(split[7]);
                     ColoniaIndustriale i = new ColoniaIndustriale(codiceColonia, nome, data, durata, stato, efficienza, usoBioreattore);
                     colonie.add(i);
                 }
            }
        }
        return colonie;
    }
}

