package gui;

import controller.*;
import exceptions.ClasseIndisponibileException;
import exceptions.LimitePuntiFedeltaException;
import logic.CompagniaAerea;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class Compagnia extends JFrame{
    private JTextField soldiIncassatiField;
    private JTextField biglliettiVendutiField;
    private JComboBox<String> voliComboBox;
    private JTextArea voloArea;
    private JLabel nomeCompagniaLabel;
    private JLabel SoldiIncassatiLabel;
    private JLabel bigliettiVendutiLabel;
    private JPanel mainPanel;
    private CompagniaAerea itaAirways;

    public Compagnia() {
        this.setContentPane(mainPanel);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setSize(600, 400);

        Random rand = new Random();
        List<Passeggero> passeggeriItaAirways = new ArrayList<Passeggero>();
        List<Volo> voli = new ArrayList<Volo>();

        itaAirways = new CompagniaAerea(passeggeriItaAirways, voli, "ItaArways", rand.nextInt(1000), rand.nextInt(100));
        for(int i = 0; i < 4; i++) {
            Volo v;
            if(i < 2) {
                v = new VoloNazionale(i + "1ASDFG", rand.nextInt(4) + 1, LocalDate.of(2026, rand.nextInt(12 - 1 + 1) + 1, 3), 15, 15, rand.nextInt(500));
            } else {
                v = new VoloInternazionale(i + "1ASDFG", rand.nextInt(10 - 2 + 1) + 2, LocalDate.of(2026, rand.nextInt(12 - 1 + 1) + 1, 5), 20, 20, rand.nextInt(500));
            }
            itaAirways.aggiungiVolo(v);
        }

        for(int i =0; i < 50; i++ ) {
            Passeggero p;
            if(i % 2 == 0) {
                p = new PasseggeroEconomica("Cognome" + i, "Nome" + i, rand.nextInt(200), rand.nextInt(2024 - 2000 + 1) + 2000);
            } else {
                p = new PasseggeroEconomica("Cognome" + i, "Nome" + i, rand.nextInt(200), rand.nextInt(2024 - 2000 + 1) + 2000);
            }
            itaAirways.aggiungiPasseggero(p);
        }

        for(int i = 0; i < 70; i++) {
            Volo volo = itaAirways.getVoli().get(rand.nextInt(itaAirways.getVoli().size()));
            Passeggero passeggero = itaAirways.getPasseggeri().get(rand.nextInt(itaAirways.getVoli().size()));
            String classe = rand.nextBoolean() ? "Economy" : "Business";
            try {
                itaAirways.prenotaVolo(volo.getCodiceVolo(), passeggero, classe);
            } catch (ClasseIndisponibileException e) {
                throw new RuntimeException(e);
            } catch (LimitePuntiFedeltaException e) {
                throw new RuntimeException(e);
            }
        }

        soldiIncassatiField.setText(String.valueOf(itaAirways.getIncassoCompagnia()));
        biglliettiVendutiField.setText(String.valueOf(70));

        for(Volo v : itaAirways.getVoli()) {
            voliComboBox.addItem(v.getCodiceVolo());
        }

        voliComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String codiceSelezionato = (String) voliComboBox.getSelectedItem();
                Volo volo = itaAirways.getVoli().stream().filter(v -> v.getCodiceVolo().equals(codiceSelezionato)).findFirst().orElse(null);
                if(volo != null) {
                    voloArea.setText(volo.toString());
                }
            }
        });
    }

    public static void main(String[] args) {
        Compagnia compagnia = new Compagnia();
        compagnia.setVisible(true);
    }
}
