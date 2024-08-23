import controller.Autobus;
import controller.MezzoUrbano;
import controller.Tram;
import exceptions.EfficienzaNonCalcolabileException;
import logic.GestoreTrasporti;

import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<MezzoUrbano> mezzi = new ArrayList<>();
        generaMezzi(mezzi);
        GestoreTrasporti gestoreTrasporti = new GestoreTrasporti("Trenitalia", 200);
        gestoreTrasporti.setMezzi(mezzi);
        Scanner scanner = new Scanner(System.in);
        System.err.println("Inserisci una soglia sopra la quale reputi efficiente un mezzo di trasporto");
        int soglia = Integer.parseInt(scanner.nextLine());

        try {
            gestoreTrasporti.salvaSuFileTesto("mezzi.txt");
        } catch (IOException e) {
            System.err.println("Impossibile salvare i mezzi su file");
        }
        List<MezzoUrbano> mezziCaricati = new ArrayList<>();
        try {
             mezziCaricati = GestoreTrasporti.caricaDaFileTesto("mezzi.txt");
        } catch (IOException e) {
            System.err.println("Impossibile caricare i mezzi da file");
        }
        gestoreTrasporti.setMezzi(mezziCaricati);
        for(MezzoUrbano mezzoUrbano : mezziCaricati) {
            if(mezzoUrbano.getStato().equalsIgnoreCase("In servizio")) {
                gestoreTrasporti.getMezzi().stream().filter(m-> {
                    try {
                        return m.calcolaEfficienza() > soglia;
                    } catch (EfficienzaNonCalcolabileException e) {
                        System.err.println(e.getMessage());
                    }
                    return false;
                }).forEach(m->System.out.println(m.toString()));
            }
        }

        
    }

    public static void generaMezzi(List<MezzoUrbano> mezzi) {
        Random rand = new Random();
        LocalDate start = LocalDate.of(2018, 1, 1);
        LocalDate end = LocalDate.of(2018, 3, 31);
        long giorni = ChronoUnit.DAYS.between(start, end);
        long randomDay = rand.nextLong(giorni + 1);
        LocalDate data = start.plusDays(randomDay);
        String[] stato = {"In servizio", "Fuori servizio", "In manutenzione"};

        for(int i = 0; i < 10; i++) {
            switch(rand.nextInt(2)) {
                case 0 -> {
                    Autobus autobus = new Autobus( i, rand.nextInt(40) + 1, data, stato[rand.nextInt(stato.length)], rand.nextInt(200));
                    mezzi.add(autobus);
                }
                case 1 -> {
                    Tram tram = new Tram( i, rand.nextInt(40) + 1, data, stato[rand.nextInt(stato.length)], rand.nextInt(10) + 1);
                    mezzi.add(tram);
                }
            }
        }
    }
}