package model;

import exceptions.AzioneException;

import java.io.Serializable;
import java.util.Objects;

public class Fenice extends CreaturaFantastica implements Serializable {
    private int energiaRigenerazione;
    private static final long serialVersionUID = 1L;

    public Fenice(String nome, int eta, int energiaRigenerazione) {
        super(nome, eta);
        this.energiaRigenerazione = energiaRigenerazione;
    }

    public int getEnergiaRigenerazione() {
        return energiaRigenerazione;
    }

    public void setEnergiaRigenerazione(int energiaRigenerazione) {
        this.energiaRigenerazione = energiaRigenerazione;
    }

    @Override
    public String toString() {
        return "Fenice{" +
                "energiaRigenerazione=" + energiaRigenerazione +
                "} " + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Fenice fenice = (Fenice) o;
        return energiaRigenerazione == fenice.energiaRigenerazione;
    }

    @Override
    public void emettiVerso() {
        System.out.println(this.getNome() + " canta un melodioso canto magico.");
    }

    @Override
    public void eseguiAzione(CreaturaFantastica creaturaFantastica) throws AzioneException {
        if(this.equals(creaturaFantastica)){
            throw new AzioneException("Non puoi potenziare te stesso!");
        }
        if(this.getEnergia() == 0) {
            this.dormi();
        } else {
            creaturaFantastica.setEnergia(creaturaFantastica.getEnergia() + this.energiaRigenerazione);
        }
    }
}
