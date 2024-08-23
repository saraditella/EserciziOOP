import controller.CacciatorPediniere;
import controller.Portaerei;
import controller.UnitaNavale;
import exceptions.PotenzaNonCalcolabileException;
import logic.GestoreFlotta;

import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        GestoreFlotta gestoreFlotta = new GestoreFlotta("Gestore", 200);
        List<UnitaNavale> unitaNavales = new ArrayList<>();
        generaCasualmente(random, unitaNavales);
        gestoreFlotta.setFlotta(unitaNavales);
        try {
            gestoreFlotta.salvaSuFileTesto("flotta.txt");
        } catch (IOException e) {
            System.err.println("Impossibile salvare su file");
        }

        List<UnitaNavale> listaCaricata = new ArrayList<>();
        try {
            listaCaricata = GestoreFlotta.caricaDaFileTesto("flotta.txt");
        } catch (IOException e) {
            System.err.println("Impossibile caricare da file");
        }

        Scanner scanner = new Scanner(System.in);
        int soglia = scanner.nextInt();

        gestoreFlotta.setFlotta(listaCaricata);
        gestoreFlotta.getFlotta().stream().filter(f -> {
            try {
                return f.calcolaPotenza() > soglia;
            } catch (PotenzaNonCalcolabileException e) {
                throw new RuntimeException(e);
            }
        }).forEach(System.out::println);

        for(UnitaNavale u : gestoreFlotta.getFlotta()) {
            int i = random.nextInt(gestoreFlotta.getFlotta().size());
            try {
                double potenzaAltro = gestoreFlotta.getFlotta().get(i).calcolaPotenza();

                if(u.calcolaPotenza() < potenzaAltro) {
                        u.setStato("Ritirata");
                } else if(potenzaAltro < u.calcolaPotenza()) {
                    gestoreFlotta.getFlotta().get(i).setStato("Ritirata");
                }
            } catch (PotenzaNonCalcolabileException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void generaCasualmente(Random random, List<UnitaNavale> lista) {
        LocalDate start = LocalDate.of(2025, 1, 1);
        LocalDate end = LocalDate.of(2025, 3, 31);
        long giorni = ChronoUnit.DAYS.between(start, end);
        long randomDay = random.nextLong(giorni + 1);
        LocalDate data = start.plusDays(randomDay);

        String[] stato = {"Operativa", "Manutenzione", "Ritirata"};

        for(int i = 0; i < 10; i++) {
            switch (random.nextInt(2)) {
                case 0 -> {
                    CacciatorPediniere c = new CacciatorPediniere("A" + random.nextInt(10000 - 8000 + 1) + 8000, "Flotta" + i, data, stato[random.nextInt(stato.length)], random.nextInt(1000 - 100 + 1) + 100, random.nextDouble() * 100.5 - 20.5);
                    lista.add(c);
                }
                case 1 -> {
                    Portaerei p = new Portaerei("B" + random.nextInt(10000 - 8000 + 1) + 8000, "Flotta" + i, data, stato[random.nextInt(stato.length)], random.nextInt(50 - 10 + 1) + 10, random.nextDouble() * 100.5 - 20.5);
                    lista.add(p);
                }
            }
        }
    }
}