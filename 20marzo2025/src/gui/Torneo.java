package gui;

import exceptions.NomeDuplicatoException;
import logic.GestoreSquadra;
import model.Attaccante;
import model.Centrocampista;
import model.Portiere;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Random;

public class Torneo extends JFrame {
    private JPanel mainPanel;
    private JPanel buttonPanel;
    private JButton creaTorneoButton;
    private JButton simulaTorneoButton;
    private JTextArea outputArea;
    private JLabel torneoLabel;
    private JTextField textField1;
    private JLabel campoNumeroLabel;

    private GestoreSquadra squadra1;
    private GestoreSquadra squadra2;

    public Torneo() {
        setTitle("Torneo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        setContentPane(mainPanel);

        creaTorneoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                outputArea.setText("");
                try {
                int numero = Integer.parseInt(textField1.getText());
                squadra1 = new GestoreSquadra("Grifondoro", numero);
                squadra2 = new GestoreSquadra("Serpeverde", numero);
                popolaSquadra(squadra1);
                popolaSquadra(squadra2);
                outputArea.append("Squadre create con successo: \n" + squadra1.toString() + "\n" + squadra2.toString());
                } catch(NumberFormatException ex) {
                    outputArea.setText("Numero non valido. Inseriscine un altro");
                } catch(Exception ex) {
                    outputArea.setText("Errore: " + ex.getMessage());
                }
            }
        });
        simulaTorneoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (squadra1 == null || squadra2 == null) {
                    outputArea.setText("Crea prima le squadre.");
                    return;
                }

                List<String> cronaca = squadra1.eseguiPartita(squadra2);
                outputArea.setText("---RISULTATI TORNEO---\n");
                for (String evento : cronaca) {
                    outputArea.append(evento + "\n");
                }
            }
        });
    }

    private final Random rand = new Random();

    private void popolaSquadra(GestoreSquadra gs) throws NomeDuplicatoException {
        gs.addGiocatore(new Portiere(gs.getNome() + "_Portiere", 100, rand.nextInt(50) + 50));
        for(int i = 0; i < (gs.getMassimoGiocatori() - 1) / 2; i++ ) {
            gs.addGiocatore((new Attaccante(gs.getNome() + "_Attaccante" + i, 100, rand.nextInt(30) + 20)));
            gs.addGiocatore((new Centrocampista(gs.getNome() + "_Centrocampista" + i, 100, rand.nextInt(20) + 10)));
        }
    }

    public static void main(String[] args) {
        Torneo torneo = new Torneo();
        torneo.setVisible(true);
    }
}
