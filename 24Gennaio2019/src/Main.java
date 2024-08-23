import controller.Partita;
import controller.Squadra;
import logic.Torneo;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Torneo torneo = new Torneo("Amen");
        Random rand = new Random();

        for(int i = 0; i < 10; i++) {
            Squadra squadra = new Squadra("Squadra" + i, rand.nextDouble(1000));
            torneo.aggiungiSquadra(squadra);

        }
        torneo.giocaTutteLePartite();
        File file = new File(torneo.getNome() + ".txt");
        try(BufferedWriter writer = new BufferedWriter((new FileWriter(file)))) {
            writer.write("Risultati del torneo: " + torneo.getNome() + "\n\n");

            writer.write("Classifica:\n");
            writer.write(torneo.classifica());


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    

}