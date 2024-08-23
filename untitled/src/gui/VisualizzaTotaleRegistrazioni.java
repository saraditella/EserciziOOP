package gui;

import controller.Membro;
import controller.NonMembro;
import controller.Registrazione;
import controller.Studente;
import exceptions.BadDateException;
import exceptions.InvalidParameterException;
import logic.Registrazioni;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public class VisualizzaTotaleRegistrazioni extends JFrame{
    private JPanel mainPanel;
    private JTextField registrazioniField;
    private JButton generaButton;
    private JButton totaleIncassatoButton;
    private JComboBox<String> tipoComboBox;
    private JButton incassoButton;
    private JScrollPane textScrollPane;
    private JTextArea outputArea;
    private JLabel numeroRegistrazioniLabel;
    private Registrazioni registrazioni;

    public VisualizzaTotaleRegistrazioni() {
        this.setContentPane(mainPanel);
        this.setTitle("Conferenza");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setSize(400, 600);
        registrazioni = new Registrazioni();
        tipoComboBox.addItem("Studente");
        tipoComboBox.addItem("Membro");
        tipoComboBox.addItem("NonMembro");
        Random rand = new Random();

        generaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                   int numero = Integer.parseInt(registrazioniField.getText());
                   if (numero <= 0) {
                       outputArea.append("Inserire un numero valido positivo");
                   }

               int contaStudenti = 0;
                int contaMembri = 0;
                int contaNonMembri = 0;
                outputArea.setText("");
               for (int i = 0; i < numero; i++) {
                   String nome = "Partecipante" + i;
                   String cognome = "Cognome" + i;

                   LocalDate start = LocalDate.of(2025, 5, 1);
                   LocalDate end = LocalDate.of(2025, 9, 30);
                   long giorni = ChronoUnit.DAYS.between(start, end);
                   long randomDays = rand.nextLong(giorni + 1);
                   LocalDate dataRegistrazione = start.plusDays(randomDays);




                   try {
                       Registrazione r = null;
                       switch (rand.nextInt(3)) {
                           case 0 -> {
                               String universita = "Università" + i;
                               String[] tipo = {"Triennale", "Magistrale", "Dottorato"};
                               r = new Studente(nome, cognome, dataRegistrazione, universita, tipo[rand.nextInt(3)]);
                               contaStudenti++;
                           }
                           case 1 -> {
                               String nomeAzienda = "Azienda" + i;
                               r = new Membro(nome, cognome, dataRegistrazione, nomeAzienda, rand.nextInt(2000 - 1000 +1) + 1000);
                               contaMembri++;
                           }
                           case 2 -> {
                               String nomeAzienda = "Azienda" + i;
                               r = new NonMembro(nome, cognome, dataRegistrazione, nomeAzienda);
                               contaNonMembri++;
                           }

                       }
                       registrazioni.aggiungiRegistrazione(r);



                   } catch (BadDateException ex) {
                       outputArea.append("Errore:" + ex.getMessage());
                   }
               }
               outputArea.append("Generate " + numero + "registrazioni\n");
                outputArea.append("Studenti: " + contaStudenti + "\n");
                outputArea.append("Membri: " + contaMembri + "\n");
                outputArea.append("Non membri: " + contaNonMembri + "\n");
                outputArea.append("********");
            }
        });
        totaleIncassatoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double totale = registrazioni.dammiTotale();
                outputArea.append("Totale incassato: €" + totale + "\n" + "***********");
            }
        });
        incassoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String tipoSelezionato = (String) tipoComboBox.getSelectedItem();
                double totale = 0.0;
                try {
                    totale = registrazioni.dammiTotalePerTipoPartecipante(tipoSelezionato);
                    outputArea.append("Totale incassato dai " + tipoSelezionato + ": €" + totale + "\n" + "**********");

                } catch (InvalidParameterException ex) {
                    outputArea.append(ex.getMessage() + "\n");
                }
            }
        });
    }

    public static void main(String[] args) {
        VisualizzaTotaleRegistrazioni totaleRegistrazioni = new VisualizzaTotaleRegistrazioni();
        totaleRegistrazioni.setVisible(true);
    }
}
