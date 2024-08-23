package gui;

import controller.Pianta;
import controller.PiantaAromatica;
import controller.PiantaOrnamentale;
import logic.CentroBotanico;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public class GestisciPiante extends JFrame{
    private JPanel mainPanel;
    private JButton generaButton;
    private JTextArea outputArea;
    private JTextField codiceField;
    private JButton cercaButton;
    private JLabel generaLabel;
    private JTextField generaField;
    private JLabel codiceLabel;
    private CentroBotanico centroBotanico;

    public GestisciPiante() {
        this.setContentPane(mainPanel);
        this.setTitle("Gestisci piante");
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(600, 400);
        centroBotanico = new CentroBotanico("Fiori e piante", 200);

        generaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int numero = Integer.parseInt(generaField.getText());
                Random random = new Random();
                LocalDate start = LocalDate.of(2022, 3, 1);
                LocalDate end = LocalDate.of(2022, 5, 30);
                long giorni = ChronoUnit.DAYS.between(start, end);
                long randomDay = random.nextLong(giorni + 1);
                LocalDate data = start.plusDays(randomDay);
                String[] stato = {"In crescita", "Fiorita", "Potata", "Secca"};

                try {
                    for (int i = 0; i < numero; i++) {
                        switch (random.nextInt(2)) {
                            case 0 -> {
                                PiantaAromatica p = new PiantaAromatica("A" + random.nextInt(10000 - 999 + 1) + 999, "NomeComune" + i, data, random.nextInt(10) + 1, stato[random.nextInt(stato.length)], random.nextInt(10) + 1, random.nextBoolean());
                                centroBotanico.aggiungiPianta(p);
                            }
                            case 1 -> {
                                PiantaOrnamentale o = new PiantaOrnamentale("B" + random.nextInt(10000 - 999 + 1) + 999, "NomeComune" + i, data, random.nextInt(10) + 1, stato[random.nextInt(stato.length)], "Colore" + i, random.nextInt(4));
                                centroBotanico.aggiungiPianta(o);
                            }
                        }
                    }
                    outputArea.setText("Piante generate con successo");
                } catch (RuntimeException ex) {
                    outputArea.setText("Impossibile generare le piante");
                }
            }
        });

        cercaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codice = codiceField.getText();
                Pianta p = centroBotanico.cercaPianta(codice);
                if(p instanceof PiantaAromatica a) {
                    outputArea.append(a.toString());
                } else if(p instanceof PiantaOrnamentale o) {
                    outputArea.append(o.toString());
                } else {
                    outputArea.append("Nessuna pianta trovata con codice: " + p.getCodicePianta());
                }
            }
        });
    }
}
