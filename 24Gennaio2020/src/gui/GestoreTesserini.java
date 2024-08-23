package gui;

import controller.Tesserino;
import exceptions.TesserinoScadutoException;
import logic.PagamentoPasti;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class GestoreTesserini extends JFrame{
    private JTextField fileField;
    private JButton caricaButton;
    private JTextField numeroTesserinoField;
    private JButton pagaButton;
    private JTextArea outputArea;
    private JLabel nomeFileLabel;
    private JPanel numeroTesserinoLabel;
    private JPanel mainPanel;
    private PagamentoPasti pagamentoPasti;

    public GestoreTesserini() {
        this.setContentPane(mainPanel);
        this.setTitle("Gestore Tesserini");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(600, 400);
        this.setLocationRelativeTo(null);

        pagamentoPasti = new PagamentoPasti();
        caricaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String fileName = fileField.getText();
                List<Tesserino> tesserini = new ArrayList<>();
                try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
                    tesserini = (List<Tesserino>)in.readObject();
                    pagamentoPasti.setTesserini(tesserini);
                } catch (FileNotFoundException ex) {
                    throw new RuntimeException(ex);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                } catch (ClassNotFoundException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        pagaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int numeroTesserino = Integer.parseInt(numeroTesserinoField.getText());
                try {
                    boolean pagato = pagamentoPasti.usaTesserino(String.valueOf(numeroTesserino));
                    if(pagato) {
                        outputArea.setText("Pagamento eseguito con successo");
                    } else {
                        outputArea.setText("Tesserino non trovato");
                    }
                } catch (TesserinoScadutoException ex) {
                    outputArea.setText("Tesserino scaduto");
                }
            }
        });
    }

    public static void main(String[] args) {
        GestoreTesserini gestoreTesserini = new GestoreTesserini();
        gestoreTesserini.setVisible(true);
    }
}
