package logic;

import controller.DispositivoSmart;
import controller.SensoreTemperatura;
import controller.TelecameraSicurezza;
import exceptions.AffidabilitaNonCalcolabileException;
import exceptions.DispositivoDuplicatoException;
import exceptions.LimiteDispositiviAttiviException;

import java.io.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class GestoreDispositivi {
    private String nomeAzienda;
    private int numeroMassimoAttivi;
    private List<DispositivoSmart> dispositivi;

    public GestoreDispositivi(String nomeAzienda, int numeroMassimoAttivi) {
        this.nomeAzienda = nomeAzienda;
        this.numeroMassimoAttivi = numeroMassimoAttivi;
        this.dispositivi = new ArrayList<>();
    }

    public String getNomeAzienda() {
        return nomeAzienda;
    }

    public void setNomeAzienda(String nomeAzienda) {
        this.nomeAzienda = nomeAzienda;
    }

    public int getNumeroMassimoAttivi() {
        return numeroMassimoAttivi;
    }

    public void setNumeroMassimoAttivi(int numeroMassimoAttivi) {
        this.numeroMassimoAttivi = numeroMassimoAttivi;
    }

    public List<DispositivoSmart> getDispositivi() {
        return dispositivi;
    }

    public void setDispositivi(List<DispositivoSmart> dispositivi) {
        this.dispositivi = dispositivi;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GestoreDispositivi that)) return false;
        return numeroMassimoAttivi == that.numeroMassimoAttivi && Objects.equals(nomeAzienda, that.nomeAzienda) && Objects.equals(dispositivi, that.dispositivi);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nomeAzienda, numeroMassimoAttivi, dispositivi);
    }

    @Override
    public String toString() {
        return "GestoreDispositivi{" +
                "nomeAzienda='" + nomeAzienda + '\'' +
                ", numeroMassimoAttivi=" + numeroMassimoAttivi +
                ", dispositivi=" + dispositivi +
                '}';
    }

    public void aggiungiDispositivo(DispositivoSmart d) {
        for(DispositivoSmart dispositivoSmart : this.getDispositivi()) {
            if(d.getIdDispositivo().equals(dispositivoSmart.getIdDispositivo())) {
                throw new DispositivoDuplicatoException("Il dispositivo con id " + d.getIdDispositivo() + " esiste già");
            }
        }
        this.getDispositivi().add(d);
        this.getDispositivi().sort(Comparator.comparing(DispositivoSmart::getIdDispositivo));
    }

    public void attivaDispositivi() throws LimiteDispositiviAttiviException {
        int numero = 0;
        for(DispositivoSmart d : this.getDispositivi()) {
            if(d.getStato().equalsIgnoreCase("Attivo")) {
                numero++;
            }
        }

        for(DispositivoSmart d : this.getDispositivi()) {
            if(numero < this.getNumeroMassimoAttivi()) {
                if(d.getStato().equalsIgnoreCase("In manutenzione")) {
                    d.setStato("Attivo");
                    numero++;
                }
            } else {
                throw new LimiteDispositiviAttiviException("Superato il limite di dispositivi attivi");
            }
        }
    }

    public List<DispositivoSmart> filtraDispositivi(Predicate<DispositivoSmart> p) {
        return this.getDispositivi().stream().filter(p).collect(Collectors.toList());
    }

    public void rimuoviDispositiviObsoleti(LocalDate limite) {
        this.getDispositivi().removeIf(d -> d.getDataUltimaManutenzione().isBefore(limite));
    }

    public double calcolaAffidabilitaTotale() {
        return this.getDispositivi().stream().filter(d -> d.getStato().equalsIgnoreCase("Attivo")).mapToDouble(d -> {
            try {
                return d.calcolaAffidabilita();
            } catch (AffidabilitaNonCalcolabileException e) {
                System.err.println(e.getMessage());
            }
            return 0;
        }).sum();
    }

    public DispositivoSmart cercaDispositivo(String id) {
        return this.getDispositivi().stream().filter(d -> d.getIdDispositivo().equals(id)).findFirst().orElse(null);
    }

    public DayOfWeek visualizzaGiornoManutenzione(DispositivoSmart d) {
        return d.getDataUltimaManutenzione().getDayOfWeek();
    }

    public long visualizzaGiorniTrascorsi(DispositivoSmart d) {
        return ChronoUnit.DAYS.between(d.getDataUltimaManutenzione(), LocalDate.now());
    }

    public void salvaSuFileSerializzato(String fileName) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this.getDispositivi());
        }
    }

    public List<DispositivoSmart> caricaDaFileSerializzato(String fileName) throws IOException, ClassNotFoundException {
        List<DispositivoSmart> lista = new ArrayList<>();
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            lista = (List<DispositivoSmart>) ois.readObject();
        }
        return lista;
    }

    public void salvaSuFileTesto(String fileName) throws IOException {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for(DispositivoSmart d : this.getDispositivi()) {
                if(d instanceof SensoreTemperatura s) {
                    writer.write("SensoreTemperatura" + "," + s.getIdDispositivo() + "," + s.getAmbiente() + "," + s.getDataUltimaManutenzione() + "," + s.getStato()+ "," + s.getPrecisione() );
                } else if(d instanceof TelecameraSicurezza t) {
                    writer.write("TelecameraSicurezza" + "," + t.getIdDispositivo() + "," + t.getAmbiente() + "," + t.getDataUltimaManutenzione() + "," + t.getStato()+ "," + t.getOreRegistrazioneSettimana() );
                }
                writer.newLine();
            }
        }
    }

    public List<DispositivoSmart> caricaDaFileTesto(String fileName) throws IOException {
        List<DispositivoSmart> lista = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while((line = reader.readLine()) != null) {
                String[] split = line.split(",");
                String tipo = split[0];
                String id = split[1];
                String ambiente = split[2];
                LocalDate data = LocalDate.parse(split[3]);
                String stato = split[4];

                if(tipo.equalsIgnoreCase("SensoreTemperatura")) {
                    double precisione = Double.parseDouble(split[5]);
                    SensoreTemperatura s = new SensoreTemperatura(id, ambiente, data, stato, precisione);
                    lista.add(s);
                } else if(tipo.equalsIgnoreCase("TelecameraSicurezza")) {
                    int ore = Integer.parseInt(split[5]);
                    TelecameraSicurezza t = new TelecameraSicurezza(id, ambiente, data, stato, ore);
                    lista.add(t);
                }
            }
        }
        return lista;
    }
}
