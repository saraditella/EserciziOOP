package gui;

import controller.DistributoreAutomatico;
import controller.DistributoreBevande;
import controller.DistributoreSnack;
import logic.ReteDistributori;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public class GestisciRete extends JFrame{
    private JPanel mainPanel;
    private JTextField numeroField;
    private JButton generaButton;
    private JTextField idField;
    private JButton cercaButton;
    private JLabel numeroLabel;
    private JLabel idLabel;
    private JTextArea outputArea;
    private ReteDistributori rete;

    public GestisciRete() {
        this.setContentPane(mainPanel);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setSize(600, 400);
        this.setTitle("Gestisci rete");
        rete = new ReteDistributori("rete", 200);

        generaButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                int numero = Integer.parseInt(numeroField.getText());
                Random rand = new Random();

                LocalDate start = LocalDate.of(2020, 3, 1);
                LocalDate end = LocalDate.of(2020, 5, 30);
                long giorni = ChronoUnit.DAYS.between(start, end);
                long casuale = rand.nextLong(giorni + 1);
                LocalDate data = start.plusDays(casuale);

                String[] stato = {"Attivo", "In manutenzione", "Disattivato"};

                try {
                    for (int i = 0; i < 10; i++) {
                        switch (rand.nextInt(2)) {
                            case 0 -> {
                                DistributoreBevande b = new DistributoreBevande("A" + (rand.nextInt(100000 - 9999 + 1) + 9999), "Localizzazione" + i, data, stato[rand.nextInt(stato.length)], rand.nextInt(100), 1.5 + (10.5 - 1.5) * rand.nextDouble());
                                rete.aggiungiDistributore(b);
                            }
                            case 1 -> {
                                DistributoreSnack s = new DistributoreSnack("B" + (rand.nextInt(100000 - 9999 + 1) + 9999), "Localizzazione" + i, data, stato[rand.nextInt(stato.length)], rand.nextInt(100), "Tipo" + i);
                                rete.aggiungiDistributore(s);
                            }
                        }
                        outputArea.setText("Distributori generati con successo");
                    }
                } catch (RuntimeException ex) {
                    outputArea.setText("Impossibile generare i distributori");

                }
            }
        });


        cercaButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = idField.getText();
                DistributoreAutomatico d = rete.cercaDispositivo(id);
                if(d instanceof DistributoreBevande b) {
                    outputArea.append(b.toString());
                } else if(d instanceof DistributoreSnack s) {
                    outputArea.append(s.toString());
                } else {
                    outputArea.append("Non è stato trovato nessun distributore con questo id nella rete");
                }
            }
        });
    }
}
