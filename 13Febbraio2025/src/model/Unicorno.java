package model;

import exceptions.AzioneException;

import java.util.Objects;

public class Unicorno extends CreaturaFantastica {
    private int potereCurativo;
    private static final long serialVersionUID = 1L;

    public Unicorno(String nome, int eta, int potereCurativo) {
        super(nome, eta);
        this.potereCurativo = potereCurativo;
    }

    public int getPotereCurativo() {
        return potereCurativo;
    }

    public void setPotereCurativo(int potereCurativo) {
        this.potereCurativo = potereCurativo;
    }

    @Override
    public String toString() {
        return "Unicorno{" +
                "potereCurativo=" + potereCurativo +
                "} " + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Unicorno unicorno = (Unicorno) o;
        return potereCurativo == unicorno.potereCurativo;
    }

    @Override
    public void emettiVerso() {
        System.out.println(this.getNome() + " nitrisce dolcemente");
    }

    @Override
    public void eseguiAzione(CreaturaFantastica creaturaFantastica) throws AzioneException {
        if(this.equals(creaturaFantastica)){
            throw new AzioneException("Non puoi curare te stesso!");
        }
        creaturaFantastica.setEnergia(creaturaFantastica.getEnergia() + this.potereCurativo);
    }
}
