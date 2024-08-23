package gui;

import controller.Treno;
import controller.TrenoMerci;
import controller.TrenoPasseggeri;
import logic.GestoreTreni;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GestisciTreni extends JFrame{
    private JButton caricaButton;
    private JComboBox<String> tipoBox;
    private JTextArea outputArea;
    private JTextField codiceField;
    private JButton cercaTrenoButton;
    private JLabel caricaLabel;
    private JTextField nomeFileField;
    private JLabel codiceLabel;
    private JPanel mainPanel;
    private JButton visualizzaTreniButton;
    private JLabel visualizzaLabel;
    private GestoreTreni gestoreTreni;

    public GestisciTreni() {
        this.setContentPane(mainPanel);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Gestisci treni");
        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
        tipoBox.addItem("Treno Passeggeri");
        tipoBox.addItem(("Treno Merci"));
        gestoreTreni = new GestoreTreni("Trenitalia", 200);

        caricaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String filename = nomeFileField.getText();
                try {
                    gestoreTreni.caricaTreni(filename);
                    outputArea.setText("File caricato con successo");
                } catch (IOException ex) {
                    outputArea.setText("Impossibile caricare il file in questione");
                } catch (ClassNotFoundException ex) {
                    outputArea.setText("Impossibile trovare la classe dell'oggetto caricato da file");
                }
            }
        });

        visualizzaTreniButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<Treno> treniFiltrati = new ArrayList<>();
                String selectedItem = (String) tipoBox.getSelectedItem();
                for(Treno treno : gestoreTreni.getTreni()) {
                    if(treno instanceof TrenoPasseggeri trenoPasseggeri && selectedItem.equalsIgnoreCase("Treno Passeggeri")) {
                        treniFiltrati.add(trenoPasseggeri);
                    } else if(treno instanceof TrenoMerci trenoMerci && selectedItem.equalsIgnoreCase("Treno Merci")) {
                        treniFiltrati.add(trenoMerci);
                    }
                }
                StringBuilder sb = new StringBuilder();
                for(Treno t : treniFiltrati) {
                    sb.append(t.toString()).append("\n");
                }
                outputArea.setText(sb.toString());
            }
        });

        cercaTrenoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    int codice = Integer.parseInt(codiceField.getText());
                    Treno treno = gestoreTreni.getTreni().stream().filter(t-> t.getCodiceTreno() == codice).findFirst().orElse(null);
                    if(treno != null) {
                        outputArea.setText(treno.toString());
                    } else {
                        outputArea.setText("Treno non trovato in " + gestoreTreni.getNomeCompagnia());
                    }
                } catch(RuntimeException ex) {
                    outputArea.setText("Codice non valido. Inserisci un numero intero");
                }

            }
        });
    }

    public static void main(String[] args) {
        GestisciTreni gestisciTreni = new GestisciTreni();
        gestisciTreni.setVisible(true);
    }
}
