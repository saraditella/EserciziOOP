package model;

import exceptions.AzioneException;

import java.io.Serializable;
import java.util.Objects;

public class Drago extends CreaturaFantastica implements Serializable {
    private int potenzaFuoco;
    private int resistenza;
    private static final long serialVersionUID = 1L;

   public Drago(String nome, int eta, int potenzaFuoco, int resistenza) {
       super(nome, eta);
       this.potenzaFuoco = potenzaFuoco;
       this.resistenza = resistenza;

   }

    public int getPotenzaFuoco() {
        return potenzaFuoco;
    }

    public void setPotenzaFuoco(int potenzaFuoco) {
        this.potenzaFuoco = potenzaFuoco;
    }

    public int getResistenza() {
        return resistenza;
    }

    public void setResistenza(int resistenza) {
        this.resistenza = resistenza;
    }

    @Override
    public String toString() {
        return "Drago{" +
                "potenzaFuoco=" + potenzaFuoco +
                ", resistenza=" + resistenza +
                "} " + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Drago drago = (Drago) o;
        return potenzaFuoco == drago.potenzaFuoco && resistenza == drago.resistenza;
    }

    @Override
   public void emettiVerso() {
       System.out.println( this.getNome() + " ruggisce con potenza!");
    }

    @Override
    public void eseguiAzione(CreaturaFantastica creaturaFantastica) throws AzioneException {
       if(this.equals(creaturaFantastica)){
           throw new AzioneException("Non puoi sputare fuoco verso te stesso!");
       }
       creaturaFantastica.consumaEnergia(this.potenzaFuoco);
    }

}
