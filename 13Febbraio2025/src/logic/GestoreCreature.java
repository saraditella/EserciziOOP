package logic;

import exceptions.AzioneException;
import exceptions.CreatureException;
import exceptions.NomeDuplicatoException;
import model.CreaturaFantastica;
import model.Drago;
import model.Fenice;
import model.Unicorno;

import java.io.*;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class GestoreCreature implements Serializable {
    private List<CreaturaFantastica> creature;
    private String nomeMondo;
    private int numeroMassimoCreature;
    private static final long serialVersionUID = 1L;

    public GestoreCreature(List<CreaturaFantastica> creature, String nomeMondo, int numeroMassimoCreature) {
        this.creature = creature;
        this.nomeMondo = nomeMondo;
        this.numeroMassimoCreature = numeroMassimoCreature;
    }

    public GestoreCreature(String nomeMondo, int numeroMassimoCreature) {
        this.numeroMassimoCreature = numeroMassimoCreature;
        this.nomeMondo = nomeMondo;
        this.creature = new ArrayList<CreaturaFantastica>();
    }

    public List<CreaturaFantastica> getCreature() {
        return creature;
    }

    public void setCreature(List<CreaturaFantastica> creature) {
        this.creature = creature;
    }

    public String getNomeMondo() {
        return nomeMondo;
    }

    public void setNomeMondo(String nomeMondo) {
        this.nomeMondo = nomeMondo;
    }

    public int getNumeroMassimoCreature() {
        return numeroMassimoCreature;
    }

    public void setNumeroMassimoCreature(int numeroMassimoCreature) {
        this.numeroMassimoCreature = numeroMassimoCreature;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GestoreCreature that = (GestoreCreature) o;
        return numeroMassimoCreature == that.numeroMassimoCreature && Objects.equals(creature, that.creature) && Objects.equals(nomeMondo, that.nomeMondo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(creature, nomeMondo, numeroMassimoCreature);
    }

    @Override
    public String toString() {
        return "GestoreCreature{" +
                "creature=" + creature +
                ", nomeMondo='" + nomeMondo + '\'' +
                ", numeroMassimoCreature=" + numeroMassimoCreature +
                '}';
    }

    public void addCreatura(CreaturaFantastica creatura) throws NomeDuplicatoException, CreatureException {
        if (this.creature.size() == this.numeroMassimoCreature) {
            throw new CreatureException("Raggiunto il numero massiomo di creature da poter inserire");
        }

        for (CreaturaFantastica c : creature) {
            if (c.getNome().equals(creatura.getNome())) {
                throw new NomeDuplicatoException("Questa creatura è già presente nella lista");
            }
        }
        this.creature.add(creatura);
    }

    public List<CreaturaFantastica> filtraCreature(Predicate<CreaturaFantastica> criterio) {
        return this.creature.stream().filter(criterio).collect(Collectors.toList());
    }

    public void rimuoviCreatureDeboli(int sogliaEnergia) {
        this.creature.removeIf(c -> c.getEnergia() < sogliaEnergia);
    }

    public void rimuoviCreatureDeboliiterativa(int sogliaEnergia) {
        Iterator<CreaturaFantastica> it = this.creature.iterator();
        while (it.hasNext()) {
            CreaturaFantastica creatura = it.next();
            if (creatura.getEnergia() < sogliaEnergia) {
                it.remove();
            }
        }
    }

    public void eseguiAzioni() throws AzioneException {
        if (this.creature.size() < 2) {
            throw new AzioneException("Non sono presenti sufficienti creature fantastiche in questo mondo");
        }

        Random rand = new Random();

        //usiamo una copia filtrata della lista da cui togliamo la creatura corrente


        for (CreaturaFantastica creatura : this.creature) {
            //creiamo una lista dei bersagli validi
            List<CreaturaFantastica> possibiliBersagli = new ArrayList<>(this.creature);
            possibiliBersagli.remove(creatura); //esclusione di sé stessa

            //verifica di sicurezza
            if (possibiliBersagli.isEmpty()) {
                throw new AzioneException("Nessun bersaglio possibile per " + creatura.getNome());
            }

            //Scegliamo un bersaglio valido
            CreaturaFantastica bersaglio = possibiliBersagli.get(rand.nextInt(possibiliBersagli.size()));
            creatura.eseguiAzione(bersaglio);
        }
    }

    public void salvaCreature(String nomeFile) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(nomeFile))) {
            out.writeObject(this.creature);
        }
    }

    public static List<CreaturaFantastica> caricaCreatureDaFile(String nomeFile) {
        List<CreaturaFantastica> lista = new ArrayList<>();

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(nomeFile))) {
            lista = (List<CreaturaFantastica>) in.readObject();  // cast necessario
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Errore nella lettura del file: " + e.getMessage());
        }
        return lista;
    }

    public void salvaSuFileTesto(String nomeFile) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeFile))) {
            for (CreaturaFantastica creatura : this.creature) {
                if(creatura instanceof Drago drago) {
                    writer.println("Drago" + drago.getNome() + ";" + drago.getEta() + ";" + drago.getEnergia() + ";" + drago.getPotenzaFuoco() + ";" + drago.getResistenza());

                } else if(creatura instanceof Fenice fenice) {
                    writer.println("Fenice" + fenice.getNome() + ";" + fenice.getEta() + ";" + fenice.getEnergia() + ";" + fenice.getEnergiaRigenerazione());
                }
                else if(creatura instanceof Unicorno unicorno) {
                    writer.println("Unicorno" + unicorno.getNome() + ";" + unicorno.getEta() + ";" + unicorno.getEnergia() + ";" + unicorno.getPotereCurativo());
                }
            }
        } catch (IOException e) {
            System.err.println("Errore nella lettura del file: " + e.getMessage());
        }
    }

    public static List<CreaturaFantastica> caricaDaFileTesto(String nomeFile) {
        List<CreaturaFantastica> lista = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(nomeFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
               String[] parti = line.split(";");
               String tipo = parti[0];
               String nome = parti[1];
               int eta = Integer.parseInt(parti[2]);
               int energia = Integer.parseInt(parti[3]);

               switch(tipo) {
                   case "Drago" -> {
                       int potenza = Integer.parseInt(parti[4]);
                       int resistenza = Integer.parseInt(parti[5]);
                       lista.add(new Drago(nome, eta, potenza, resistenza));
                   }
                   case "Fenice" -> {
                       int potenza = Integer.parseInt(parti[4]);
                       lista.add(new Fenice(nome, eta, potenza));
                   }
                   case "Unicorno" -> {
                       int potenza = Integer.parseInt(parti[4]);
                       lista.add(new Unicorno(nome, eta, potenza));
                   }

               }
            }
        } catch (IOException e) {
            System.err.println("Errore nella lettura del file: " + e.getMessage());
        }

        return lista;
    }
}
