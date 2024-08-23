package gui;

import controller.Libro;
import controller.Romanzo;
import controller.Saggio;
import logic.Biblioteca;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GestoreBiblioteca extends JFrame {
    private JTextArea outputArea;
    private JButton caricaButton;
    private JTextField fileField;
    private JPanel mainPanel;
    private JLabel caricaLabel;
    private JComboBox<String> tipiBox;
    private JButton visualizzaInformazioniButton;
    private JTextField codiceField;
    private JLabel visualizzaLabel;
    private JButton visualizzaLibroButton;
    private Biblioteca biblioteca;

    public GestoreBiblioteca() {
        this.setSize(600, 400);
        this.setContentPane(mainPanel);
        this.setLocationRelativeTo(null);
        this.setTitle("Gestore Biblioteca");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.tipiBox.addItem("Romanzi");
        this.tipiBox.addItem("Saggi");


        caricaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Biblioteca biblioteca = new Biblioteca(null, 0);
                try {
                    biblioteca.caricaDaFile(fileField.getText());
                    outputArea.setText("File caricato con successo");
                } catch (IOException | ClassNotFoundException ex) {
                    outputArea.setText("Impossibile caricare il file in questione");
                }
            }
        });


        visualizzaInformazioniButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedItem = (String) tipiBox.getSelectedItem();
                List<Libro> libriFiltratiPerTipo = new ArrayList<>();
                for(Libro libro : biblioteca.getLibri()) {
                    if(libro instanceof Romanzo romanzo && selectedItem.equalsIgnoreCase("Romanzi")) {
                        libriFiltratiPerTipo.add(romanzo);
                    } else if(libro instanceof Saggio saggio && selectedItem.equalsIgnoreCase("Saggi")) {
                        libriFiltratiPerTipo.add(saggio);
                    }
                }
                StringBuilder sb = new StringBuilder();
                for(Libro libro : libriFiltratiPerTipo) {
                    sb.append(libro.toString()).append("\n");
                }
                outputArea.setText(sb.toString());
            }
        });
        visualizzaLibroButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {int codice = Integer.parseInt(codiceField.getText());
                    Libro libro = biblioteca.getLibri().stream().filter(l->l.getCodiceISBN() == codice).findFirst().orElse(null);
                    if(libro != null) {
                        outputArea.setText(libro.toString());
                    } else {
                        outputArea.setText("Il libro con questo codice non è stato trovato all'intendo della biblioteca");
                    }
                } catch (RuntimeException ex) {
                    outputArea.setText("Codice non valido. Inserisci un numero valido");
                }

            }
        });
    }

    public static void main(String[] args) {
        GestoreBiblioteca gestoreBiblioteca = new GestoreBiblioteca();
        gestoreBiblioteca.setVisible(true);
    }
}
