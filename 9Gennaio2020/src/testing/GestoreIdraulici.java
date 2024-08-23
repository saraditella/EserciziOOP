package testing;

import idraulici.PortaleIdraulici;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GestoreIdraulici extends JFrame{
    private JComboBox<String> marcheBox;
    private JButton cercaButton;
    private JLabel inserisciMarcaLabel;
    private JPanel mainPanel;
    private PortaleIdraulici portaleIdraulici;

    public GestoreIdraulici() {
        this.setContentPane(mainPanel);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
        this.setTitle("Gestore Idraulici");
        this.portaleIdraulici = new PortaleIdraulici();

        String[] marche = {"Ferroli","Bosch","Vaillant","Junkers"};
        for(int i = 0; i < marche.length; i++) {
            marcheBox.addItem(marche[i]);
        }

        cercaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String marca = String.valueOf(marcheBox.getSelectedItem());
                ElencoIdraulici elencoIdraulici = new ElencoIdraulici(portaleIdraulici, marca);
                elencoIdraulici.setVisible(true);
                setVisible(false);
            }
        });
    }

    public static void main(String[] args) {
        GestoreIdraulici gestoreIdraulici = new GestoreIdraulici();
        gestoreIdraulici.setVisible(true);
    }
}
