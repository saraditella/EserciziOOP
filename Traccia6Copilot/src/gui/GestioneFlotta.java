package gui;

import controller.CacciatorPediniere;
import controller.Portaerei;
import controller.UnitaNavale;
import logic.GestoreFlotta;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public class GestioneFlotta extends JFrame {
    private JTextField numeroField;
    private JButton generaButton;
    private JTextArea outputArea;
    private JTextField idField;
    private JButton cercaButton;
    private JLabel inserisciLabel;
    private JLabel idLabel;
    private JPanel mainPanel;
    private GestoreFlotta gf;

    public GestioneFlotta() {
        this.setLocationRelativeTo(null);
        this.setContentPane(mainPanel);
        this.setTitle("Gestisci flotte");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(600, 400);
        gf = new GestoreFlotta("Gestore", 200);

        generaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();
                int numero = Integer.parseInt(numeroField.getText());
                LocalDate start = LocalDate.of(2025, 1, 1);
                LocalDate end = LocalDate.of(2025, 3, 31);
                long giorni = ChronoUnit.DAYS.between(start, end);
                long randomDay = random.nextLong(giorni + 1);
                LocalDate data = start.plusDays(randomDay);

                String[] stato = {"Operativa", "Manutenzione", "Ritirata"};

                try {
                    for(int i = 0; i < numero; i++) {
                        switch (random.nextInt(2)) {
                            case 0 -> {
                                CacciatorPediniere c = new CacciatorPediniere("A" + random.nextInt(10000 - 8000 + 1) + 8000, "Flotta" + i, data, stato[random.nextInt(stato.length)], random.nextInt(1000 - 100 + 1) + 100, random.nextDouble() * 100.5 - 20.5);
                                gf.aggiungiUnita(c);
                            }
                            case 1 -> {
                                Portaerei p = new Portaerei("B" + random.nextInt(10000 - 8000 + 1) + 8000, "Flotta" + i, data, stato[random.nextInt(stato.length)], random.nextInt(50 - 10 + 1) + 10, random.nextDouble() * 100.5 - 20.5);
                                gf.aggiungiUnita(p);
                            }
                        }
                    }
                    outputArea.setText("Aggiunte " + numero + " flotte con successo!");
                } catch (RuntimeException ex) {
                    outputArea.setText("Impossibile aggiungere le flotte al gestore");
                }
            }
        });

        cercaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = idField.getText();
                UnitaNavale unitaNavale = gf.cercaUnita(id);
                if(unitaNavale instanceof CacciatorPediniere c) {
                    outputArea.setText(c.toString());
                } else if (unitaNavale instanceof  Portaerei p) {
                    outputArea.setText(p.toString());
                } else {
                    outputArea.setText("Non è stata trovata nessuna flotta con questo id nel gestore");
                }
            }
        });
    }

    public static void main(String[] args) {
        GestioneFlotta gestioneFlotta = new GestioneFlotta();
        gestioneFlotta.setVisible(true);
    }
}
