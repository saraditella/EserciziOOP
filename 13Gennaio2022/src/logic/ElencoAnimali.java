package logic;

import controller.Animale;
import controller.Cane;
import controller.Pesce;
import controller.Uccello;
import exceptions.BadAnimalException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class ElencoAnimali {
    List<Animale> animali;

    public ElencoAnimali() {
        this.animali = new ArrayList<>();
    }

    public List<Animale> getAnimali() {
        return animali;
    }

    public void setAnimali(List<Animale> animali) {
        this.animali = animali;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ElencoAnimali that = (ElencoAnimali) o;
        return Objects.equals(animali, that.animali);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(animali);
    }

    @Override
    public String toString() {
        return "ElencoAnimali{" +
                "animali=" + animali +
                '}';
    }

    public void aggiungiAnimale(Animale a) {
        this.animali.add(a);
        this.animali.sort(Comparator.comparing(Animale::getNumeroInvocazioni));
    }

    public int getNumeroZampe() {
        int zampe = 0;
        for(Animale a : animali) {
            zampe += a.getZampe();
        }
        return zampe;
    }

    public int getCounter(String tipoAnimale) {
       int contatoreCani = 0;
       int contatorePesci = 0;
       int contatoreUccelli = 0;

        for(Animale a : animali) {
            switch(tipoAnimale) {
                case "Cane" -> {
                    if(a instanceof Cane) {
                        contatoreCani++;
                        break;
                    }
                }
                case "Pesce" -> {
                    if(a instanceof Pesce) {
                        contatorePesci++;
                        break;
                    }
                }
                case "Uccello" -> {
                    if(a instanceof Uccello) {
                        contatorePesci++;
                        break;
                    }
                }
                default -> {
                    throw new BadAnimalException("L'animale considerato non è valido");
                }
            }
        }

        if(tipoAnimale.equals("Cane")) {
            return contatoreCani;
        }
        else if(tipoAnimale.equals("Uccello")) {
            return contatoreUccelli;
        }
        else if(tipoAnimale.equals(("Pesce"))) {
            return contatorePesci;
        }
        return 0;
    }

    public int alimenta() {
       int numeroInvocazioni = 0;

        for(Animale a: animali) {
            int pasti = 0;
            while(pasti < 3) {
                numeroInvocazioni++;
                if (a.vuoiMangiare()) {
                    a.mangia();
                    pasti++;
                }
            }
        }
        return numeroInvocazioni;
    }
}
