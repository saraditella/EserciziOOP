package controller;

public class Pesce extends Animale {
    public Pesce(String nome) {
        super(nome, 0.1, 0);
    }

    @Override
    public String toString() {
        return "Pesce{} " + super.toString();
    }

    @Override
    public boolean vuoiMangiare() {

        if(this.getNumeroInvocazioni() == 3) {
            return true;
        }
        this.setNumeroInvocazioni(this.getNumeroInvocazioni() + 1);
        return false;
    }
}
