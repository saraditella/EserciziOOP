package testing;

import idraulici.TecnicoCaldaia;

import javax.swing.*;
import java.awt.event.ActionListener;

public class VisualizzaGiudizio extends JFrame {

    public VisualizzaGiudizio(TecnicoCaldaia tecnicoCaldaia)  {
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(300, 200);
        setLocationRelativeTo(null);
        setTitle("Valuta Tecnico");

        nomeTecnicoLabel.setText(tecnico.getCognome() + ", " + tecnico.getNome());

        SpinnerNumberModel model = new SpinnerNumberModel(3, 1, 5, 1);
        votoSpinner.setModel(model);

        salvaButton.addActionListener(e -> {
            int voto = (int) votoSpinner.getValue();
            tecnico.aggiungiGiudizio(voto);

            // Ricarica la finestra di elenco
            finestraPrecedente.dispose();
            new ElencoIdraulici(tecnico.getPortale(), tecnico.getMarca()).setVisible(true);
            dispose(); // chiudi scheda
        });
    }
}
