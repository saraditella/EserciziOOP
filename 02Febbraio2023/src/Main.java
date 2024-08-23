import controller.Aeromobile;
import controller.Aeroplano;
import controller.Elicottero;
import exceptions.AereomobileDuplicatoException;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws AereomobileDuplicatoException {
        List<Aeromobile> aeromobili = new ArrayList<Aeromobile>();
        Scanner sc = new Scanner(System.in);

        while (aeromobili.size() < 5) {
            System.out.println("Inserisci il tipo di Aeromobile: ");
            String tipo = sc.nextLine();

            try {
                System.out.print("Inserisci la data dell'ultima revisione in formato YYYY-MM-DD: ");
                LocalDate dataUltimaRevisione = LocalDate.parse(sc.nextLine());

                System.out.print("Data prossimo volo (YYYY-MM-DD): ");
                LocalDate dataProssimo = LocalDate.parse(sc.nextLine());

                System.out.println("Inserisci il numero di passeggeri prenotati: ");
                int passeggeri = Integer.parseInt(sc.nextLine());

                Aeromobile a = null;
                if (tipo.equalsIgnoreCase("aeroplano")) {
                    System.out.print("Inserisci il modello: ");
                    String modello = sc.nextLine();
                    System.out.print("Inserisci il codice del volo: ");
                    String codice = sc.nextLine();
                    System.out.print("Inserisci il numero di città presenti nella rotta: ");
                    int numero = Integer.parseInt(sc.nextLine());
                    List<String> rotta = new ArrayList<String>();
                    for (int i = 0; i < numero; i++) {
                        System.out.print("Città " + (i + 1) + ": ");
                        rotta.add(sc.nextLine());
                    }
                    System.out.print("Dutata volo: ");
                    int durata = Integer.parseInt(sc.nextLine());
                    a = new Aeroplano(dataUltimaRevisione, dataProssimo, passeggeri, modello, codice, rotta, durata);
                } else if (tipo.equalsIgnoreCase("Elicottero")) {
                    System.out.print("Inserisci la destinazione: ");
                    String destinazione = sc.nextLine();
                    System.out.print("Inserisci il numero di destinazione: ");
                    String identificativoProprietario = sc.nextLine();
                    a = new Elicottero(dataUltimaRevisione, dataProssimo, passeggeri, destinazione, identificativoProprietario);
                } else {
                    System.out.println("Tipo di aeromobile non valido ");
                    continue;
                }

                if (aeromobili.equals(aeromobili)) {
                    throw new AereomobileDuplicatoException("Aeromobile già inserito");

                }

                aeromobili.add(a);
                System.out.println("Aeromobile aggiunto.\n");

            } catch (Exception e) {
                System.err.println("Errore: " + e.getMessage());
            }
        }
        System.out.print("Vuoi salvare gli aeromobili su file? (s/n): ");
        String risposta = sc.nextLine();
        if (risposta.equalsIgnoreCase("s")) {
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("aeromobili.dat"))) {
                out.writeObject(aeromobili);
                System.out.println("File salvato correttamente");
            } catch (IOException e) {
                System.out.println("Errore nel salvataggio: " + e.getMessage());
            }
        }
        sc.close();
    }
}