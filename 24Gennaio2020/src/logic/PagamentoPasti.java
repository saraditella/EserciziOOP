package logic;

import controller.Tesserino;
import controller.TesserinoPersonale;
import controller.TesserinoStudente;
import exceptions.ParametroInvalidoException;
import exceptions.TesserinoScadutoException;

import java.util.ArrayList;
import java.util.List;

public class PagamentoPasti {
    private List<Tesserino> tesserini;

    public PagamentoPasti() {
        this.tesserini = new ArrayList<>();
    }

    public List<Tesserino> getTesserini() {
        return tesserini;
    }

    public void setTesserini(List<Tesserino> tesserini) {
        this.tesserini = tesserini;
    }

    public void aggiungiTesserino(Tesserino t) {
        this.tesserini.add(t);
    }

    public boolean usaTesserino(String code) throws TesserinoScadutoException {
        for (Tesserino t : tesserini) {
            if(t.getCodice().equalsIgnoreCase(code)) {
                t.paga();
                return true;
            }
        }
        return false;
    }

    public double calcolaTotale() throws TesserinoScadutoException {
        double sommaTotale = 0.0;
        for(Tesserino t : tesserini) {
            sommaTotale += t.paga();
        }
        return sommaTotale;
    }

    public PagamentoPasti dammiTesserinoPerTipo(int x) {
        PagamentoPasti utente = new PagamentoPasti();
        for(Tesserino t : tesserini) {
            if(x == 0) {
                if (t instanceof TesserinoStudente tesserinoStudente) {
                    utente.aggiungiTesserino(tesserinoStudente);
                }

            } else if(x == 1) {
                if(t instanceof TesserinoPersonale tesserinoPersonale) {
                     utente.aggiungiTesserino(tesserinoPersonale);
                }
            } else {
                throw new ParametroInvalidoException("Indice non valido per identificare il tipo di tesserino");
            }
        }
        return utente;
    }

    public double dammiSommaSpesa() throws TesserinoScadutoException {
        PagamentoPasti utentePersonale = this.dammiTesserinoPerTipo(1);
        return utentePersonale.calcolaTotale();
    }

}
