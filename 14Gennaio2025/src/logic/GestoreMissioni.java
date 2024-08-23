package logic;

import controller.MissioneOrbitale;
import controller.MissioneScientifica;
import controller.MissioneSpaziale;
import exceptions.LancioMissioneException;
import exceptions.MissioneException;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class GestoreMissioni {
    private List<MissioneSpaziale> missioni;
    private int numeroMassimoMissioni;

    public GestoreMissioni(int numeroMassimoMissioni) {
        this.missioni = new ArrayList<MissioneSpaziale>();
        this.numeroMassimoMissioni = numeroMassimoMissioni;
    }

    public List<MissioneSpaziale> getMissioni() {
        return missioni;
    }

    public void setMissioni(List<MissioneSpaziale> missioni) {
        this.missioni = missioni;
    }

    public int getNumeroMassimoMissioni() {
        return numeroMassimoMissioni;
    }

    public void setNumeroMassimoMissioni(int numeroMassimoMissioni) {
        this.numeroMassimoMissioni = numeroMassimoMissioni;
    }

    @Override
    public String toString() {
        return "GestoreMissioni{" +
                "missioni=" + missioni +
                ", numeroMassimoMissioni=" + numeroMassimoMissioni +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GestoreMissioni that = (GestoreMissioni) o;
        return numeroMassimoMissioni == that.numeroMassimoMissioni && Objects.equals(missioni, that.missioni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(missioni, numeroMassimoMissioni);
    }

    public void aggiungiMissione(MissioneSpaziale m) {
        for(MissioneSpaziale i : missioni) {
            if (i.getNome().equals(m.getNome())) {
                throw new MissioneException("Risulta già inserita una missione con questo nome");
            }
        }
            this.missioni.add(m);
            Comparator<MissioneSpaziale> comparator = Comparator.comparing(MissioneSpaziale::getDurata);
            this.missioni.sort(comparator);



    }

    public void lanciaMissioni() throws LancioMissioneException {
        for(MissioneSpaziale i : missioni) {
            if(i.getStato().equalsIgnoreCase("In partenza")) {
                i.esplora();
            } else {
                throw new LancioMissioneException("Lancio non valido perché la stazione non è pronta");
            }
        }
    }

    public List<MissioneSpaziale> filtraMissioni(Predicate<MissioneSpaziale> p) {
        return this.missioni
                .stream()
                .filter(p)
                .sorted(Comparator.comparingInt(MissioneSpaziale::getDistanzaObiettivo))
                .collect(Collectors.toList());
    }

    public void annullaMissioniLunghe(int anniMassimi) {
        this.missioni.removeIf(m -> m.getDurata() > anniMassimi);
    }

    public void avanzaMissioni() {
        for(MissioneSpaziale i : this.missioni) {
            i.setDistanzaObiettivo(i.getDistanzaObiettivo() - (i.getDistanzaObiettivo() / i.getDurata()));
            if(i.getDistanzaObiettivo() <= 0) {
                i.setStato("Completata");
            }
        }
    }

    public void salvaSuFile(String nome) {
        try(PrintWriter writer = new PrintWriter(new FileWriter(nome))) {
        for(MissioneSpaziale m : missioni) {
            if(m instanceof MissioneOrbitale missioneOrbitale) {
                writer.println("MissioneOrbitale" + ";" + missioneOrbitale.getNome() + ";" + missioneOrbitale.getDistanzaObiettivo() + ";" + missioneOrbitale.getDurata() + ";" + missioneOrbitale.getStato() + ";" + missioneOrbitale.getAltitudineOrbita() );
            } else if(m instanceof MissioneScientifica missioneScientifica) {
                writer.println("MissioneScientifica" + ";" + missioneScientifica.getNome() + ";" + missioneScientifica.getDistanzaObiettivo() + ";" + missioneScientifica.getDurata() + ";" + missioneScientifica.getStato() + ";" + missioneScientifica.getDistanzaPostazione() );
            }

        }

        } catch (IOException e) {
            System.err.println("Errore nella scrittura del file");
        }
    }

    public static List<MissioneSpaziale> caricaDaFile(String nome) throws ClassNotFoundException {
        List<MissioneSpaziale> lista = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(nome))) {
            String line;
            while((line = reader.readLine()) != null) {
                String[] split = line.split(";");
                String tipo = split[0];
                String nomeMissione = split[1];
                int distanzaObiettivo = Integer.parseInt(split[2]);
                int durata = Integer.parseInt(split[3]);
                String stato = split[4];

                switch(tipo) {
                    case "MissioneOrbitale" -> {
                        int altitudineOrbita = Integer.parseInt(split[5]);
                        lista.add(new MissioneOrbitale(nomeMissione, distanzaObiettivo, durata, stato, altitudineOrbita));
                    }
                    case "MissioneScientifica" -> {
                        int distanzaPostazione = Integer.parseInt(split[5]);
                        lista.add(new MissioneScientifica(nomeMissione, distanzaObiettivo, durata, stato, distanzaPostazione));
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Errore nella lettura del file");
        }
        return lista;
    }
}
