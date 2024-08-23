package gui;

import controller.Concerto;
import controller.EventoCulturale;
import controller.Mostra;
import logic.GestoreEventi;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.Random;

public class GestioneEventi extends JFrame {
    private JPanel mainPanel;
    private JTextField generaField;
    private JButton generaButton;
    private JTextArea textArea1;
    private JTextField cercaField;
    private JLabel cerca;
    private JButton CercaButton;
    GestoreEventi gestoreEventi;


    public GestioneEventi() {
        this.setContentPane(mainPanel);
        this.setLocationRelativeTo(null);
        this.setSize(600, 400);
        this.setTitle("Gestione eventi");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        generaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                  int numero = Integer.parseInt(generaField.getText());
                  Random rand = new Random();
                LocalDate start = LocalDate.now();
                long randomDay = rand.nextLong(60 + 1);
                LocalDate data = start.plusDays(randomDay);


                String[] stato = {"Programmato", "In corso", "Concluso", "Annullato"};
                String[] genere = {"Pop", "Classica", "Jazz", "Rock"};
                try {
                    for(int i = 0; i < numero; i++) {
                        switch(rand.nextInt(2)) {
                            case 0 -> {
                                Concerto concerto = new Concerto("A" + rand.nextInt(500 - 300 + 1) + 300, "Titolo" + i, data, rand.nextInt(1000- 800 + 1) + 800, stato[rand.nextInt(stato.length)], genere[rand.nextInt(genere.length)], rand.nextInt(200 - 100 + 1) + 100);
                                gestoreEventi.getEventi().add(concerto);
                            }
                            case 1 -> {
                                Mostra mostra = new Mostra("B" + rand.nextInt(500 - 300 + 1) + 300, "Titolo" + i, data, rand.nextInt(1000- 800 + 1) + 800, stato[rand.nextInt(stato.length)],  rand.nextInt(200 - 100 + 1) + 100, "Curatore" + i);
                                gestoreEventi.getEventi().add(mostra);
                            }
                        }
                    }
                } catch(RuntimeException ef) {
                    textArea1.setText("Impossibile generare gli eventi");
                }
                textArea1.setText("Eventi generati");
            }
        });
        CercaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codice = cercaField.getText();
                EventoCulturale evento = gestoreEventi.cercaEvento(codice);
                if(evento instanceof Concerto concerto) {
                    textArea1.setText(concerto.toString());
                } else if (evento instanceof Mostra mostra) {
                    textArea1.setText(mostra.toString());
                }
            }
        });
    }

    public static void main(String[] arg) {
        GestioneEventi gestioneEventi = new GestioneEventi();
        gestioneEventi.setVisible(true);
    }
}
