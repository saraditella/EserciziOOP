import controller.AnimaleSelvatico;
import controller.Mammifero;
import controller.Uccello;
import exceptions.RecuperabilitaNonCalcolabileException;
import logic.RifugioAnimali;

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
        List<AnimaleSelvatico> animaliSelvatici = generaCasualmente(random);
        RifugioAnimali rifugio = new RifugioAnimali("Cane Amico", 200);
        rifugio.setAnimali(animaliSelvatici);
        Scanner scanner = new Scanner(System.in);
        int soglia = scanner.nextInt();

        try {
            rifugio.salvaFileTesto("rifugio.txt");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        for(AnimaleSelvatico animaleSelvatico : rifugio.getAnimali()) {
            int i = random.nextInt(rifugio.getAnimali().size());
            try {
                if(rifugio.getAnimali().get(i).calcolaRecuperabilita() < animaleSelvatico.calcolaRecuperabilita()) {
                    rifugio.getAnimali().get(i).setStato("Rilasciato");
                } else {
                    animaleSelvatico.setStato("Rilasciato");
                }
            } catch (RecuperabilitaNonCalcolabileException e) {
                throw new RuntimeException(e);
            }
        }

    }

    public static List<AnimaleSelvatico> generaCasualmente(Random random) {
        List<AnimaleSelvatico> animali = new ArrayList<>();
        LocalDate start = LocalDate.of(2020, 2, 1);
        LocalDate end = LocalDate.of(2020, 4, 30);
        long giorni = ChronoUnit.DAYS.between(start, end);
        long randomDay = random.nextLong(giorni + 1);
        LocalDate data = start.plusDays(randomDay);
        Integer[] zampe = {2, 4, 6, 8};

        String[] stato = {"Accolto", "In cura", "Rilasciato", "Deceduto"};
        for(int i = 0; i < 10; i++) {
            switch(random.nextInt(2)) {
                case 0 -> {
                    Mammifero m = new Mammifero("A" + (random.nextInt(2000 - 1000 + 1) + 1000), "Specie" + random.nextInt(100), data, (random.nextInt(190000) + 1), stato[random.nextInt(stato.length)], zampe[random.nextInt(zampe.length)], random.nextBoolean());
                    animali.add(m);
                }
                case 1 -> {
                    Uccello u = new Uccello("A" + (random.nextInt(2000 - 1000 + 1) + 1000), "Specie" + random.nextInt(100), data, (random.nextInt(100) + 1), stato[random.nextInt(stato.length)], random.nextDouble() * 3.7 - 0.1, random.nextBoolean());
                    animali.add(u);
                }
            }
        }
        return animali;
    }

}