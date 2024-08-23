import controller.Treno;
import controller.TrenoMerci;
import controller.TrenoPasseggeri;
import exceptions.EfficienzaNonCalcolabileException;
import exceptions.TrenoDuplicatoException;
import logic.GestoreTreni;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestoreTreni gestoreTreni = new GestoreTreni("Trenitalia", 200);
        System.out.println("Inserisci 3 treni passeggeri");
        for(int i = 0; i < 3; i++) {
            inserisciTrenoDaTastiera(gestoreTreni, scanner);
        }

        System.out.println("Inserisci 3 treni merci");
        for(int i = 0; i < 3; i++) {
            inserisciTrenoDaTastiera(gestoreTreni, scanner);
        }

        System.out.println("Dimmi una soglia di efficienza sopra la quale vuoi visualizzare certi treni: ");
        double soglia = Double.parseDouble(scanner.nextLine());

        try {
            gestoreTreni.salvaTreni("treni.dat");
        } catch (IOException e) {
            System.err.println("Impossibile salvare nel file i treni");
        }

        GestoreTreni gestoreTreniCaricati = new GestoreTreni("Trenitalia Backup", 200);
        try {
            gestoreTreniCaricati.caricaTreni("treni.dat");
        } catch (ClassNotFoundException | IOException e) {
            System.err.println("Impossibile caricare dal file i treni");
        }
            List<Treno> treniFiltrati = gestoreTreniCaricati.filtraTreni(treno -> {
                try {
                    return treno.getStato().equalsIgnoreCase("In viaggio") && treno.calcolaEfficienza() > soglia;
                } catch (EfficienzaNonCalcolabileException e) {
                    System.err.println(e.getMessage());
                }
                return false;
            });
        treniFiltrati.forEach(System.out::println);
    }

    public static void inserisciTrenoDaTastiera(GestoreTreni gestoreTreni, Scanner scanner) {


        System.out.println("Inserisci tipo treno (1 = Passeggeri, 2 = merci): ");
        int tipo = Integer.parseInt(scanner.nextLine());

        System.out.println("Codice treno: ");
        int codice = Integer.parseInt(scanner.nextLine());

        System.out.println("Destinazione: ");
        String destinazione = scanner.nextLine();

        System.out.println("Km totali: ");
        int kmTotali = Integer.parseInt(scanner.nextLine());

        System.out.println("Stato (In deposito, In viaggio, Arrivato, Annullato)");
        String stato = scanner.nextLine();

        Treno nuovoTreno = null;
        if(tipo == 1) {
            System.out.println("Numero passeggeri: ");
            int numeroPasseggeri = Integer.parseInt(scanner.nextLine());
            nuovoTreno = new TrenoPasseggeri(codice, destinazione, kmTotali, stato, numeroPasseggeri);
        } else if(tipo == 2) {
            System.out.println("Tonnellate di carico: ");
            int tonnellateCarico = Integer.parseInt(scanner.nextLine());
            nuovoTreno = new TrenoMerci(codice, destinazione, kmTotali, stato, tonnellateCarico);
        } else {
            System.out.println("Tipo non valido");
            return;
        }

        try{
            gestoreTreni.aggiungiTreno(nuovoTreno);
            System.out.println("Treno aggiunto con successo");
        } catch(TrenoDuplicatoException e) {
            System.out.println("Errore: " + e.getMessage());
        }

    }
}
