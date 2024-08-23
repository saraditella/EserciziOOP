package logic;

import controller.AnimaleSelvatico;
import controller.Mammifero;
import controller.Uccello;
import exceptions.AnimaleDuplicatoException;
import exceptions.LimiteAnimaliInCuraException;
import exceptions.RecuperabilitaNonCalcolabileException;

import java.io.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class RifugioAnimali {
    private List<AnimaleSelvatico> animali;
    private String nomeRifugio;
    private int numeroMassimoAnimali;

    public RifugioAnimali(String nomeRifugio, int numeroMassimoAnimali) {
        this.animali = new ArrayList<>();
        this.nomeRifugio = nomeRifugio;
        this.numeroMassimoAnimali = numeroMassimoAnimali;
    }

    public List<AnimaleSelvatico> getAnimali() {
        return animali;
    }

    public void setAnimali(List<AnimaleSelvatico> animali) {
        this.animali = animali;
    }

    public String getNomeRifugio() {
        return nomeRifugio;
    }

    public void setNomeRifugio(String nomeRifugio) {
        this.nomeRifugio = nomeRifugio;
    }

    public int getNumeroMassimoAnimali() {
        return numeroMassimoAnimali;
    }

    public void setNumeroMassimoAnimali(int numeroMassimoAnimali) {
        this.numeroMassimoAnimali = numeroMassimoAnimali;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RifugioAnimali that = (RifugioAnimali) o;
        return numeroMassimoAnimali == that.numeroMassimoAnimali && Objects.equals(animali, that.animali) && Objects.equals(nomeRifugio, that.nomeRifugio);
    }

    @Override
    public int hashCode() {
        return Objects.hash(animali, nomeRifugio, numeroMassimoAnimali);
    }

    @Override
    public String toString() {
        return "RifugioAnimali{" +
                "animali=" + animali +
                ", nomeRifugio='" + nomeRifugio + '\'' +
                ", numeroMassimoAnimali=" + numeroMassimoAnimali +
                '}';
    }

    public void aggiungiAnimale(AnimaleSelvatico a) {
        for(AnimaleSelvatico animali : this.getAnimali()) {
            if(animali.getId().equals(a.getId())) {
                throw new AnimaleDuplicatoException("Animale già presente nel rifugio");
            }
        }
        this.getAnimali().add(a);
        this.getAnimali().sort(Comparator.comparingInt(AnimaleSelvatico::getPesoKg));
    }

    public void accogliAnimali() throws LimiteAnimaliInCuraException {
        int animaliInCura = 0;
        for(AnimaleSelvatico a : this.getAnimali()) {
            if(a.getStato().equalsIgnoreCase("In cura")) {
                animaliInCura++;
            }
        }

        for(AnimaleSelvatico a : this.getAnimali()) {
            if(animaliInCura < this.getNumeroMassimoAnimali()) {
                if (a.getStato().equalsIgnoreCase("Accolto")) {
                    a.setStato("In cura");
                    animaliInCura++;
                }
            } else {
                throw new LimiteAnimaliInCuraException("Raggiunto il massimo numero di animali in cura");
            }
        }
    }

    public List<AnimaleSelvatico> filtraAnimali(Predicate<AnimaleSelvatico> p) {
        List<AnimaleSelvatico> lista = this.getAnimali().stream().filter(p).collect(Collectors.toList());
        lista.sort(Comparator.comparing(AnimaleSelvatico::getSpecie));
        return lista;
    }

    public void rimuoviAnimaliVecchi(LocalDate limite) {
        this.getAnimali().removeIf(a->a.getDataIngresso().isBefore(limite));
    }

    public void rimuoviAnimaliRilasciati() {
        this.getAnimali().removeIf(a -> a.getStato().equalsIgnoreCase("Rilasciato"));
    }

    public double calcolaRecuperabilitaTotale() {
        return this.getAnimali().stream().filter(a -> a.getStato().equalsIgnoreCase("In cura")).mapToDouble(a -> {
            try {
                return a.calcolaRecuperabilita();
            } catch (RecuperabilitaNonCalcolabileException e) {
                System.err.println(e.getMessage());
            }
            return 0;
        }).sum();
    }

    public AnimaleSelvatico cercaAnimale(String id) {
        return this.getAnimali().stream().filter(a -> a.getId().equals(id)).findFirst().orElse(null);
    }

    public void trattaAnimale(int i) {
        this.getAnimali().get(i).tratta();
    }

    public DayOfWeek visualizzaGiornoIngresso(AnimaleSelvatico a) {
        return a.getDataIngresso().getDayOfWeek();
    }

    public long visualizzaGiorniTrascorsiDaIngresso(AnimaleSelvatico a) {
        LocalDate start = a.getDataIngresso();
        LocalDate end = LocalDate.now();
        return ChronoUnit.DAYS.between(start, end);
    }

    public AnimaleSelvatico cercaAnimale(int i) {
        return this.getAnimali().get(i);
    }

    public void salvaFileSerializzato(String fileName) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this.getAnimali());
        }
    }

    public static List<AnimaleSelvatico> caricaFileSerializzato(String fileName) throws IOException, ClassNotFoundException {
        List<AnimaleSelvatico> lista = new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            lista = (List<AnimaleSelvatico>) ois.readObject();
        }
        return lista;
    }

    public void salvaFileTesto(String fileName) throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for(AnimaleSelvatico a : this.getAnimali()) {
                if (a instanceof Mammifero m) {
                    writer.write("Mammifero" + "," + m.getId() + "," + m.getSpecie() + "," + m.getDataIngresso() + "," + m.getPesoKg() + "," + m.getStato() + "," + m.getNumeroZampe() + "," + m.isAggressivo());
                } else if(a instanceof Uccello u) {
                    writer.write("Uccello" + "," + u.getId() + "," + u.getSpecie() + "," + u.getDataIngresso() + "," + u.getPesoKg() + "," + u.getStato() + "," + u.getAperturaAlare() + "," + u.isVolante());
                }
            }
            writer.newLine();
        }
    }

    public static List<AnimaleSelvatico> caricaFileTesto(String fileName) throws IOException {
        List<AnimaleSelvatico> animaliSelvatici = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while((line = reader.readLine()) != null) {
                String[] split = line.split(",");
                String tipo = split[0];
                String id = split[1];
                String specie = split[2];
                LocalDate data = LocalDate.parse(split[3]);
                int peso = Integer.parseInt(split[4]);
                String stato = split[5];

                if(tipo.equalsIgnoreCase("Mammifero")) {
                    int zampe = Integer.parseInt(split[6]);
                    boolean aggressivo = Boolean.parseBoolean(split[7]);
                    Mammifero mammifero = new Mammifero(id, specie, data, peso, stato, zampe, aggressivo);
                    animaliSelvatici.add(mammifero);
                } else if(tipo.equalsIgnoreCase("Uccello")) {
                    double aperturaAlare = Double.parseDouble(split[6]);
                    boolean volante = Boolean.parseBoolean(split[7]);
                    Uccello uccello = new Uccello(id, specie, data, peso, stato, aperturaAlare, volante);
                    animaliSelvatici.add(uccello);
                }
            }
        }
        return animaliSelvatici;
    }
}
