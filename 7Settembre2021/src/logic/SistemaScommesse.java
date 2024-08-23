package logic;

import controller.Scommessa;
import controller.ScommessaCalcistica;
import controller.ScommessaTris;
import exceptions.WrongTypeException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class SistemaScommesse {
    List<Scommessa> scommesse;

    public SistemaScommesse() {
        this.scommesse = new ArrayList<>();
    }

    public List<Scommessa> getScommesse() {
        return scommesse;
    }

    public void setScommesse(List<Scommessa> scommesse) {
        this.scommesse = scommesse;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SistemaScommesse that = (SistemaScommesse) o;
        return Objects.equals(scommesse, that.scommesse);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(scommesse);
    }

    @Override
    public String toString() {
        return "SistemaScommesse{" +
                "scommesse=" + scommesse +
                '}';
    }

    public void aggiungiScommessa(Scommessa s){
        this.scommesse.add(s);
        this.scommesse.sort(Comparator.comparing(Scommessa::getSommaPuntata));
    }

    public String daiTipoScommessa(int i) {

        if(this.scommesse.get(i) instanceof ScommessaCalcistica scommessaCalcistica) {
           return "calcistica";
       } else if(this.scommesse.get(i) instanceof ScommessaTris scommessaTris) {
            return "ippica";
        }
        return null;
    }


    public Scommessa getMinimo(){
        if(this.scommesse.isEmpty()) {
            return null;
        }
        return this.scommesse.stream().min(Comparator.comparingDouble(Scommessa::calcolaVincita)).orElse(null);
    }


    public Scommessa getMassimo(){
        if(this.scommesse.isEmpty()) {
            return null;
        }
        return this.scommesse.stream().max(Comparator.comparingDouble(Scommessa::calcolaVincita)).orElse(null);
    }

    public double calcolaVincita(){
        return scommesse.stream().mapToDouble(Scommessa::calcolaVincita).sum();
    }
    public ArrayList<Scommessa> cerca(String tipo) throws WrongTypeException {
        ArrayList<Scommessa> risultato = new ArrayList<>();

        switch(tipo) {
            case "calcistca" -> {
                for(Scommessa scommessa : scommesse) {
                    if( scommessa instanceof ScommessaCalcistica) {
                        risultato.add(scommessa);
                    }
                }
                break;
            }
            case "ippica" -> {
                for(Scommessa scommessa : scommesse) {
                    if(scommessa instanceof ScommessaTris) {
                        risultato.add(scommessa);
                    }
                }
                break;
            }
            default -> {
            throw new WrongTypeException("Tipo di scommessa non valido");
            }
        }
        return risultato;
    }
}
