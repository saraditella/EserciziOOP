package gui;

import controller.DispositivoSmart;
import controller.SensoreTemperatura;
import controller.TelecameraSicurezza;
import logic.GestoreDispositivi;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public class GestisciDispositivi extends JFrame {
    private JPanel mainPanel;
    private JTextField numeroField;
    private JButton generaButton;
    private JTextField idField;
    private JButton cercaButton;
    private JLabel numeroLabel;
    private JTextArea outputArea;
    private GestoreDispositivi gestoreDispositivi;

    public GestisciDispositivi() {
        this.setTitle("Gestisci dispositivi");
        this.setContentPane(mainPanel);
        this.setSize(600, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        gestoreDispositivi = new GestoreDispositivi("Gestore", 200);

        generaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int numero = Integer.parseInt(numeroField.getText());
                Random random = new Random();

                String[] stato = {"Attivo", "In manutenzione", "Disattivato"};


                try {
                    for (int i = 0; i < numero; i++) {
                        LocalDate start = LocalDate.of(2025, 2, 5);
                        LocalDate end = LocalDate.of(2025, 3, 14);
                        long giorni = ChronoUnit.DAYS.between(start, end);
                        long casuale = random.nextLong(giorni + 1);
                        LocalDate data = start.plusDays(casuale);
                        switch (random.nextInt(2)) {
                            case 0 -> {
                                SensoreTemperatura s = new SensoreTemperatura("A" + (random.nextInt(2100 - 999) + 999), "Ambiente" + i, data, stato[random.nextInt(stato.length)], random.nextDouble() * 0.5);
                                gestoreDispositivi.aggiungiDispositivo(s);
                            }
                            case 1 -> {
                                TelecameraSicurezza t = new TelecameraSicurezza("B" + (random.nextInt(2100 - 999) + 999), "Ambiente" + i, data, stato[random.nextInt(stato.length)], random.nextInt(300));
                                gestoreDispositivi.aggiungiDispositivo(t);
                            }
                        }
                    }
                    outputArea.setText("Generati con successo " + numero + " dispositivi");
                } catch (RuntimeException ex) {
                    outputArea.setText("Impossibile generare i dispositivi");
                }
            }
        });
        cercaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = idField.getText();
                DispositivoSmart d = gestoreDispositivi.cercaDispositivo(id);
                if(d instanceof SensoreTemperatura s) {
                    outputArea.append(s.toString());
                } else if(d instanceof TelecameraSicurezza t) {
                    outputArea.append(t.toString());
                } else {
                    outputArea.append("Nessun dispositivo smart trovato con questo id");
                }
            }
        });
    }

    public static void main(String[] args) {
       GestisciDispositivi gestisciDispositivi = new GestisciDispositivi();
       gestisciDispositivi.setVisible(true);
    }
}
