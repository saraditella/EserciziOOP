package noleggio;

public class Commedia extends Film {


    public Commedia(int codiceIdentificativo, String titolo) {
        super(codiceIdentificativo, titolo);


    }

    @Override
    public double calcolaPenaleRitardo(int giorniRitardo) {
        return 2.50 * giorniRitardo;
    }
}
