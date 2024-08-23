package testing;

import idraulici.PortaleIdraulici;
import idraulici.TecnicoCaldaia;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Comparator;
import java.util.List;

public class ElencoIdraulici extends JFrame {
    private JPanel mainPanel;
    private JPanel panelTecnici;
    private JScrollPane scrollPane;

    public ElencoIdraulici(PortaleIdraulici portale, String marca) {
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setTitle("Elenco Idraulici - " + marca);

        List<TecnicoCaldaia> trovati = portale.ricercaIdraulicoPerMarca(marca);
        trovati.sort(Comparator.comparing(TecnicoCaldaia::getGiudizioClienti).reversed());

        for(TecnicoCaldaia tecnicoCaldaia : trovati){
            JPanel riga = creaRigaTecnico(tecnicoCaldaia);
            panelTecnici.add(riga);
        }
        panelTecnici.revalidate();
        panelTecnici.repaint();
    }

    private JPanel creaRigaTecnico(TecnicoCaldaia tecnicoCaldaia) {
        JPanel riga = new JPanel();
        riga.setLayout(new FlowLayout(FlowLayout.LEFT));

        riga.add(new JLabel(tecnicoCaldaia.getCognome() + ", " + tecnicoCaldaia.getNome()));
        riga.add(new JLabel(" | Interventi :" + tecnicoCaldaia.getNumeroInterventiEffettuati()));
        riga.add(new JLabel(" | Media giudizi: " + String.format("&.1f", tecnicoCaldaia.getGiudizioClienti())));

        JButton valutaButton = new JButton("Valuta");
        valutaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                VisualizzaGiudizio visualizzaGiudizio = new VisualizzaGiudizio(tecnicoCaldaia);

            }
        });

        riga.add(valutaButton);
        return riga;
    }
}
