package logic;

import controller.CreaturaAcquatica;
import controller.Mollusco;
import controller.Pesce;
import exceptions.AttrattivitaNonCalcolabileException;
import exceptions.CreaturaDuplicataException;

import javax.management.modelmbean.ModelMBean;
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

public class Acquario {
    private String nomeAcquario;
    private int numeroMassimoCreature;
    private List<CreaturaAcquatica> creatureAcquatiche;

    public Acquario(String nomeAcquario, int numeroMassimoCreature) {
        this.nomeAcquario = nomeAcquario;
        this.numeroMassimoCreature = numeroMassimoCreature;
        this.creatureAcquatiche = new ArrayList<>();
    }

    public String getNomeAcquario() {
        return nomeAcquario;
    }

    public void setNomeAcquario(String nomeAcquario) {
        this.nomeAcquario = nomeAcquario;
    }

    public int getNumeroMassimoCreature() {
        return numeroMassimoCreature;
    }

    public void setNumeroMassimoCreature(int numeroMassimoCreature) {
        this.numeroMassimoCreature = numeroMassimoCreature;
    }

    public List<CreaturaAcquatica> getCreatureAcquatiche() {
        return creatureAcquatiche;
    }

    public void setCreatureAcquatiche(List<CreaturaAcquatica> creatureAcquatiche) {
        this.creatureAcquatiche = creatureAcquatiche;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Acquario acquario = (Acquario) o;
        return numeroMassimoCreature == acquario.numeroMassimoCreature && Objects.equals(nomeAcquario, acquario.nomeAcquario) && Objects.equals(creatureAcquatiche, acquario.creatureAcquatiche);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeAcquario, numeroMassimoCreature, creatureAcquatiche);
    }

    @Override
    public String toString() {
        return "Acquario{" +
                "nomeAcquario='" + nomeAcquario + '\'' +
                ", numeroMassimoCreature=" + numeroMassimoCreature +
                ", creatureAcquatiche=" + creatureAcquatiche +
                '}';
    }

    public void aggiungiCreatura(CreaturaAcquatica c) {
        for (CreaturaAcquatica creaturaAcquatica : this.getCreatureAcquatiche()) {
            if (creaturaAcquatica.getId().equals(c.getId())) {
                throw new CreaturaDuplicataException("La creatura con questo id esiste già");
            }
        }
        this.getCreatureAcquatiche().add(c);
        this.getCreatureAcquatiche().sort(Comparator.comparing(CreaturaAcquatica::getDataArrivo));
    }

    public void esponiCreature() {
        int numeroCreature = 0;
        for (CreaturaAcquatica c : this.getCreatureAcquatiche()) {
            if (c.getStato().equalsIgnoreCase("Esibita")) {
                numeroCreature++;
            }
        }

        for (CreaturaAcquatica c : this.getCreatureAcquatiche()) {
            if (numeroCreature < this.getNumeroMassimoCreature()) {
                if (c.getStato().equalsIgnoreCase("In cura")) {
                    c.setStato("Esibita");
                    numeroCreature++;
                }
            }
        }
    }

    public List<CreaturaAcquatica> filtraCreature(Predicate<CreaturaAcquatica> p) {
        return this.getCreatureAcquatiche().stream().filter(p).collect(Collectors.toList());
    }

    public void rimuoviCreatureVecchie(LocalDate limite) {
        this.getCreatureAcquatiche().removeIf(c -> c.getDataArrivo().isBefore(limite));
    }

    public double calcolaAttrattivitàTotale() {
        return this.getCreatureAcquatiche().stream().filter(c -> c.getStato().equalsIgnoreCase("Esibita")).mapToDouble(c -> {
            try {
                return c.calcolaAttrattivita();
            } catch (AttrattivitaNonCalcolabileException e) {
                System.err.println(e.getMessage());
            }
            return 0;
        }).sum();
    }

    public CreaturaAcquatica cercaCreatura(String id) {
        return this.getCreatureAcquatiche().stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    public void gestisciCreatura(int i) {
        this.getCreatureAcquatiche().get(i).gestisci();
    }

    public void rimuoviCreatureRiasciate() {
        this.getCreatureAcquatiche().removeIf(p -> p.getStato().equalsIgnoreCase("Rilasciata"));
    }

    public DayOfWeek visualizzaGiornoArrivo(CreaturaAcquatica a) {
        return a.getDataArrivo().getDayOfWeek();
    }

    public long numeroGiorniTrascorsiDaArrivo(CreaturaAcquatica a) {
        return ChronoUnit.DAYS.between(a.getDataArrivo(), LocalDate.now());
    }

    public void salvaSuFileDat(String fileName) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this.getCreatureAcquatiche());
        }
    }

    public static List<CreaturaAcquatica> caricaSuFileDat(String fileName) throws IOException, ClassNotFoundException {
        List<CreaturaAcquatica> lista = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            lista = (List<CreaturaAcquatica>) ois.readObject();
        }
        return lista;
    }

    public void salvaSuFileTesto(String fileName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (CreaturaAcquatica c : this.getCreatureAcquatiche()) {
                if (c instanceof Pesce p) {
                    writer.write("Pesce" + "," + p.getId() + "," + p.getSpecie() + "," + p.getDataArrivo() + "," + p.getPesoKg() + "," + p.getStato() + "," + p.getTipoAcqua() + "," + p.getVelocitaNuoto());
                } else if (c instanceof Mollusco m) {
                    writer.write("Mollusco" + "," + m.getId() + "," + m.getSpecie() + "," + m.getDataArrivo() + "," + m.getPesoKg() + "," + m.getStato() + "," + m.getNumeroTentacoli() + "," + m.getColorazione());
                }
            }
        }
    }

    public static List<CreaturaAcquatica> caricaFileTesto(String fileName) throws IOException {
        List<CreaturaAcquatica> lista = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] split = line.split(",");
                String tipo = split[0];
                String id = split[1];
                String specie = split[2];
                LocalDate data = LocalDate.parse(split[3]);
                double peso = Double.parseDouble(split[4]);
                String stato = split[5];

                if (tipo.equalsIgnoreCase("Pesce")) {
                    String tipoAcqua = split[6];
                    double velocita = Double.parseDouble(split[7]);
                    Pesce pesce = new Pesce(id, specie, data, peso, stato, tipoAcqua, velocita);
                    lista.add(pesce);
                } else if (tipo.equalsIgnoreCase("Mollusco")) {
                    int numeroTentacoli = Integer.parseInt(split[6]);
                    String colorazione = split[8];
                    double velocita = Double.parseDouble(split[7]);
                    Mollusco mollusco = new Mollusco(id, specie, data, peso, stato, numeroTentacoli, colorazione);
                    lista.add(mollusco);
                }
            }

        }
        return lista;
    }
}