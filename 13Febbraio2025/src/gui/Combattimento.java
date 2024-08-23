package gui;

import exceptions.AzioneException;
import exceptions.CreatureException;
import exceptions.NomeDuplicatoException;
import logic.GestoreCreature;
import model.CreaturaFantastica;
import model.Drago;
import model.Fenice;
import model.Unicorno;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Combattimento extends JFrame {
    private JPanel mainPanel;
    private JButton battagliaButton;
    private JButton generaButton;
    private JTextField numeroField;
    private JTextArea outputArea;

    private GestoreCreature gestoreCreature;

    public Combattimento() {
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setLocationRelativeTo(null);
        setVisible(true);

        gestoreCreature = new GestoreCreature("Fantabosco", 5);

        battagliaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                simulaBattaglia();
            }
        });
        generaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generaCreature();
            }
        });
    }

    public static void main(String[] args) {
        Combattimento combattimento = new Combattimento();

    }

    private void generaCreature() {
        try {
            int n = Integer.parseInt(numeroField.getText());
            Random rand = new Random();

            for(int i = 0; i < n; i++) {
                String nome = "C" + rand.nextInt(10);
                int eta = rand.nextInt(100);
                switch (rand.nextInt(3)) {
                    case 0 -> {
                        gestoreCreature.addCreatura(new Drago(nome, eta, rand.nextInt(100), rand.nextInt(100)));
                    }
                    case 1 -> {
                        gestoreCreature.addCreatura(new Unicorno(nome, eta, rand.nextInt(100)));
                    }
                    case 2 -> {
                        gestoreCreature.addCreatura(new Fenice(nome, eta, rand.nextInt(100)));
                    }
                }
            }

            StringBuilder sb = new StringBuilder("Creature generate:\n");
                for (CreaturaFantastica c : gestoreCreature.getCreature()) {
                    sb.append(c).append("\n");
                }
                outputArea.setText(sb.toString());

        }  catch (NumberFormatException ex) {
            outputArea.setText("Inserisci un numero valido!");
        } catch (NomeDuplicatoException | CreatureException ex) {
            outputArea.setText("Errore: " + ex.getMessage());
        }
    }


    private void simulaBattaglia() {
        try {
            gestoreCreature.eseguiAzioni();
            gestoreCreature.rimuoviCreatureDeboli(30);
            mostraCreature("Dopo la battaglia:");
        } catch (AzioneException e) {
            outputArea.setText("Errore durante le azioni: " + e.getMessage());
        }
    }

    private void mostraCreature(String intestazione) {
        StringBuilder sb = new StringBuilder(intestazione + "\n\n");
        for (CreaturaFantastica c : gestoreCreature.getCreature()) {
            sb.append(c).append("\n");
        }
        outputArea.setText(sb.toString());
    }
}

