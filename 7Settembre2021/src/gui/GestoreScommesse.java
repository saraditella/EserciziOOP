package gui;

import controller.Scommessa;
import controller.ScommessaCalcistica;
import controller.ScommessaTris;
import logic.SistemaScommesse;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GestoreScommesse extends JFrame{
    private JButton generaButton;
    private JTextField scommesseField;
    private JTextArea outputArea;
    private JButton valutaButton;
    private JPanel mainPanel;
    private JLabel numeroScommesseLabel;
    private SistemaScommesse sistemaScommesse;

    public GestoreScommesse() {
        this.setContentPane(mainPanel);
        this.setLocationRelativeTo(null);
        this.setTitle("Gestore Scommesse");
        this.setSize(600, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        sistemaScommesse = new SistemaScommesse();
        Random rand = new Random();

        generaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int numero = Integer.parseInt(scommesseField.getText());
                Scommessa scommessa;

                LocalDate start = LocalDate.of(2025, 9, 1);
                LocalDate end = LocalDate.of(2026, 9, 1);
                long giorni = ChronoUnit.DAYS.between(start, end);


                String[] risultato = {"1", "X", "2"};
                String[] competizione = {"Serie A", "Serie B", "Serie C" , "Champions League", "Europa League", "Conference Leaque"};
                String[] tipologiaGara = {"Trotto", "Galoppo"};
                String[] tipoScommessa = {"Ordine esatto", "Qualsiasi posizione"};
                int numeroScommesseTris = 0;
                int numeroScommesseCalcistiche = 0;

                List<String> cavalli = new ArrayList<>();
                for(int i = 0; i < 6; i++) {
                    cavalli.add("Cavallo" + i);
                }

                for(int i = 0; i < numero; i++) {
                    long randomDay = rand.nextLong(giorni + 1);
                    LocalDate data = start.plusDays(randomDay);
                    switch(rand.nextInt(2)) {
                        case 0 -> {
                            scommessa = new ScommessaCalcistica("A" + rand.nextInt(10000) + "BC", rand.nextInt(1000-100 + 1) + 100, 1 + (100 - 1) * rand.nextDouble(), data, competizione[rand.nextInt(competizione.length)], "SquadraA" + i, "SquadraB" + i, risultato[rand.nextInt(risultato.length)]);
                            numeroScommesseCalcistiche++;
                            break;
                        }
                        case 1 -> {
                            scommessa = new ScommessaTris("B" + rand.nextInt(100000) +"CD", rand.nextInt(1000-100 + 1) + 100, 1 + (100 - 1) * rand.nextDouble(), data, tipologiaGara[rand.nextInt(tipologiaGara.length)], tipoScommessa[rand.nextInt(tipoScommessa.length)], cavalli);
                            numeroScommesseTris++;
                            break;
                        }
                        default -> throw new IllegalStateException("Unexpected value: " + rand.nextInt(2));
                    }
                    sistemaScommesse.aggiungiScommessa(scommessa);
                }
                outputArea.setText("");
                outputArea.append("Generate " + numero + " scommesse\n");
                outputArea.append(numeroScommesseCalcistiche + " Scommesse calcistiche\n");
                outputArea.append(numeroScommesseTris + " Scommesse ippiche\n\n");
            }
        });
        valutaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Scommessa vincitaMassima = sistemaScommesse.getMassimo();
                Scommessa vincitaMinima = sistemaScommesse.getMinimo();
                 outputArea.append("La scommessa che dà vincita massima è :\n " + vincitaMassima.toString() + "\n\n");
                 outputArea.append("La scommessa che dà vincita minima è :\n " + vincitaMinima.toString());
            }
        });
    }

    public static void main(String[] args) {
        GestoreScommesse gestoreScommesse = new GestoreScommesse();
        gestoreScommesse.setVisible(true);
    }
}
