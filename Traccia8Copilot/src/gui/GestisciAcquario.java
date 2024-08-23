package gui;

import controller.CreaturaAcquatica;
import controller.Mollusco;
import controller.Pesce;
import logic.Acquario;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Random;

public class GestisciAcquario extends JFrame{
    private JTextField numeroField;
    private JButton generaButton;
    private JButton cercaButton;
    private JTextField idField;
    private JPanel mainPanel;
    private JLabel numeroLabel;
    private JTextArea outputArea;
    private JLabel idLabel;
    private Acquario acquario;

    public GestisciAcquario() {
        this.setContentPane(mainPanel);
        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
        this.setTitle("Gestisci Acquario");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        generaButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                Random random = new Random();
                LocalDate start = LocalDate.of(2020, 3, 1);
                LocalDate end = LocalDate.of(2020, 5, 30);
                long giorni = ChronoUnit.DAYS.between(start, end);
                long randomDay = random.nextLong(giorni + 1);
                LocalDate data = start.plusDays(randomDay);
                String[] stato = {"Esibita", "In cura", "Rilasciata", "Deceduta"};
                String[] tipoAcqua = {"Dolce", "Salata"};

               int numero = Integer.parseInt(numeroField.getText());
               try{
                   for(int i = 0; i < numero; i++) {
                       switch(random.nextInt(2)) {
                           case 0 -> {
                               Pesce pesce = new Pesce("A" + (random.nextInt(10000 - 999 + 1) + 999), "Specie" + i, data, random.nextDouble() * 10.5 - 0.5, stato[random.nextInt(stato.length)], tipoAcqua[random.nextInt(tipoAcqua.length)], random.nextDouble() * 20.5 - 5.5);
                               acquario.aggiungiCreatura(pesce);
                           }
                           case 1 -> {
                               Mollusco mollusco = new Mollusco("B" + (random.nextInt(10000 - 999 + 1) + 999), "Specie" + i, data, random.nextDouble() * 10.5 - 0.5, stato[random.nextInt(stato.length)], random.nextInt(10 - 6 + 1) + 6, "Colorazione" + i);
                               acquario.aggiungiCreatura(mollusco);
                           }
                       }
                   }
                   outputArea.setText("Creature generate con successo");
               } catch(RuntimeException ex) {
                   outputArea.setText("Impossibile generare creature");
               }
            }
        });


        cercaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               String id = idField.getText();
               CreaturaAcquatica creaturaAcquatica = acquario.cercaCreatura(id);
               if(creaturaAcquatica instanceof Pesce p) {
                   outputArea.append(p.toString());
               } else if(creaturaAcquatica instanceof Mollusco m) {
                   outputArea.append(m.toString());
               } else {
                   outputArea.append("Nessuna creatura trovata con questo id");
               }
            }
        });
    }

    public static void main(String[] args) {
        GestisciAcquario gestisciAcquario = new GestisciAcquario();
        gestisciAcquario.setVisible(true);
    }

}
