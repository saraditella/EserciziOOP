package gui;

import controller.SensoreAmbientale;
import controller.SensoreMeteo;
import controller.SensoreQualitaAria;
import logic.GestoreRete;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Random;

public class GestisciRete extends JFrame {
    private JTextField numeroField;
    private JButton generaButton;
    private JTextArea outputArea;
    private JTextField codiceField;
    private JButton cercaButton;
    private JPanel mainPanel;
    private JLabel numeroLabel;
    private JLabel codiceLabel;
    private GestoreRete gestoreRete;

    public GestisciRete() {
        gestoreRete = new GestoreRete("Gestore", 200);
        this.setTitle("Gestisci Rete");
        this.setSize(600, 400);
        this.setContentPane(mainPanel);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        generaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int numero = Integer.parseInt(numeroField.getText());
                Random random = new Random();
                LocalDate start = LocalDate.of(2022, 1, 1);
                LocalDate end = LocalDate.of(2022, 5, 31);
                long giorni = ChronoUnit.DAYS.between(start, end);
                long casuale = random.nextLong(giorni + 1);
                LocalDate data = start.plusDays(casuale);

                String[] stato = {"Attivo", "In calibrazione", "Guasto"};
                try{
                    for (int i = 0; i < numero; i++) {
                        switch(random.nextInt(2)) {
                            case 0 -> {
                                SensoreMeteo m = new SensoreMeteo("A" + (random.nextInt(10000 - 999 + 1) + 1), "Ubicazione" + i, data, stato[random.nextInt(stato.length)], random.nextInt(10) + 1 );
                                gestoreRete.aggiungiSensore(m);
                            }
                            case 1 -> {
                                SensoreQualitaAria q = new SensoreQualitaAria("B" + (random.nextInt(10000 - 999 + 1) + 1), "Ubicazione" + i, data, stato[random.nextInt(stato.length)], random.nextInt(10) + 1 );
                                gestoreRete.aggiungiSensore(q);
                            }
                        }
                    }
                    outputArea.setText("Generati " + numero + " sensori." );
                } catch (RuntimeException ex) {
                    outputArea.setText("Impossibile generare sensori");
                }
            }
        });
        cercaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codice = codiceField.getText();
                SensoreAmbientale s = gestoreRete.cercaSensore(codice);
                if(s instanceof SensoreMeteo m) {
                    outputArea.append(m.toString());
                } else if(s instanceof SensoreQualitaAria q) {
                    outputArea.append(q.toString());
                } else {
                    outputArea.append("Non è stato trovato nessun sensore con questo codice nella rete di sensori");
                }
            }
        });
    }

    public static void main(String[] arg) {
        GestisciRete gestisciRete = new GestisciRete();
        gestisciRete.setVisible(true);
    }
}
