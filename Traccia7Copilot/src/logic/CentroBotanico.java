package logic;

import controller.Pianta;
import controller.PiantaAromatica;
import controller.PiantaOrnamentale;
import exceptions.LimitePianteAttiveException;
import exceptions.PiantaDuplicataException;
import exceptions.ValoreNonCalcolabileException;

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

public class CentroBotanico {
    private String nomeCentro;
    private int numeroMassimoPiante;
    private List<Pianta> piante;

    public CentroBotanico(String nomeCentro, int numeroMassimoPiante) {
        this.nomeCentro = nomeCentro;
        this.numeroMassimoPiante = numeroMassimoPiante;
        this.piante = new ArrayList<>();
    }

    public String getNomeCentro() {
        return nomeCentro;
    }

    public void setNomeCentro(String nomeCentro) {
        this.nomeCentro = nomeCentro;
    }

    public int getNumeroMassimoPiante() {
        return numeroMassimoPiante;
    }

    public void setNumeroMassimoPiante(int numeroMassimoPiante) {
        this.numeroMassimoPiante = numeroMassimoPiante;
    }

    public List<Pianta> getPiante() {
        return piante;
    }

    public void setPiante(List<Pianta> piante) {
        this.piante = piante;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CentroBotanico that = (CentroBotanico) o;
        return numeroMassimoPiante == that.numeroMassimoPiante && Objects.equals(nomeCentro, that.nomeCentro) && Objects.equals(piante, that.piante);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeCentro, numeroMassimoPiante, piante);
    }

    @Override
    public String toString() {
        return "CentroBotanico{" +
                "nomeCentro='" + nomeCentro + '\'' +
                ", numeroMassimoPiante=" + numeroMassimoPiante +
                ", piante=" + piante +
                '}';
    }

    public void aggiungiPianta(Pianta p) {
        for(Pianta pianta : this.getPiante()) {
            if(pianta.getCodicePianta().equals(p.getCodicePianta())) {
                throw new PiantaDuplicataException("La pianta esiste già nel centro botanico");
            }
        }
        this.getPiante().add(p);
        this.getPiante().sort(Comparator.comparing(Pianta::getDataPiantumazione));
    }
    public void avviaCrescita() throws LimitePianteAttiveException {
        int numero = 0;
        for(Pianta p : this.getPiante()) {
            if(p.getStato().equalsIgnoreCase("In crescita")) {
                numero++;
            }
        }

        for(Pianta p : this.getPiante()) {
            if(numero < this.getNumeroMassimoPiante()) {
                if(p.getStato().equalsIgnoreCase("Potata")) {
                    p.setStato("In crescita");
                    numero++;
                }
            } else {
                throw new LimitePianteAttiveException("Raggiunto il limite di piante in crescita possibili");
            }
        }
    }

    public List<Pianta> filtraPiante(Predicate<Pianta> p) {
        return this.getPiante().stream().filter(p).collect(Collectors.toList());
    }


    public void rimuoviPianteVecchie(LocalDate limite) {
        this.getPiante().removeIf(p -> p.getDataPiantumazione().isBefore(limite));
    }

    public double calcolaValoreTotale() {
        return this.getPiante().stream().filter(p -> p.getStato().equalsIgnoreCase("In crescita")).mapToDouble(p -> {
            try {
                return p.calcolaValoreBotanico();
            } catch (ValoreNonCalcolabileException e) {
                System.err.println(e.getMessage());
            }
            return 0;
        }).sum();
    }

    public Pianta cercaPianta(String codice) {
        return this.getPiante().stream().filter(p -> p.getCodicePianta().equals(codice)).findFirst().orElse(null);
    }

    public void curaPianta(int i) {
        this.getPiante().get(i).cura();
    }


    public void rimuoviPianteSecche() {
        this.getPiante().removeIf(p -> p.getStato().equalsIgnoreCase("Secca"));
    }

    public DayOfWeek visualizzaGiornoPiantumazione(Pianta p) {
        return p.getDataPiantumazione().getDayOfWeek();
    }

    public long visualizzaNumeroGiorniTrascorsiPiantumazione(Pianta p) {
        return ChronoUnit.DAYS.between(p.getDataPiantumazione(), LocalDate.now());
    }

    public void salvaSuFileDat(String fileName) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this.getPiante());
        }
    }

    public static List<Pianta> caricaDaFileDat(String fileName) throws IOException, ClassNotFoundException {
        List<Pianta> pianteCaricate = new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            pianteCaricate = (List<Pianta>) ois.readObject();
        }
        return pianteCaricate;
    }

    public void salvaSuFileTesto(String fileName) throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for(Pianta p : this.getPiante()) {
                if(p instanceof PiantaAromatica a) {
                    writer.write("PiantaAromatica" + "," + a.getCodicePianta() + "," + a.getNomeComune() + "," + a.getDataPiantumazione() + "," + a.getaCm() + "," + a.getStato() + "," + a.getProfumoIntensita() + "," + a.isCommestibile());
                } else if(p instanceof PiantaOrnamentale o) {
                    writer.write("PiantaOrnamentale" + "," + o.getCodicePianta() + "," + o.getNomeComune() + "," + o.getDataPiantumazione() + "," + o.getaCm() + "," + o.getStato() + "," + o.getColoreFiori() + "," + o.getNumeroFioritureAnnue());
                }
                writer.newLine();
            }
        }
    }

    public static List<Pianta> caricaDaFileTesto(String fileName) throws IOException {
       List<Pianta> pianteCaricate = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while((line = reader.readLine()) != null) {
                String[] split = line.split(",");
                String tipo = split[0];
                String codice = split[1];
                String nome = split[2];
                LocalDate data = LocalDate.parse(split[3]);
                double aCm = Double.parseDouble(split[4]);
                String stato = split[5];

                if(tipo.equalsIgnoreCase("PiantaAromatica")) {
                    int profumoIntensita = Integer.parseInt(split[6]);
                    boolean commestibile = Boolean.parseBoolean(split[7]);
                    PiantaAromatica aromatica = new PiantaAromatica(codice, nome, data, aCm, stato, profumoIntensita, commestibile);
                    pianteCaricate.add(aromatica);
                } else if(tipo.equalsIgnoreCase("PiantaOrnamentale")) {
                    String colore = split[6];
                    int numeroFioriture = Integer.parseInt(split[7]);
                    PiantaOrnamentale ornamentale = new PiantaOrnamentale(codice, nome, data, aCm, stato, colore, numeroFioriture);
                    pianteCaricate.add(ornamentale);
                }
            }
        }
        return pianteCaricate;
    }
}
