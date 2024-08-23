package noleggio;

public class Azione extends Film {
    public Azione(int codiceIdentificativo, String titolo) {
        super(codiceIdentificativo, titolo);
    }

    @Override
    public double calcolaPenaleRitardo(int giorniRitardo) {
        return 3 * giorniRitardo;
    }
}
