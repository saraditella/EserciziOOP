package logic;

import controller.Treno;
import controller.TrenoMerci;
import controller.TrenoPasseggeri;
import exceptions.LimiteTreniException;
import exceptions.TrenoDuplicatoException;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class GestoreTreni {
    private String nomeCompagnia;
    private int numeroMassimoTreniInViaggio;
    private List<Treno> treni;

    public GestoreTreni(String nomeCompagnia, int numeroMassimoTreni) {
        this.nomeCompagnia = nomeCompagnia;
        this.numeroMassimoTreniInViaggio = numeroMassimoTreni;
        this.treni = new ArrayList<>();
    }

    public String getNomeCompagnia() {
        return nomeCompagnia;
    }

    public void setNomeCompagnia(String nomeCompagnia) {
        this.nomeCompagnia = nomeCompagnia;
    }

    public int getNumeroMassimoTreni() {
        return numeroMassimoTreniInViaggio;
    }

    public void setNumeroMassimoTreni(int numeroMassimoTreni) {
        this.numeroMassimoTreniInViaggio = numeroMassimoTreni;
    }

    public List<Treno> getTreni() {
        return treni;
    }

    public void setTreni(List<Treno> treni) {
        this.treni = treni;
    }

    @Override
    public String toString() {
        return "GestoreTreni{" +
                "nomeCompagnia='" + nomeCompagnia + '\'' +
                ", numeroMassimoTreni=" + numeroMassimoTreniInViaggio +
                ", treni=" + treni +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GestoreTreni that = (GestoreTreni) o;
        return numeroMassimoTreniInViaggio == that.numeroMassimoTreniInViaggio && Objects.equals(nomeCompagnia, that.nomeCompagnia) && Objects.equals(treni, that.treni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeCompagnia, numeroMassimoTreniInViaggio, treni);
    }

    public void aggiungiTreno(Treno t) {
        for (Treno treno : treni) {
            if (t.getCodiceTreno() == treno.getCodiceTreno()) {
                throw new TrenoDuplicatoException("Il treno con il codice " + t.getCodiceTreno() + " è gia presente nella compagnia " + this.getNomeCompagnia());
            }
        }
        this.getTreni().add(t);
        this.getTreni().sort(Comparator.comparingInt(Treno::getKmTotali));
    }

    public void avviaTreni() throws LimiteTreniException {
        int numeroTreniInViaggio = 0;
        for (Treno t : treni) {
            if (t.getStato().equalsIgnoreCase("In viaggio")) {
                numeroTreniInViaggio++;
            }
        }
        for (Treno t : treni) {
            if (!t.getStato().equalsIgnoreCase("In viaggio")) {
                if (numeroTreniInViaggio >= this.getNumeroMassimoTreni()) {
                    throw new LimiteTreniException("Superato il limite di treni in viaggio possibili");
                }
                t.parti();
                if (t.getStato().equalsIgnoreCase("In viaggio")) {
                    numeroTreniInViaggio++;
                }
            }
        }
    }

    public List<Treno> filtraTreni(Predicate<Treno> p) {
        List<Treno> treniFiltrati = treni.stream().filter(p).collect(Collectors.toList());
        treniFiltrati.sort(Comparator.comparing(Treno::getDestinazione));
        return treniFiltrati;
    }


    public void annullaTreniLunghi(int sogliaKm) {
        for (Treno t : treni) {
            if (t.getKmTotali() > sogliaKm) {
                t.setStato("Annullato");
            }
        }
    }

    public void annullaTreniLunghiLambda(int sogliaKm) {
        treni.stream()
                .filter(t -> t.getKmTotali() > sogliaKm)
                .forEach(t -> t.setStato("Annullato"));
    }


    public void aggiornaViaggi() {
        treni.forEach(Treno::avanza);
    }

    public void salvaTreni(String filename) throws IOException {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename));
            oos.writeObject(treni);
        } catch (IOException e) {
            System.err.println("Errore nel salvataggio del file");
        }
    }

    @SuppressWarnings("unchecked")
    public void caricaTreni(String filename) throws IOException, ClassNotFoundException {
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            treni = (List<Treno>) ois.readObject();
        }
    }

    public void salvaTreniSuFileTesto(String filename) throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for(Treno t : treni) {
                StringBuilder sb = new StringBuilder();

                if (t instanceof TrenoPasseggeri tp) {
                    sb.append("Treno Passeggeri,");
                    sb.append(tp.getCodiceTreno()).append(",");
                    sb.append(tp.getDestinazione()).append(",");
                    sb.append(tp.getKmTotali()).append(",");
                    sb.append(tp.getStato()).append(",");
                    sb.append(tp.getNumeroPasseggeri());
                } else if (t instanceof TrenoMerci tm) {
                    sb.append("Treno Merci,");
                    sb.append(tm.getCodiceTreno()).append(",");
                    sb.append(tm.getDestinazione()).append(",");
                    sb.append(tm.getKmTotali()).append(",");
                    sb.append(tm.getStato()).append(",");
                    sb.append(tm.getTonnellateCarico());
                }
                writer.write(sb.toString());
                writer.newLine();
            }
        }
    }

    public void caricaTreniDaFileTesto(String filename) throws IOException {
        try(BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String tipo = parts[0];
                int codice = Integer.parseInt(parts[1]);
                String destinazione = parts[2];
                int kmTotali = Integer.parseInt(parts[3]);
                String stato = parts[4];

                if(tipo.equalsIgnoreCase("Treno Passeggeri")) {
                    int numeroPasseggeri = Integer.parseInt(parts[5]);
                    TrenoPasseggeri tp = new TrenoPasseggeri(codice, destinazione, kmTotali, stato, numeroPasseggeri);
                    this.aggiungiTreno(tp);
                } else if(tipo.equalsIgnoreCase("Treno Merci")) {
                    int tonnellateCarico = Integer.parseInt(parts[5]);
                    TrenoMerci tm = new TrenoMerci(codice, destinazione, kmTotali, stato, tonnellateCarico);
                    this.aggiungiTreno(tm);
                }
            }
        }
    }
 }