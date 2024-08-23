package controller;

public class Cane extends Animale{
    public Cane(String nome, double peso) {
        super(nome, peso, 4);
    }

    @Override
    public String toString() {
        return "Cane{} " + super.toString();
    }

    @Override
    public boolean vuoiMangiare() {

        if(this.getNumeroInvocazioni() == this.getPeso()) {
            return true;
        }
        this.setNumeroInvocazioni(this.getNumeroInvocazioni() + 1);
        return false;
    }




}
