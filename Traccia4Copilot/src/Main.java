import controller.Concerto;
import controller.EventoCulturale;
import controller.Mostra;
import exceptions.AttrattivitaNonCalcolabileException;
import logic.GestoreEventi;

import java.io.IOException;
import java.io.SequenceInputStream;
import java.sql.ClientInfoStatus;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        GestoreEventi gestoreEventi = new GestoreEventi("TicketOne", 100);
        List<EventoCulturale> eventi = new ArrayList<>();
        generaEventi(eventi, rand);
        gestoreEventi.setEventi(eventi);

        try {
            gestoreEventi.salvaSuFileTesto("eventi.txt");
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }

        try {
            List<EventoCulturale> eventiCaricati = GestoreEventi.caricaDaFileTesto("eventi.txt");
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        gestoreEventi.setEventi(eventi);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci una soglia");
        int soglia = scanner.nextInt();

        for(EventoCulturale e : gestoreEventi.getEventi()) {
            try {
                if(e.calcolaAttrattivita() > soglia) {
                    System.out.println(e);
                }
            } catch (AttrattivitaNonCalcolabileException ex) {
                throw new RuntimeException(ex);
            }
        }

        for(EventoCulturale e : gestoreEventi.getEventi()) {
            EventoCulturale eventoDiConfronto = null;
            double attrattivita;
            int i = rand.nextInt(gestoreEventi.getEventi().size());
            try {
                attrattivita = gestoreEventi.getEventi().get(i).calcolaAttrattivita();
            } catch (AttrattivitaNonCalcolabileException ex) {
                throw new RuntimeException(ex);
            }
            if(!eventoDiConfronto.equals(e)) {
                try {
                    if(attrattivita < e.calcolaAttrattivita()) {
                        gestoreEventi.getEventi().get(i).setStato("Annullato");
                    } else {
                        e.setStato("Annullato");
                    }
                } catch (AttrattivitaNonCalcolabileException ex) {
                    throw new RuntimeException(ex);
                }
            }
        }
    }

    public static void generaEventi(List<EventoCulturale> eventi, Random rand) {

        LocalDate start = LocalDate.now();
        long randomDay = rand.nextLong(60 + 1);
        LocalDate data = start.plusDays(randomDay);

        String[] stato = {"Programmato", "In corso", "Concluso", "Annullato"};
        String[] genere = {"Pop", "Classica", "Jazz", "Rock"};
        for(int i = 0; i < 10; i++) {
            switch(rand.nextInt(2)) {
                case 0 -> {
                    Concerto concerto = new Concerto("A" + rand.nextInt(500 - 300 + 1) + 300, "Titolo" + i, data, rand.nextInt(1000- 800 + 1) + 800, stato[rand.nextInt(stato.length)], genere[rand.nextInt(genere.length)], rand.nextInt(200 - 100 + 1) + 100);
                    eventi.add(concerto);
                }
                case 1 -> {
                    Mostra mostra = new Mostra("B" + rand.nextInt(500 - 300 + 1) + 300, "Titolo" + i, data, rand.nextInt(1000- 800 + 1) + 800, stato[rand.nextInt(stato.length)],  rand.nextInt(200 - 100 + 1) + 100, "Curatore" + i);
                    eventi.add(mostra);
                }
            }
        }
    }
}