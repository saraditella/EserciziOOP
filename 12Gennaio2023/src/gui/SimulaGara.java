package gui;

import controller.Autovettura;
import controller.Benzina;
import controller.Elettrica;
import controller.Ibrida;
import exceptions.AutoSpentaException;
import exceptions.InsertionException;
import logic.GranPrix;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class SimulaGara extends JFrame{
    private JButton simulaButton;
    private JTextField numeroAutovetture;
    private JTextArea outputArea;
    private JLabel numeroAutovettureLabel;
    private JPanel mainPanel;
    private GranPrix granPrix;

    public SimulaGara() {
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 600);
        setLocationRelativeTo(null);

        granPrix = new GranPrix(30, 7, 8, 5);

        simulaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                simulaGranPrix();
            }
        });
    }

    public void simulaGranPrix() {
        Random rand = new Random();


        try {
            int numero = Integer.parseInt(numeroAutovetture.getText());

            for (int i = 0; i < numero; i++) {
                String nome = "a" + i;
                switch (rand.nextInt(3)) {
                    case 0 -> {
                        granPrix.aggiungiVettura(new Benzina(nome, rand.nextInt(100 - 50 + 1) + 50));
                    }
                    case 1 -> {
                        granPrix.aggiungiVettura(new Elettrica(nome, rand.nextInt(100 - 35 + 1) + 35));
                    }
                    case 2 -> {
                        granPrix.aggiungiVettura(new Ibrida(nome, rand.nextInt(100 - 40 + 1) + 40));
                    }
                }
            }
            outputArea.setText("Autovetture generate: " + numero + "\n");
            for (Autovettura a : granPrix.getAutovetture()) {
                outputArea.append(a.toString() + "\n");
            }
            outputArea.append("-------" + "\n" + "Effettuati 30 giri \n -------");
        } catch (NumberFormatException e) {
            outputArea.append("Inserisci un numero valido");
        } catch (InsertionException e) {
            outputArea.append("Errore:" + e.getMessage());
        }

        granPrix.avviaMotori();
        for(int i = 0; i < granPrix.getNumeroGiri(); i++) {
            try {
                granPrix.avviaMotori();
                granPrix.effettuaGiro();
                granPrix.pitStop(rand.nextInt(granPrix.getAutovetture().size()));
            } catch (AutoSpentaException e) {
                throw new RuntimeException(e);
            }
        }

        outputArea.append("Ordine di arrivo\n");
        List<Autovettura> classifica = new ArrayList<>(granPrix.getAutovetture());
        classifica.sort(Comparator.comparingDouble(Autovettura::getTempoImpiegato));

        for(int i = 0; i < 3 && i < classifica.size(); i++) {
            Autovettura a = classifica.get(i);
            outputArea.append( i + 1  + "° classificato: " + a.getNome() + " - Tempo: " + a.getTempoImpiegato() + "\n");
        }
    }
    public static void main(String[] args) {
        SimulaGara simulaGara = new SimulaGara();
        simulaGara.setVisible(true);
    }
}


