package logic;

import controller.Coltivazione;
import controller.ColtivazioneFoglia;
import controller.ColtivazioneFrutto;
import exceptions.ColtivazioneDuplicataException;
import exceptions.LimiteColtivazioniAttiveException;
import exceptions.ProduttivitaNonCalcolabileException;

import java.io.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Serra {
    private String nomeSerra;
    private int numeroMassimoColtivazioni;
    private List<Coltivazione> coltivazioni;

    public Serra(String nomeSerra, int numeroMassimoColtivazioni) {
        this.nomeSerra = nomeSerra;
        this.numeroMassimoColtivazioni = numeroMassimoColtivazioni;
        this.coltivazioni = new ArrayList<>();
    }

    public String getNomeSerra() {
        return nomeSerra;
    }

    public void setNomeSerra(String nomeSerra) {
        this.nomeSerra = nomeSerra;
    }

    public int getNumeroMassimoColtivazioni() {
        return numeroMassimoColtivazioni;
    }

    public void setNumeroMassimoColtivazioni(int numeroMassimoColtivazioni) {
        this.numeroMassimoColtivazioni = numeroMassimoColtivazioni;
    }

    public List<Coltivazione> getColtivazioni() {
        return coltivazioni;
    }

    public void setColtivazioni(List<Coltivazione> coltivazioni) {
        this.coltivazioni = coltivazioni;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Serra serra)) return false;
        return numeroMassimoColtivazioni == serra.numeroMassimoColtivazioni && Objects.equals(nomeSerra, serra.nomeSerra) && Objects.equals(coltivazioni, serra.coltivazioni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeSerra, numeroMassimoColtivazioni, coltivazioni);
    }

    @Override
    public String toString() {
        return "Serra{" +
                "nomeSerra='" + nomeSerra + '\'' +
                ", numeroMassimoColtivazioni=" + numeroMassimoColtivazioni +
                ", coltivazioni=" + coltivazioni +
                '}';
    }

    public void aggiungiColtivazione(Coltivazione c) {
        for(Coltivazione coltivazione : this.getColtivazioni()) {
            if(coltivazione.getId().equals(c.getId())) {
                throw new ColtivazioneDuplicataException("La coltivazione con questo id esiste già nella serra.");
            }
            this.getColtivazioni().add(c);
            this.getColtivazioni().sort(Comparator.comparing(Coltivazione::getNomePianta));
        }
    }

    public void attivaColtivazioni() throws LimiteColtivazioniAttiveException {
        int numeroMassimo = 0;
        for(Coltivazione c : this.getColtivazioni()) {
            if(c.getStato().equalsIgnoreCase("Attiva")) {
                numeroMassimo++;
            }
        }

        for(Coltivazione c : this.getColtivazioni()) {
            if(numeroMassimo < this.getNumeroMassimoColtivazioni()) {
                if(c.getStato().equalsIgnoreCase("In manutenzione")) {
                    c.setStato("Attiva");
                }
            } else {
                throw new LimiteColtivazioniAttiveException("Superato il limite di coltivazioni attive possibili");
            }
        }
    }

    public List<Coltivazione> filtraColtivazioni(Predicate<Coltivazione> p) {
        return this.getColtivazioni().stream().filter(p).collect(Collectors.toList());
    }

    public void rimuoviColtivazioniVecchie(LocalDate limite) {
        this.getColtivazioni().removeIf(c -> c.getDataImpianto().isBefore(limite));
    }

    public double calcolaProduttivitaTotale() {
        return this.getColtivazioni().stream().filter(c -> c.getStato().equalsIgnoreCase("Attiva")).mapToDouble(c -> {
            try {
                return c.calcolaProduttivita();
            } catch (ProduttivitaNonCalcolabileException e) {
                System.err.println(e.getMessage());
            }
            return 0;
        }).sum();
    }

    public Coltivazione cercaColtivazione(String id) {
        return this.getColtivazioni().stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    public void gestisciColtivazione(int i) {
        this.getColtivazioni().get(i).gestisci();
    }

    public void rimuoviColtivazioniEstinte() {
        this.getColtivazioni().removeIf(p -> p.getStato().equalsIgnoreCase("Estinta"));
    }

    public DayOfWeek visualizzaGiornoImpianto(Coltivazione c) {
        return c.getDataImpianto().getDayOfWeek();
    }

    public long visualizzaGiorniTrascorsiDaImpianto(Coltivazione c) {
        return ChronoUnit.DAYS.between(c.getDataImpianto(), LocalDate.now());
    }

    public void salvaSuFileSerializzato(String fileName) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this.getColtivazioni());
        }
    }

    public static List<Coltivazione> caricaDaFileSerializzato(String fileName) throws IOException, ClassNotFoundException {
        List<Coltivazione> coltivazioni = new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            coltivazioni = (List<Coltivazione>) ois.readObject();
        }
        return coltivazioni;
    }

    public void salvaSuFileTesto(String fileName) throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Coltivazione c : this.getColtivazioni()) {
                if(c instanceof ColtivazioneFrutto frutto) {
                    writer.write("ColtivazioneFrutto" + "," + frutto.getId() + frutto.getNomePianta() + "," + frutto.getDataImpianto() + "," + frutto.getAltezzaCm() + "," + frutto.getStato() + frutto.getNumeroFrutti() + frutto.getColoreFrutti());
                } else if(c instanceof ColtivazioneFoglia foglia) {
                    writer.write("ColtivazioneFoglia" + "," + foglia.getId() + foglia.getNomePianta() + "," + foglia.getDataImpianto() + "," + foglia.getAltezzaCm() + "," + foglia.getStato() + foglia.getSuperficieFogliare() + foglia.isFoglieCommestibili());
                }
                writer.newLine();
            }
        }
    }

    public static List<Coltivazione> caricaDaFileTesto(String fileName) throws IOException {
        List<Coltivazione> coltivazioni = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while((line = reader.readLine()) != null){
                String[] split = line.split(",");
                String tipo = split[0];
                String id = split[1];
                String nome = split[2];
                LocalDate data = LocalDate.parse(split[3]);
                double altezza = Double.parseDouble(split[4]);
                String stato = split[5];

                if(tipo.equalsIgnoreCase("ColtivazioneFrutti")) {
                    int numeroFrutti = Integer.parseInt(split[6]);
                    String coloreFrutti = split[7];
                    ColtivazioneFrutto frutto = new ColtivazioneFrutto(id, nome, data, altezza, stato, numeroFrutti, coloreFrutti);
                    coltivazioni.add(frutto);
                } else if(tipo.equalsIgnoreCase("ColtivazioneFoglia")){
                    double superficieFogliare = Double.parseDouble(split[6]);
                    boolean foglieCommestibili = Boolean.parseBoolean(split[7]);
                    ColtivazioneFoglia foglia = new ColtivazioneFoglia(id, nome, data, altezza, stato, superficieFogliare, foglieCommestibili);
                    coltivazioni.add(foglia);
                }
            }
        }
        return coltivazioni;
    }

}
