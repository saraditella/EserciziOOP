package logic;

import controller.DistributoreAutomatico;
import controller.DistributoreBevande;
import controller.DistributoreSnack;
import exceptions.DistributoreDuplicatoException;
import exceptions.EfficienzaNonCalcolabileException;
import exceptions.LimiteDispositiviAttiviException;

import java.io.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ReteDistributori {
    private String nomeRete;
    private int numeroMassimoDispositivi;
    private List<DistributoreAutomatico> distributori;

    public ReteDistributori(String nomeRete, int numeroMassimoDispositivi) {
        this.nomeRete = nomeRete;
        this.numeroMassimoDispositivi = numeroMassimoDispositivi;
        this.distributori = new ArrayList<>();
    }

    public String getNomeRete() {
        return nomeRete;
    }

    public void setNomeRete(String nomeRete) {
        this.nomeRete = nomeRete;
    }

    public int getNumeroMassimoDispositivi() {
        return numeroMassimoDispositivi;
    }

    public void setNumeroMassimoDispositivi(int numeroMassimoDispositivi) {
        this.numeroMassimoDispositivi = numeroMassimoDispositivi;
    }

    public List<DistributoreAutomatico> getDistributori() {
        return distributori;
    }

    public void setDistributori(List<DistributoreAutomatico> distributori) {
        this.distributori = distributori;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ReteDistributori that)) return false;
        return numeroMassimoDispositivi == that.numeroMassimoDispositivi && Objects.equals(nomeRete, that.nomeRete) && Objects.equals(distributori, that.distributori);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeRete, numeroMassimoDispositivi, distributori);
    }

    @Override
    public String toString() {
        return "ReteDistributori{" +
                "nomeRete='" + nomeRete + '\'' +
                ", numeroMassimoDispositivi=" + numeroMassimoDispositivi +
                ", distributori=" + distributori +
                '}';
    }

    public void aggiungiDistributore(DistributoreAutomatico d) {
        for(DistributoreAutomatico distributoreAutomatico : this.getDistributori()) {
            if(d.getId().equals(distributoreAutomatico.getId())) {
                throw new DistributoreDuplicatoException("Il distributore con questo id esiste già in questa rete");
            }
        }
        this.getDistributori().add(d);
        this.getDistributori().sort(Comparator.comparing(DistributoreAutomatico::getId));
    }

    public void attivaDispositivi() {
        int numero = 0;
        for(DistributoreAutomatico d : this.getDistributori()) {
            if(d.getStato().equalsIgnoreCase("Attivo")) {
                numero++;
            }
        }

        for(DistributoreAutomatico d : this.getDistributori()) {
            if(numero < this.getNumeroMassimoDispositivi()) {
                if (d.getStato().equalsIgnoreCase("In manutenzione")) {
                    d.setStato("Attivo");
                }
            }
        }
    }

    public List<DistributoreAutomatico> filtraDispositivi(Predicate<DistributoreAutomatico> p) {
        return this.getDistributori().stream().filter(p).collect(Collectors.toList());
    }

    public void rimuoviDispositiviVecchi(LocalDate limite) {
        this.getDistributori().removeIf(d -> d.getDataInstallazione().isBefore(limite));
    }

    public double calcolaEfficienzaTotale() {
        return this.getDistributori().stream().filter(d -> d.getStato().equalsIgnoreCase("Attivo")).mapToDouble(d -> {
            try {
                return d.calcolaEfficienza();
            } catch (EfficienzaNonCalcolabileException e) {
                System.err.println(e.getMessage());
            }
            return 0;
        }).sum();
    }

    public DistributoreAutomatico cercaDispositivo(String id) {
        return this.getDistributori().stream().filter(d -> d.getId().equals(id)).findFirst().orElse(null);
    }

    public void ricaricaDispositivo(int i) {
        this.getDistributori().get(i).ricarica();
    }

    public void rimuoviDispositiviDisattivati() {
        this.getDistributori().removeIf(d -> d.getStato().equalsIgnoreCase("Disattivato"));
    }

    public DayOfWeek visualizzaGiornoInstallazione(DistributoreAutomatico d) {
        return d.getDataInstallazione().getDayOfWeek();
    }

    public long visualizzaGiorniDaInstallazione(DistributoreAutomatico d) {
        return ChronoUnit.DAYS.between(d.getDataInstallazione(), LocalDate.now());
    }

    public void salvaSuFileSerializzato(String fileName) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this.getDistributori());
        }
    }

    public static List<DistributoreAutomatico> caricaDaFileSerializzato(String fileName) throws IOException, ClassNotFoundException {
        List<DistributoreAutomatico> lista = new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            lista = (List<DistributoreAutomatico>) ois.readObject();
        }
        return lista;
    }

    public void salvaSuFileTesto(String fileName) throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for(DistributoreAutomatico d : this.getDistributori()) {
                if(d instanceof DistributoreBevande b) {
                    writer.write("DistributoreBevande" + "," + b.getId() + "," + b.getLocalizzazione() + "," + b.getDataInstallazione() + "," + b.getStato() + "," + b.getNumeroLattine() + "," + b.getTemperaturaInterna());
                } else if(d instanceof DistributoreSnack s) {
                    writer.write("DistributoreSnack" + "," + s.getId() + "," + s.getLocalizzazione() + "," + s.getDataInstallazione() + "," + s.getStato() + "," + s.getNumeroSnack() + "," + s.getTipoSnack());
                }
            }
        }
    }

    public static List<DistributoreAutomatico> caricaDaFileTesto(String fileName) throws IOException {
        List<DistributoreAutomatico> lista = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while((line = reader.readLine()) != null) {
                String[] split = line.split(",");
                String tipo = split[0];
                String id = split[1];
                String localizzazione = split[2];
                LocalDate data = LocalDate.parse(split[3]);
                String stato = split[4];

                if(tipo.equalsIgnoreCase("DistributoreBevande")) {
                    int numeroLattine = Integer.parseInt(split[5]);
                    double temperatura = Double.parseDouble(split[6]);
                    DistributoreBevande b = new DistributoreBevande(id, localizzazione, data, stato, numeroLattine, temperatura);
                    lista.add(b);
                } else if(tipo.equalsIgnoreCase("DistributoreSnack")) {
                    int numeroSnack = Integer.parseInt(split[5]);
                    String tipoSnack = split[6];
                    DistributoreSnack s = new DistributoreSnack(id, localizzazione, data, stato, numeroSnack, tipoSnack);
                    lista.add(s);
                }
            }
        }
        return lista;
    }
}
