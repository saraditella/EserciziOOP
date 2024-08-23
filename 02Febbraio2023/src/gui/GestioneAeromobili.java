package gui;

import controller.Aeromobile;
import controller.Aeroplano;
import controller.Elicottero;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.List;

public class GestioneAeromobili extends JFrame {
    private JComboBox<String> sceltaTipo;
    private JTextField codiceAeroplano;
    private JButton cercaButton;
    private JButton caricaButton;
    private JTextArea outputArea;
    private JLabel codiceAeroplanoLabel;
    private JPanel buttonPanel;
    private JPanel mainPanel;
    private JButton filtraButton;
    private List<Aeromobile> aeromobili = new ArrayList<Aeromobile>();

    public GestioneAeromobili() {
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Gestore Aeromobili");
        setLocationRelativeTo(null);

        setSize(600, 400);

        //inizializza la combo e aggiungi area di output
        sceltaTipo.addItem("Aeroplano");
        sceltaTipo.addItem("Elicottero");
        outputArea.setEditable(false); // sola lettura


        caricaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                caricaDaFile();
            }
        });
        filtraButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selezione = (String) sceltaTipo.getSelectedItem();
                outputArea.setText("");

                for(Aeromobile a : aeromobili){
                    if(selezione.equalsIgnoreCase("Aeroplano") && a instanceof Aeroplano) {
                        outputArea.append(a.toString() + "\n");
                    } else if (selezione.equalsIgnoreCase("Elicottero") && a instanceof Elicottero) {
                        outputArea.append(a.toString() + "\n");
                    }
                }
            }
        });
        cercaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codice = codiceAeroplano.getText().trim();
                boolean trovato = false;
                outputArea.setText("");

                for(Aeromobile a : aeromobili){
                    if(a instanceof Aeroplano) {
                        Aeroplano aeroplano = (Aeroplano) a;
                        if(aeroplano.getCodiceVolo().equals(codice)) {
                            outputArea.append(aeroplano.toString() + "\nNumeroPrenotazioni: " + aeroplano.getNumeroPasseggeriPrenotati());
                            trovato = true;
                            break;
                        }
                    }

                    if(!trovato){
                        outputArea.append("Codice volo non trovato");
                    }
                }
            }
        });
    }

    public static void main(String[] args) {
        GestioneAeromobili g = new GestioneAeromobili();
        g.setVisible(true);
    }

    private void caricaDaFile() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("aeromobili.dat"))) {
            this.aeromobili = (List<Aeromobile>) in.readObject();


            outputArea.setText("");

            for(Aeromobile a : aeromobili){
            outputArea.append(a.toString() + "\n");
            }
        } catch (
             FileNotFoundException e) {
            outputArea.setText("File non trovato" + e.getMessage());
        } catch (IOException | ClassNotFoundException e) {
             e.printStackTrace();
            outputArea.setText("Errore nel caricamento del file" + e.getMessage());
        }
    }

}
