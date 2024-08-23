import controller.MissioneOrbitale;
import controller.MissioneScientifica;
import controller.MissioneSpaziale;
import exceptions.LancioMissioneException;
import logic.GestoreMissioni;

import java.util.Random;

public class Main {
    public static void main(String[] args) throws LancioMissioneException {
        GestoreMissioni NASA = new GestoreMissioni(3);


        popolaGestore(NASA);

        for(MissioneSpaziale m : NASA.getMissioni()) {
            System.out.println("\n" + m.toString());
        }

        NASA.lanciaMissioni();

        NASA.avanzaMissioni();
        for(MissioneSpaziale m : NASA.getMissioni()) {
            System.out.println("\n" + m.toString());
        }
    }


    public static void popolaGestore(GestoreMissioni gestore) {
        Random rand = new Random();
        for (int i = 0; i < gestore.getNumeroMassimoMissioni(); i++) {
            String nome = "S" + i;
            int distanza = rand.nextInt(1000 - 100 + 1) + 100;
            int durata = rand.nextInt(10 - 1 + 1) + 1;
            String[] stati = {"In partenza", "In corso", "Completata", "Annullata"};
            String stato = stati[rand.nextInt(stati.length)];

            MissioneSpaziale m;
            int scelta = rand.nextInt(2); // 0 o 1

            switch (scelta) {
                case 0 -> {
                    int altitudineOrbita = rand.nextInt(901) + 100;
                    m = new MissioneOrbitale(nome, distanza, durata, stato, altitudineOrbita);
                }
                case 1 -> {
                    int distanzaPostazione = rand.nextInt(901) + 100;
                    m = new MissioneScientifica(nome, distanza, durata, stato, distanzaPostazione);
                }
                default -> throw new IllegalStateException("Valore inaspettato: " + scelta);
            }

            gestore.aggiungiMissione(m);
            System.out.println("Aggiunta missione: " + m); // debug
        }
    }
}