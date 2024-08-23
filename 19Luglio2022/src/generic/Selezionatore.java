package generic;

import java.util.ArrayList;
import java.util.List;

public class Selezionatore {
    public static <T> List<T> seleziona(List<T> lista, Selettore<T> criterio) {
        List<T> risultato = new ArrayList<>();
        for(T elemento : lista) {
            if(criterio.seleziona(elemento)) {
                risultato.add(elemento);
            }
        }
        return risultato;
    }
}
