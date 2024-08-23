package gui;

import controller.Coltivazione;
import controller.ColtivazioneFoglia;
import controller.ColtivazioneFrutto;
import logic.Serra;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public class GestisciSerra extends JFrame{
    private JTextField numeroField;
    private JButton generaButton;
    private JTextField idField;
    private JTextArea outputArea;
    private JLabel numeroLabel;
    private JLabel idLabel;
    private JPanel mainPanel;
    private JButton cercaButton;
    private Serra serra;

    public GestisciSerra() {
        Serra serra = new Serra("Bella bellissima", 200);
        this.setContentPane(mainPanel);
        this.setSize(600, 400);
        this.setTitle("Gestisci serra");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        generaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int numero = Integer.parseInt(numeroField.getText());
                Random random = new Random();

                LocalDate start = LocalDate.of(2020, 4, 1);
                LocalDate end = LocalDate.of(2020, 6, 30);
                long giorni = ChronoUnit.DAYS.between(start, end);
                long casuale = random.nextLong(giorni + 1);
                LocalDate data = start.plusDays(casuale);
                String[] stato = {"Attiva", "In manutenzione", "Raccolta", "Estinta"};
                String[] colore ={"Rosso", "Giallo", "Blu", "Viola"};

                try{
                    for(int i = 0; i < numero; i++) {
                        switch(random.nextInt(2)) {
                            case 0 -> {
                                ColtivazioneFrutto frutto = new ColtivazioneFrutto("A" + (random.nextInt(100000 - 79999 + 1) + 79999), "Nome" + i, data, 2.5 + (100.5 - 2.5) * random.nextDouble(), stato[random.nextInt(stato.length)], random.nextInt(1000) + 1, colore[random.nextInt(colore.length)]);
                                serra.aggiungiColtivazione(frutto);
                            } case 1 -> {
                                ColtivazioneFoglia foglia = new ColtivazioneFoglia("B" + (random.nextInt(100000 - 79999 + 1) + 79999), "Nome" + i, data, 1.5 + (10.5 - 1.5) * random.nextDouble(), stato[random.nextInt(stato.length)], random.nextInt(1000) + 1, random.nextBoolean());
                                serra.aggiungiColtivazione(foglia);
                            }
                        }
                    }
                    outputArea.setText("Generate piantine da mettere nelle serre");
                } catch (RuntimeException ex) {
                    outputArea.setText("Impossibile generare piantine");
                }
            }
        });

        cercaButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = idField.getText();
                Coltivazione coltivazione = serra.cercaColtivazione(id);
                if(coltivazione instanceof ColtivazioneFrutto frutto) {
                    outputArea.append(frutto.toString());
                } else if(coltivazione instanceof ColtivazioneFoglia foglia) {
                    outputArea.append(foglia.toString());
                } else {
                    outputArea.append("Non è stato possibile trovare nessuna coltivazione con questo id nella serra");
                }
            }
        });
    }

    public static void main(String[] args) {
        GestisciSerra gestisciSerra = new GestisciSerra();
        gestisciSerra.setVisible(true);
    }
}
