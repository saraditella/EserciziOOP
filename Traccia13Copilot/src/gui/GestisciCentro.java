package gui;

import controller.ColoniaAmbientale;
import controller.ColoniaBio;
import controller.ColoniaIndustriale;
import logic.CentroBiotecnologico;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Random;

public class GestisciCentro extends JFrame{
    private JButton generaButton;
    private JTextField numeroField;
    private JTextArea outputArea;
    private JTextField codiceField;
    private JButton cercaButton;
    private JPanel mainPanel;
    private CentroBiotecnologico centroBiotecnologico;

    public GestisciCentro() {
        centroBiotecnologico = new CentroBiotecnologico("Centro", 200);
        this.setContentPane(mainPanel);
        this.setTitle("Gestisci Centro");
        this.setLocationRelativeTo(null);
        this.setSize(600, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        generaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random rand = new Random();
                int numero = Integer.parseInt(numeroField.getText());
                LocalDate start = LocalDate.of(2020, 1, 1);
                LocalDate end = LocalDate.of(2020, 2, 20);
                long giorni = ChronoUnit.DAYS.between(start, end);
                long casuale = rand.nextLong(giorni + 1);
                LocalDate data = start.plusDays(casuale);
                String stato[] = {"Attiva", "In sviluppo", "Terminata", "Sospesa"}

                try {
                    for (int i = 0; i < numero; i++) {
                        switch (rand.nextInt(2)) {
                            case 0 -> {
                                ColoniaAmbientale a = new ColoniaAmbientale("A" + rand.nextInt(1000), "Nome" + i, data, rand.nextInt(10) + 1, stato[rand.nextInt(stato.length)], rand.nextInt(10) + 1, "Tipo" + i);
                                centroBiotecnologico.aggiungiColonia(a);
                            }
                            case 1 -> {
                                ColoniaIndustriale in = new ColoniaIndustriale("B" + rand.nextInt(1000), "Nome" + i, data, rand.nextInt(10) + 1, stato[rand.nextInt(stato.length)], rand.nextInt(10) + 1, rand.nextBoolean());
                                centroBiotecnologico.aggiungiColonia(in);
                            }
                        }
                    }
                    outputArea.setText("Colonia generata con successo");
                } catch(RuntimeException ex) {
                    outputArea.setText("Impossibile generare colonia");
                }
            }
        });
        cercaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codice = codiceField.getText();
                ColoniaBio coloniaBio = centroBiotecnologico.cercaColonia(codice);
                if(coloniaBio instanceof ColoniaAmbientale a) {
                    outputArea.setText(a.toString());
                } else if(coloniaBio instanceof  ColoniaIndustriale i) {
                    outputArea.setText(i.toString());
                } else {
                    outputArea.setText("Non è stata trovata nessuna colonia con questo codice nel centro");
                }
            }
        });
    }
}
