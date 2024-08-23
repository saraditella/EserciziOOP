import controller.Romanzo;
import controller.Saggio;
import exceptions.LibroDuplicatoException;
import exceptions.PopolaritaNonCalcolabileException;
import logic.Biblioteca;

import java.io.IOException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca("Hogwards", 200);
        Scanner scanner = new Scanner(System.in);
        try {
            aggiungiLibriDaTastiera(biblioteca, scanner);
        } catch (LibroDuplicatoException e) {
            System.err.println(e.getMessage());
        }
        try {
            biblioteca.salvaSuFile("libri.dat");
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }

        Biblioteca bibliotecaCaricata = null;
        try {
            bibliotecaCaricata.caricaDaFile("libri.dat");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println(e.getMessage());
        }
        System.out.println("Inserisci una soglia dalla quale in poi consideri un libro popolare: ");
        int soglia = Integer.parseInt(scanner.nextLine());
        bibliotecaCaricata.filtraLibri(l-> {
            try {
                return l.calcolaPopolarita() > soglia;
            } catch (PopolaritaNonCalcolabileException e) {
                System.out.println(e.getMessage());
            }
            return false;
        }).forEach(System.out::println);
    }

        public static void aggiungiLibriDaTastiera(Biblioteca biblioteca, Scanner scanner) {
        System.out.println("Inserisci 3 romanzi: ");
        for(int i = 0; i < 3; i++) {
            System.out.println("Inserisci il codice IBSN: ");
            int codice = Integer.parseInt(scanner.nextLine());

            System.out.println("Inserisci il titolo: ");
            String titolo = scanner.nextLine();

            System.out.println("Inserisci l'autore: ");
            String autore = scanner.nextLine();

            System.out.println("Inserisci il numero delle pagine ");
            int numeroPagine = Integer.parseInt(scanner.nextLine());

            System.out.println("Inserisci lo stato: ");
            String stato = scanner.nextLine();

            System.out.println("Inserisci il genere: ");
            String genere = scanner.nextLine();

            Romanzo romanzo = new Romanzo(codice, titolo, autore, numeroPagine, stato, genere);
            biblioteca.aggiungiLibro(romanzo);
        }

        System.out.println("Inserisci 3 saggi: ");
        for(int j = 0; j < 3; j++) {
            System.out.println("Inserisci il codice IBSN: ");
            int codice = Integer.parseInt(scanner.nextLine());

            System.out.println("Inserisci il titolo: ");
            String titolo = scanner.nextLine();

            System.out.println("Inserisci l'autore: ");
            String autore = scanner.nextLine();

            System.out.println("Inserisci il numero delle pagine ");
            int numeroPagine = Integer.parseInt(scanner.nextLine());

            System.out.println("Inserisci lo stato: ");
            String stato = scanner.nextLine();

            System.out.println("Inserisci l'ambito: ");
            String ambito = scanner.nextLine();

            Saggio saggio = new Saggio(codice, titolo, autore, numeroPagine, stato, ambito);
            biblioteca.aggiungiLibro(saggio);
        }
    }
}