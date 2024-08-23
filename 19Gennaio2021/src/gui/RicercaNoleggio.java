package gui;

import exceptions.BadIdException;
import noleggio.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;

public class RicercaNoleggio extends JFrame{
    private JTextField titoloField;
    private JButton cercaButton;
    private JTextArea outputArea;
    private JLabel filmLabel;
    private JPanel mainPanel;
    private ElencoNoleggi archivio;

    public RicercaNoleggio() {
        this.setContentPane(mainPanel);
        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Ricerca film attraverso il titolo");
        Random rand = new Random();
        try {
            archivio = new ElencoNoleggi();
        } catch (BadIdException e) {
            outputArea.setText("Controllare che i noleggi abbiano clienti con documento di identificazione valido");
        }

        String[] titoli = {"Star Trek", "The truman show", "La vita è bella", "Quo vado?"};
        for(int i = 0; i < 6; i++) {
            Film film;

            switch(rand.nextInt(2)) {
                case 0 -> {
                   film = new Azione(rand.nextInt(200000 - 100000 + 1) + 100000, titoli[rand.nextInt(titoli.length)]);
                }
                case 1 -> {
                    film = new Commedia(rand.nextInt(200000 - 100000 + 1) + 100000, titoli[rand.nextInt(titoli.length)]);
                }

                default -> throw new IllegalStateException("Unexpected value: " + rand.nextInt(2));
            }
            try {
                Noleggio noleggio = new Noleggio(film, rand.nextInt(100000 - 90000 + 1) + 90000, rand.nextInt(10));
                archivio.aggiungiNoleggio(noleggio);
            } catch (BadIdException e) {
                outputArea.append( e.getMessage());
            }

        }

        cercaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String titolo = String.valueOf(titoloField.getText());
                if(titolo == null) {
                    outputArea.append(archivio.getNoleggi().toString());
                }
                outputArea.append(archivio.cerca(titolo).toString());

            }
        });
    }

    public static void main(String[] args) {
        RicercaNoleggio ricercaNoleggio = new RicercaNoleggio();
        ricercaNoleggio.setVisible(true);
    }
}
