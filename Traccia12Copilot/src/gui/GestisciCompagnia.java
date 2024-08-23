package gui;

import controller.Commedia;
import controller.Spettacolo;
import controller.Tragedia;
import logic.CompagniaTeatrale;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Random;

public class GestisciCompagnia extends JFrame {
    private JPanel mainPanel;
    private JTextField numeroField;
    private JButton generaButton;
    private JTextField codiceField;
    private JButton cercaButton;
    private JTextArea outputArea;
    private CompagniaTeatrale compagniaTeatrale;

    public GestisciCompagnia() {
        compagniaTeatrale = new CompagniaTeatrale("Compagnia", 200);
        this.setContentPane(mainPanel);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
        this.setTitle("Gestione compagnia");

        generaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               int numero = Integer.parseInt(numeroField.getText());
                Random rand = new Random();
                LocalDate start = LocalDate.of(2020, 3, 1);
                LocalDate end = LocalDate.of(2020, 5, 20);
                long giorni = ChronoUnit.DAYS.between(start, end);
                long casuale = rand.nextLong(giorni + 1);
                LocalDate data = start.plusDays(casuale);

                String[] stato = {"Programmato", "In tournée", "Concluso", "Annullato"};

                try {
                    for (int i = 0; i < numero; i++) {
                        switch (rand.nextInt(2)) {
                            case 0 -> {
                                Commedia c = new Commedia("A" + (rand.nextInt(10000 - 9888 + 1) + 9888), "Titolo" + i, data, rand.nextInt(90 - 30 + 1) + 1, stato[rand.nextInt(stato.length)], rand.nextInt(3) + 1, "Genere" + i);
                                compagniaTeatrale.aggiungiSpettacolo(c);
                            }
                            case 1 -> {
                                Tragedia t = new Tragedia("B" + (rand.nextInt(10000 - 9888 + 1) + 9888), "Titolo" + i, data, rand.nextInt(90 - 30 + 1) + 1, stato[rand.nextInt(stato.length)], rand.nextInt(10) + 1, rand.nextBoolean());
                                compagniaTeatrale.aggiungiSpettacolo(t);
                            }
                        }
                    }
                    outputArea.setText("Generati con successo " + numero + "spettacoli");
                } catch (RuntimeException ex) {
                    outputArea.setText("Impossibile generare spettacoli");
                }
            }
        });
        cercaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               String codice = codiceField.getText();
                Spettacolo s = compagniaTeatrale.cercaSpettacolo(codice);
                if(s instanceof Commedia c) {
                    outputArea.append(c.toString());
                } else if(s instanceof  Tragedia t) {
                    outputArea.append(t.toString());
                } else {
                    outputArea.append("Nessuno spettacolo con questo codice trovato tra gli spettacoli della compagnia");
                }
            }
        });
    }

    public static void main(String[] arg) {
        GestisciCompagnia gestisciCompagnia = new GestisciCompagnia();
        gestisciCompagnia.setVisible(true);
    }
}
