package gui;

import controller.BiciElettrica;
import controller.BiciMeccanica;
import controller.BiciclettaCondivisa;
import logic.GestoreBici;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Random;

public class GestisciBici extends JFrame{
    private JPanel mainPanel;
    private JTextField numeroField;
    private JButton generaButton;
    private JTextArea textArea;
    private JTextField codiceField;
    private JButton cercaButton;
    private JLabel numeroLabel;
    private JLabel codiceLabel;
    private GestoreBici gestoreBici;

    public GestisciBici() {
        gestoreBici = new GestoreBici("Azienda", 200);
        this.setContentPane(mainPanel);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setSize(600, 400);
        this.setTitle("Gestisci bici");

        generaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();
                String[] stato = {"Disponibile", "In uso", "Guasta"};
               int numero = Integer.parseInt(numeroField.getText().trim());
               try {
                   if (numero > 0) {
                       for (int i = 0; i < numero; i++) {
                           LocalDate start = LocalDate.of(2022, 2, 5);
                           LocalDate end = LocalDate.of(2022, 3, 14);
                           long giorni = ChronoUnit.DAYS.between(start, end);
                           long casuale = random.nextLong(giorni + 1);
                           LocalDate data = start.plusDays(casuale);

                           switch (random.nextInt(2)) {
                               case 0 -> {
                                   BiciMeccanica m = new BiciMeccanica("A" + (random.nextInt(10000 - 999 + 1) + 999), "Stazione" + i, data, stato[random.nextInt(stato.length)], random.nextInt(10) + 1);
                                   gestoreBici.aggiungiBici(m);
                               }
                               case 1 -> {
                                   BiciElettrica el = new BiciElettrica("B" + (random.nextInt(10000 - 999 + 1) + 999), "Stazione" + i, data, stato[random.nextInt(stato.length)], random.nextInt(10) + 1);
                                   gestoreBici.aggiungiBici(el);
                               }
                           }
                           textArea.setText("Generate " + numero + " bici con successo");
                       }
                   } else {
                       textArea.setText("Inserisci un numero valido");
                   }

               } catch (RuntimeException ex) {
                   textArea.setText("Impossibile generare bici");
               }

            }
        });

        cercaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codice = codiceField.getText().trim();
                BiciclettaCondivisa b = gestoreBici.cercaBici(codice);
                if(b instanceof BiciMeccanica m) {
                    textArea.append(m.toString());
                } else if(b instanceof BiciElettrica el) {
                    textArea.append(el.toString());
                } else {
                    textArea.append("Impossibile trovare bici con questo codice");
                }
            }
        });
    }
}
