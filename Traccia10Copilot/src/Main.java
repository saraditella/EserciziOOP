import controller.DistributoreAutomatico;
import controller.DistributoreBevande;
import controller.DistributoreSnack;
import exceptions.EfficienzaNonCalcolabileException;
import logic.ReteDistributori;

import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        List<DistributoreAutomatico> lista = new ArrayList<>();
        generaCasualmente(rand, lista);
        ReteDistributori rete = new ReteDistributori("Catena", 200);
        rete.setDistributori(lista);
        try {
            rete.salvaSuFileTesto("distributori.txt");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        List<DistributoreAutomatico> listaCaricata = new ArrayList<>();
        try {
           listaCaricata = ReteDistributori.caricaDaFileTesto("distributori.txt");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        ReteDistributori rete2 = new ReteDistributori("Catena2", 200);
        rete2.setDistributori(listaCaricata);
        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserisci una soglia entro la quale ritieni ci sia una giusta efficienza");
        int soglia = Integer.parseInt(scanner.nextLine());
        rete2.getDistributori().stream().filter(p -> {
            try {
                return p.calcolaEfficienza() > soglia;
            } catch (EfficienzaNonCalcolabileException e) {
                throw new RuntimeException(e);
            }
        }).forEach(System.out::println);

        for(DistributoreAutomatico d : rete2.getDistributori()) {
            int i = rand.nextInt(rete2.getDistributori().size());
            DistributoreAutomatico altro = rete2.getDistributori().get(i);
            if(!d.equals(altro)){
                try {
                    if(d.calcolaEfficienza() < altro.calcolaEfficienza()) {
                        d.setStato("Disattivato");
                    } else if(altro.calcolaEfficienza() < d.calcolaEfficienza()) {
                        altro.setStato("Disattivato");
                    }
                } catch (EfficienzaNonCalcolabileException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public static void generaCasualmente(Random rand, List<DistributoreAutomatico> lista) {
        LocalDate start = LocalDate.of(2020, 3, 1);
        LocalDate end = LocalDate.of(2020, 5, 30);
        long giorni = ChronoUnit.DAYS.between(start, end);
        long casuale = rand.nextLong(giorni + 1);
        LocalDate data = start.plusDays(casuale);

        String[] stato = {"Attivo", "In manutenzione", "Disattivato"};

        for(int i = 0; i < 10; i++) {
            switch (rand.nextInt(2)) {
                case 0 -> {
                    DistributoreBevande b = new DistributoreBevande("A" + (rand.nextInt(100000 - 9999 + 1) + 9999), "Localizzazione" + i, data, stato[rand.nextInt(stato.length)], rand.nextInt(100), 1.5 + (10.5 - 1.5) * rand.nextDouble());
                    lista.add(b);
                }
                case 1 -> {
                    DistributoreSnack s = new DistributoreSnack("B" + (rand.nextInt(100000 - 9999 + 1) + 9999), "Localizzazione" + i, data, stato[rand.nextInt(stato.length)], rand.nextInt(100), "Tipo" + i);
                    lista.add(s);
                }
            }
        }
    }
}