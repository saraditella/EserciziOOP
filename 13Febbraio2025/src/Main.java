import exceptions.AzioneException;
import exceptions.NomeDuplicatoException;
import logic.GestoreCreature;
import model.CreaturaFantastica;
import model.Drago;
import model.Fenice;
import model.Unicorno;

import java.io.IOException;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        GestoreCreature fantabosco = new GestoreCreature("Fantabosco", 9);

        Random rand = new Random();
        Drago merlino = new Drago("Merlino", 25, rand.nextInt(100), rand.nextInt(100));
        Fenice ciccia = new Fenice("Ciccia", 29, rand.nextInt(100));
        Fenice ciocca = new Fenice("Ciocca", 6, rand.nextInt(100));
        Fenice chiatta = new Fenice("Chiatta", 12, rand.nextInt(100));
        Unicorno trallallero = new Unicorno("Trallallero", 26, rand.nextInt(100));

        try {
            fantabosco.addCreatura(merlino);
            fantabosco.addCreatura(ciccia);
            fantabosco.addCreatura(chiatta);
            fantabosco.addCreatura(trallallero);
            fantabosco.addCreatura(ciocca);

            System.out.println("\n---Creature iniziali:---");
            fantabosco.getCreature().forEach(c -> System.out.println(c + "\n"));

                fantabosco.eseguiAzioni();
                fantabosco.rimuoviCreatureDeboli(30);

            System.out.println("\n---Creature dopo le azioni e la rimozione:---");
            fantabosco.getCreature().forEach(c -> System.out.println(c + "\n"));

            fantabosco.salvaCreature("creature.dat");

            List<CreaturaFantastica> creatureDeserializzate = GestoreCreature.caricaCreatureDaFile("creature.dat");
            creatureDeserializzate.forEach(c -> System.out.println("Deserializzazione:\n" + c + "\n"));


        } catch (NomeDuplicatoException | AzioneException | IOException e) {
            System.err.println("Errore: " + e.getMessage());
        }
    }
}