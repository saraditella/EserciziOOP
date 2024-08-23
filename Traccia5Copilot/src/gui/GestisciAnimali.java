package gui;

import controller.AnimaleSelvatico;
import controller.Mammifero;
import controller.Uccello;
import logic.RifugioAnimali;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GestisciAnimali extends JFrame{
    private JTextField numeroField;
    private JButton generaButton;
    private JTextArea textArea1;
    private JTextField idField;
    private JButton cercaButton;
    private JPanel mainPanel;
    private JLabel InserisciLabel;
    private JLabel cercaLabel;
    private RifugioAnimali rifugio;

    public GestisciAnimali() {
        this.setContentPane(mainPanel);
        this.setSize(600,400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setTitle("Gestisci animali");

        generaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Random random = new Random();
                int numero = Integer.parseInt(numeroField.getText());
                List<AnimaleSelvatico> animali = new ArrayList<>();
                LocalDate start = LocalDate.of(2020, 2, 1);
                LocalDate end = LocalDate.of(2020, 4, 30);
                long giorni = ChronoUnit.DAYS.between(start, end);
                long randomDay = random.nextLong(giorni + 1);
                LocalDate data = start.plusDays(randomDay);
                Integer[] zampe = {2, 4, 6, 8};
                String[] stato = {"Accolto", "In cura", "Rilasciato", "Deceduto"};

                try {
                    for (int i = 0; i < numero; i++) {
                        switch (random.nextInt(2)) {
                            case 0 -> {
                                Mammifero m = new Mammifero("A" + (random.nextInt(2000 - 1000 + 1) + 1000), "Specie" + random.nextInt(100), data, (random.nextInt(190000) + 1), stato[random.nextInt(stato.length)], zampe[random.nextInt(zampe.length)], random.nextBoolean());
                                animali.add(m);
                            }
                            case 1 -> {
                                Uccello u = new Uccello("A" + (random.nextInt(2000 - 1000 + 1) + 1000), "Specie" + random.nextInt(100), data, (random.nextInt(100) + 1), stato[random.nextInt(stato.length)], random.nextDouble() * 3.7 - 0.1, random.nextBoolean());
                                animali.add(u);
                            }
                        }
                    }
                    rifugio.setAnimali(animali);
                    textArea1.setText("Animaletti generati con successo");
                } catch (RuntimeException ex) {
                    textArea1.setText("Impossibile generare gli animaletti");
                }
            }
        });

        cercaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = idField.getText();
                AnimaleSelvatico a = rifugio.getAnimali().stream().filter(animaletto -> animaletto.getId().equalsIgnoreCase(id)).findFirst().orElse(null);
                if(a instanceof Mammifero m) {
                    textArea1.setText(m.toString());
                } else if(a instanceof Uccello u) {
                    textArea1.setText(u.toString());
                } else {
                    textArea1.setText("Impossibile trovare un animale nel rifugio con questo id");
                }
            }
        });
    }

    public static void main(String[] args) {
        GestisciAnimali ga = new GestisciAnimali();
        ga.setVisible(true);
    }
}
