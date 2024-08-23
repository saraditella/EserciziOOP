package gui;

import controller.Animale;
import controller.Cane;
import controller.Pesce;
import controller.Uccello;
import logic.ElencoAnimali;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class GestoreAnimali extends JFrame{
    private JTextField animaliField;
    private JButton generateButton;
    private JTextArea outputArea;
    private JButton alimentaButton;
    private JPanel Panel;
    private JLabel numeroAnimaliLabel;
    private JPanel mainPanel;
    private ElencoAnimali animali;

    public GestoreAnimali() {
        this.setContentPane(mainPanel);
        this.setLocationRelativeTo(null);
        this.setSize(600, 400);
        this.setTitle("Gestore Animali");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        animali = new ElencoAnimali();

        Random rand = new Random();

        generateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int numero = Integer.parseInt(animaliField.getText());
                String nome = "Animale";

                int contaCani = 0;
                int contaUccelli = 0;
                int contaPesci = 0;
                for(int i = 0; i < numero; i++) {
                    Animale animale;
                    switch(rand.nextInt(3)) {
                        case 0 -> {
                            animale = new Cane(nome + i, rand.nextInt(50 - 5 + 1 ) + 5);
                            contaCani++;
                            break;
                        }
                        case 1 -> {
                            animale = new Pesce(nome + i);
                            contaPesci++;
                            break;
                        }
                        case 2 -> {
                            animale = new Uccello(nome + i);
                            contaUccelli++;
                            break;
                        }
                        default -> {
                            outputArea.setText("Impossile aggiungere un certo animale");
                            continue;
                        }
                    }
                    animali.getAnimali().add(animale);
                }
                outputArea.setText("Generati " + numero + " animali\n");
                outputArea.append(contaCani + " cani\n");
                outputArea.append(contaUccelli + " uccelli\n");
                outputArea.append(contaPesci + " pesci\n");
            }
        });
        alimentaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int invocazioni = animali.alimenta();
                outputArea.append("Animali alimentati - " + invocazioni + " invocazioni vuoiMangiare");
            }
        });
    }

    public static void main(String[] args) {
        GestoreAnimali gestoreAnimali = new GestoreAnimali();
        gestoreAnimali.setVisible(true);
    }
}
