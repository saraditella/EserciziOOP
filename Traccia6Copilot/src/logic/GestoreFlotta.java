package logic;

import controller.CacciatorPediniere;
import controller.Portaerei;
import controller.UnitaNavale;
import exceptions.LimiteUnitaAttivaException;
import exceptions.PotenzaNonCalcolabileException;
import exceptions.UnitaDuplicataException;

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

public class GestoreFlotta {
    private String comando;
    private int numeroMassimoUnita;
    private List<UnitaNavale> flotta;

    public GestoreFlotta(String comando, int numeroMassimoUnita) {
        this.comando = comando;
        this.numeroMassimoUnita = numeroMassimoUnita;
        this.flotta = new ArrayList<>();
    }

    public String getComando() {
        return comando;
    }

    public void setComando(String comando) {
        this.comando = comando;
    }

    public int getNumeroMassimoUnita() {
        return numeroMassimoUnita;
    }

    public void setNumeroMassimoUnita(int numeroMassimoUnita) {
        this.numeroMassimoUnita = numeroMassimoUnita;
    }

    public List<UnitaNavale> getFlotta() {
        return flotta;
    }

    public void setFlotta(List<UnitaNavale> flotta) {
        this.flotta = flotta;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GestoreFlotta that = (GestoreFlotta) o;
        return numeroMassimoUnita == that.numeroMassimoUnita && Objects.equals(comando, that.comando) && Objects.equals(flotta, that.flotta);
    }

    @Override
    public int hashCode() {
        return Objects.hash(comando, numeroMassimoUnita, flotta);
    }

    @Override
    public String toString() {
        return "GestoreFlotta{" +
                "comando='" + comando + '\'' +
                ", numeroMassimoUnita=" + numeroMassimoUnita +
                ", flotta=" + flotta +
                '}';
    }

    public void aggiungiUnita(UnitaNavale u) {
        for(UnitaNavale unitaNavale : this.getFlotta()) {
            if(unitaNavale.getDataVaro().equals(u.getCodiceUnita())) {
                throw new UnitaDuplicataException("L'unità esiste già nella flotta");
            }
        }
        this.getFlotta().add(u);
        this.getFlotta().sort(Comparator.comparing(UnitaNavale::getDataVaro));
    }

    public void attivaUnita() {
        int numero = 0;
        for(UnitaNavale unitaNavale : this.getFlotta()) {
            if(unitaNavale.getStato().equalsIgnoreCase("Operativa")) {
                numero++;
            }
        }

        for(UnitaNavale unitaNavale : this.getFlotta()) {
            if(numero < this.getNumeroMassimoUnita()) {
                if(unitaNavale.getStato().equalsIgnoreCase("In manutenzione")) {
                    unitaNavale.setStato("Operativa");
                }
            } else {
                throw new LimiteUnitaAttivaException("Raggiunto il limite di navi operative possibili");
            }
        }
    }

    public List<UnitaNavale> filtraUnita(Predicate<UnitaNavale> p) {
        return this.getFlotta().stream().filter(p).collect(Collectors.toList());
    }

    public void rimuoviUnitàVecchie(LocalDate limite) {
        this.getFlotta().removeIf(f -> f.getDataVaro().isBefore(limite));
    }

    public void rimuoviUnitaRitirate() {
        this.getFlotta().removeIf(f -> f.getStato().equalsIgnoreCase("Ritirata"));
    }

    public DayOfWeek visualizzaGiornoDelVaro(UnitaNavale u) {
        return u.getDataVaro().getDayOfWeek();
    }

    public long visualizzaGiorniTrascorsiDalVaro(UnitaNavale u) {
        return ChronoUnit.DAYS.between(u.getDataVaro(), LocalDate.now());
    }



    public double calcolaPotenzaTotale() {
        return this.getFlotta().stream().filter(f -> f.getStato().equalsIgnoreCase("Operativa")).mapToDouble(f -> {
            try {
                return f.calcolaPotenza();
            } catch (PotenzaNonCalcolabileException e) {
                throw new RuntimeException(e);
            }
        }).sum();
    }

    public UnitaNavale cercaUnita(String codice) {
        return this.getFlotta().stream().filter(f -> f.getCodiceUnita().equals(codice)).findFirst().orElse(null);
    }

    public void eseguiMissioneSuUnita(int i) {
        this.getFlotta().get(i).eseguiMissione();
    }

    public void salvaSuFileSerializzato(String fileName) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this.getFlotta());
        }
    }

    public static void caricaDaFileSerializzato(String fileName) throws IOException, ClassNotFoundException {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            List<UnitaNavale> unita = (List<UnitaNavale>) ois.readObject();
        }
    }

    public void salvaSuFileTesto(String fileName) throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for(UnitaNavale unitaNavale : this.getFlotta()) {
                if(unitaNavale instanceof CacciatorPediniere c) {
                    writer.write("CacciatorPediniere" + "," + c.getCodiceUnita() + "," + c.getNome() + "," + c.getDataVaro() + "," + c.getStato() + ","  + c.getNumeroMissili() + ","  + c.getVelocitaMassima());
                } else if(unitaNavale instanceof Portaerei p) {
                    writer.write("Portaerei" + "," + p.getCodiceUnita() + "," + p.getNome() + "," + p.getDataVaro() + "," + p.getStato() + ","  + p.getNumeroVeivoli() + ","  + p.getLunghezzaPista());
                }
                writer.newLine();
            }
        }
    }

    public static List<UnitaNavale> caricaDaFileTesto(String fileName) throws IOException {
        List<UnitaNavale> lista = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while((line = reader.readLine()) != null) {
                String[] split = line.split(",");
                String tipo = split[0];
                String codice = split[1];
                String nome = split[2];
                LocalDate data = LocalDate.parse(split[3]);
                String stato = split[4];
                if(tipo.equals("CacciatorPediniere")) {
                    int numeroMissili = Integer.parseInt(split[5]);
                    double velocitaMassima = Double.parseDouble(split[6]);
                    CacciatorPediniere c = new CacciatorPediniere(codice, nome, data, stato, numeroMissili, velocitaMassima);
                    lista.add(c);
                }
                else if(tipo.equals("Portaerei")) {
                    int numeroVeivoli = Integer.parseInt(split[5]);
                    double lunghezzaPista = Double.parseDouble(split[6]);
                    Portaerei p = new Portaerei(codice, nome, data, stato, numeroVeivoli, lunghezzaPista);
                    lista.add(p);
                }
            }
        }
        return lista;
    }
}
