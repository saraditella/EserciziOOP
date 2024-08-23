import controller.CreaturaAcquatica;
import controller.Mollusco;
import controller.Pesce;
import exceptions.AttrattivitaNonCalcolabileException;
import logic.Acquario;

import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        List<CreaturaAcquatica> lista = new ArrayList<>();
        generaCasualmente(rand, lista);
        Acquario acquario = new Acquario("Acquario di Genova", 200);
        acquario.setCreatureAcquatiche(lista);
        try {
            acquario.salvaSuFileTesto("creature.txt");
        } catch (IOException e) {
            System.err.println("Impossibile salvare le creature");
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserisci una soglia sopra la quale una creatura acquatica è attrattiva: ");
        int soglia = scanner.nextInt();

        try {
            List<CreaturaAcquatica> creatureCaricate = Acquario.caricaFileTesto("creature.txt");
            acquario.setCreatureAcquatiche(creatureCaricate);
            acquario.getCreatureAcquatiche().stream().filter(c -> {
                try {
                    return c.calcolaAttrattivita() > soglia;
                } catch (AttrattivitaNonCalcolabileException e) {
                    throw new RuntimeException(e);
                }
            }).forEach(System.out::println);
        } catch (IOException e) {
            System.err.println("Impossibile caricare le creature");
        }


        for(CreaturaAcquatica c : acquario.getCreatureAcquatiche()) {
            int i = rand.nextInt(acquario.getCreatureAcquatiche().size());
            try {
                if(c.calcolaAttrattivita() < acquario.getCreatureAcquatiche().get(i).calcolaAttrattivita()) {
                    c.setStato("Rilasciata");
                } else if(acquario.getCreatureAcquatiche().get(i).calcolaAttrattivita() < c.calcolaAttrattivita()) {
                    acquario.getCreatureAcquatiche().get(i).setStato("Rilasciata");
                }
            } catch (AttrattivitaNonCalcolabileException e) {
                System.err.println(e.getMessage());
            }
        }

    }

    public static void generaCasualmente(Random random, List<CreaturaAcquatica> lista) {
        LocalDate start = LocalDate.of(2020, 3, 1);
        LocalDate end = LocalDate.of(2020, 5, 30);
        long giorni = ChronoUnit.DAYS.between(start, end);
        long randomDay = random.nextLong(giorni + 1);
        LocalDate data = start.plusDays(randomDay);
        String[] stato = {"Esibita", "In cura", "Rilasciata", "Deceduta"};
        String[] tipoAcqua = {"Dolce", "Salata"};

        for(int i = 0; i < 10; i++) {
            switch(random.nextInt(2)) {
                case 0 -> {
                    Pesce pesce = new Pesce("A" + (random.nextInt(10000 - 999 + 1) + 999), "Specie" + i, data, random.nextDouble() * 10.5 - 0.5, stato[random.nextInt(stato.length)], tipoAcqua[random.nextInt(tipoAcqua.length)], random.nextDouble() * 20.5 - 5.5);
                    lista.add(pesce);
                }
                case 1 -> {
                    Mollusco mollusco = new Mollusco("B" + (random.nextInt(10000 - 999 + 1) + 999), "Specie" + i, data, random.nextDouble() * 10.5 - 0.5, stato[random.nextInt(stato.length)], random.nextInt(10 - 6 + 1) + 6, "Colorazione" + i);
                    lista.add(mollusco);
                }
            }
        }
    }
}