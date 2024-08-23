import controller.Coltivazione;
import controller.ColtivazioneFoglia;
import controller.ColtivazioneFrutto;
import exceptions.ProduttivitaNonCalcolabileException;
import logic.Serra;

import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        List<Coltivazione> coltivazioni = new ArrayList<>();
        generaRandomicamente(random, coltivazioni);
        Serra serra = new Serra("Serra immensa", 200);
        serra.setColtivazioni(coltivazioni);
        try {
            serra.salvaSuFileTesto("serra.txt");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        List<Coltivazione> coltivazioniCaricate = null;
        try {
            coltivazioniCaricate = Serra.caricaDaFileTesto("serra.txt");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        Serra serra1 = new Serra("Serra immensa2", 200);
        serra.setColtivazioni(coltivazioniCaricate);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserisci una soglia sopra la quale per te una coltivazione è produttiva: ");
        int soglia = scanner.nextInt();
        serra1.getColtivazioni().stream().filter(c -> {
            try {
                return c.getStato().equalsIgnoreCase("Attiva") && c.calcolaProduttivita() > soglia;
            } catch (ProduttivitaNonCalcolabileException e) {
                System.out.println(e.getMessage());
            }
            return false;
        }). forEach(System.out::println);


        for(Coltivazione c : serra1.getColtivazioni()) {
            int i = random.nextInt(serra1.getColtivazioni().size());
            if(!c.equals(serra1.getColtivazioni().get(i))) {
                try {
                    if(c.calcolaProduttivita() < serra1.getColtivazioni().get(i).calcolaProduttivita()) {
                        c.setStato("Estinta");
                    } else if(serra1.getColtivazioni().get(i).calcolaProduttivita() < c.calcolaProduttivita()) {
                        serra1.getColtivazioni().get(i).setStato("Estinta");
                    }
                } catch (ProduttivitaNonCalcolabileException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    public static void generaRandomicamente(Random random, List<Coltivazione> coltivazioni) {
        LocalDate start = LocalDate.of(2020, 4, 1);
        LocalDate end = LocalDate.of(2020, 6, 30);
        long giorni = ChronoUnit.DAYS.between(start, end);
        long casuale = random.nextLong(giorni + 1);
        LocalDate data = start.plusDays(casuale);
        String[] stato = {"Attiva", "In manutenzione", "Raccolta", "Estinta"};
        String[] colore ={"Rosso", "Giallo", "Blu", "Viola"};

        for(int i = 0; i < 10; i++) {
            switch(random.nextInt(2)) {
                case 0 -> {
                    ColtivazioneFrutto frutto = new ColtivazioneFrutto("A" + (random.nextInt(100000 - 79999 + 1) + 79999), "Nome" + i, data, 2.5 + (100.5 - 2.5) * random.nextDouble(), stato[random.nextInt(stato.length)], random.nextInt(1000) + 1, colore[random.nextInt(colore.length)]);
                    coltivazioni.add(frutto);
                } case 1 -> {
                    ColtivazioneFoglia foglia = new ColtivazioneFoglia("B" + (random.nextInt(100000 - 79999 + 1) + 79999), "Nome" + i, data, 1.5 + (10.5 - 1.5) * random.nextDouble(), stato[random.nextInt(stato.length)], random.nextInt(1000) + 1, random.nextBoolean());
                    coltivazioni.add(foglia);
                }
            }
        }
    }
}