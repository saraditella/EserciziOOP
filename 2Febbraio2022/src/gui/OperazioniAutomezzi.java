package gui;

import controller.Auto;
import controller.Automezzo;
import controller.Furgone;
import controller.Moto;
import logic.Herz;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class OperazioniAutomezzi extends JFrame{
    private JTextField automezziField;
    private JButton generaButton;
    private JTextArea outputArea;
    private JButton simulaButton;
    private JLabel automezziLabel;
    private JPanel mainPanel;
    private Herz automezziHerz;

    public OperazioniAutomezzi() {
        this.setContentPane(mainPanel);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setSize(600, 400);
        this.setTitle("Gestisci automezzi");
        this.automezziHerz = new Herz();

        generaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Automezzo automezzo;
                String[] marche = {"Ford", "Citroen", "Fiat"};
                String modello = "Modello";
                String targa = "TARGA";
                Random rand = new Random();
                int numero = Integer.parseInt(automezziField.getText());
                int contaFurgoni = 0;
                int contaMoto = 0;
                int contaAuto = 0;

                for(int i = 0; i < numero; i++) {
                    switch(rand.nextInt(3)) {
                        case 0 -> {
                            automezzo = new Auto(marche[rand.nextInt(marche.length)], modello + i, rand.nextInt(200 -100 + 1) + 100, targa + (rand.nextInt(1000 - 500 + 1) + 500));
                            contaAuto++;
                            break;
                        }
                        case 1 -> {
                            automezzo = new Furgone(marche[rand.nextInt(marche.length)], modello + i, rand.nextInt(200 -100 + 1) + 100, targa + (rand.nextInt(1000 - 500 + 1) + 500));
                            contaFurgoni++;
                            break;
                        }
                        case 2 -> {
                            automezzo = new Moto(marche[rand.nextInt(marche.length)], modello + i, rand.nextInt(200 -100 + 1) + 100, targa + (rand.nextInt(1000 - 500 + 1) + 500));
                            contaMoto++;
                            break;
                        }
                        default -> throw new IllegalStateException("Unexpected value: " + rand.nextInt(3));

                    }
                    automezziHerz.aggiungiAutomezzo(automezzo);
                }

                outputArea.setText("Sono stati generati " + numero + " automezzi\n********");
                outputArea.append(contaAuto + " Auto\n" + contaFurgoni + " Furgoni\n " + contaMoto + " Moto\n*********");

            }
        });
        simulaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random rand = new Random();
                double totaleIncasso = 0.0;
                //fai 100 operazioni
                for (int i = 0; i < 100; i++) {
                    boolean faiPrestito = rand.nextBoolean();
                    if(faiPrestito) {
                        List<Automezzo> disponibili = new ArrayList<>();
                        for(Automezzo a : automezziHerz.getAutomezzi()) {
                            if(a.isDisponibile()) {
                                disponibili.add(a);
                            }
                        }
                        if(!disponibili.isEmpty()) {
                            Automezzo prestato = disponibili.get(rand.nextInt(disponibili.size()));
                            prestato.prestito(LocalDate.now());
                        }
                    } else {
                        List<Automezzo> inPrestito = new ArrayList<>();
                        for(Automezzo a : automezziHerz.getAutomezzi()) {
                            if(!a.isDisponibile()) {
                                inPrestito.add(a);
                            }
                        }
                        if(!inPrestito.isEmpty()) {
                            Automezzo daRestituire = inPrestito.get(rand.nextInt(inPrestito.size()));
                            LocalDate dataRestituizione = daRestituire.getDataPrestito().plusDays(3);
                            double incasso = daRestituire.reso(dataRestituizione);
                            totaleIncasso += incasso;
                        }
                    }
                }

                outputArea.append("Totale incasso: " + totaleIncasso);

            }
        });
    }

    public static void main (String[] args) {
        OperazioniAutomezzi operazioniAutomezzi = new OperazioniAutomezzi();
        operazioniAutomezzi.setVisible(true);
    }
}
