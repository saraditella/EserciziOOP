package gui;

import controller.SalaConferenze;
import controller.SalaEventi;
import controller.SalaRiunioni;
import logic.GestoreSale;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Random;

public class GestisciSale extends JFrame {
    private JPanel mainPanel;
    private JTextField numeroField;
    private JButton generaButton;
    private JTextArea textArea;
    private JTextField codiceField;
    private JButton cercaButton;
    private JLabel numeroLabel;
    private JLabel codiceLabel;
    private GestoreSale gestoreSale;

    public GestisciSale() {
        gestoreSale = new GestoreSale("Gestore", 200);
        this.setContentPane(mainPanel);
        this.setTitle("Gestisci Sale");
        this.setSize(600, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        generaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();
                String[] stato = {"Disponibile", "Prenotata", "Non utilizzabile"};
                try{
                    int numero = Integer.parseInt(numeroField.getText().trim());
                    if(numero > 0) {
                        for(int i = 0; i < numero; i++) {
                            LocalDate start = LocalDate.of(2021, 2, 5);
                            LocalDate end = LocalDate.of(2021, 3, 14);
                            long giorni = ChronoUnit.DAYS.between(start, end);
                            long casuale = random.nextLong(giorni + 1);
                            LocalDate data = start.plusDays(casuale);

                            switch (random.nextInt(2)) {
                                case 0 -> {
                                    SalaRiunioni r = new SalaRiunioni("A" + (random.nextInt(10000 - 999 + 1) + 999), "Luogo" + i, data, stato[random.nextInt(stato.length)], random.nextInt(10) + 1);
                                    gestoreSale.aggiungiSala(r);
                                }
                                case 1 -> {
                                    SalaEventi v = new SalaEventi("B" + (random.nextInt(10000 - 999 + 1) + 999), "Luogo" + i, data, stato[random.nextInt(stato.length)], random.nextInt(10) + 1);
                                    gestoreSale.aggiungiSala(v);
                                }
                            }
                        }
                    } else {
                        throw new NumberFormatException("Inserire un numero valido");
                    }
                    textArea.setText("Generate " + numero + " sale");
                } catch (RuntimeException ex) {
                    textArea.setText("Impossibile generare sale");
                }
            }
        });
        cercaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codice = codiceField.getText().trim();
                SalaConferenze c = gestoreSale.cercaSala(codice);
                if(c instanceof SalaRiunioni r) {
                    textArea.append(r.toString());
                } else if (c instanceof  SalaEventi v) {
                    textArea.append(v.toString());
                } else {
                    textArea.append("Non è stato trovata nessuna sala con questo codice");
                }
            }
        });
    }
}
