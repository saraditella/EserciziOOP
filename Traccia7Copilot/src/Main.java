import controller.Pianta;
import controller.PiantaAromatica;
import controller.PiantaOrnamentale;
import exceptions.ValoreNonCalcolabileException;
import logic.CentroBotanico;

import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        List<Pianta> piante = new ArrayList<>();
        generaCasualmente(piante, random);
        CentroBotanico centroBotanico = new CentroBotanico("Fiori e piante", 200);
        centroBotanico.setPiante(piante);
        Scanner scanner = new Scanner(System.in);
        int soglia = scanner.nextInt();
        try {
            centroBotanico.salvaSuFileTesto("piante.txt");

            List<Pianta> pianteCaricate = CentroBotanico.caricaDaFileTesto("piante.txt");
            centroBotanico.setPiante(pianteCaricate);



        } catch (IOException e) {
            System.err.println(e.getMessage());
        }

        centroBotanico.getPiante().stream().filter(pianta -> {
            try {
                return pianta.calcolaValoreBotanico() > soglia;
            } catch (ValoreNonCalcolabileException e) {
                throw new RuntimeException(e);
            }
        }).forEach(System.out::println);

        for(Pianta pianta : piante) {
            int i = random.nextInt(centroBotanico.getPiante().size());
            if(pianta.equals(centroBotanico.getPiante().get(i))) {
                try {
                    if(pianta.calcolaValoreBotanico() < centroBotanico.getPiante().get(i).calcolaValoreBotanico()) {
                        pianta.setStato("Potata");
                    } else if(centroBotanico.getPiante().get(i).calcolaValoreBotanico() < pianta.calcolaValoreBotanico()) {
                        centroBotanico.getPiante().get(i).setStato("Potata");
                    }
                } catch (ValoreNonCalcolabileException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public static void generaCasualmente(List<Pianta> lista, Random random) {
        LocalDate start = LocalDate.of(2022, 3, 1);
        LocalDate end = LocalDate.of(2022, 5, 30);
        long giorni = ChronoUnit.DAYS.between(start, end);
        long randomDay = random.nextLong(giorni + 1);
        LocalDate data = start.plusDays(randomDay);
        String[] stato = {"In crescita", "Fiorita", "Potata", "Secca"};

        for(int i = 0; i < 10; i++) {
            switch (random.nextInt(2)) {
                case 0 -> {
                    PiantaAromatica p = new PiantaAromatica("A" + random.nextInt(10000 - 999 + 1) + 999, "NomeComune" + i, data, random.nextInt(10) + 1, stato[random.nextInt(stato.length)], random.nextInt(10) + 1, random.nextBoolean());
                    lista.add(p);
                }
                case 1 -> {
                    PiantaOrnamentale o = new PiantaOrnamentale("B" + random.nextInt(10000 - 999 + 1) + 999, "NomeComune" + i, data, random.nextInt(10) + 1, stato[random.nextInt(stato.length)], "Colore" + i, random.nextInt(4));
                    lista.add(o);
                }
            }
        }
    }
}