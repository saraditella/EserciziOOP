package controller;

public class Uccello extends Animale {
    public Uccello(String nome) {
        super(nome, 2, 2);
    }

    @Override
    public String toString() {
        return "Uccello{} " + super.toString();
    }

    @Override
    public boolean vuoiMangiare() {

        if(this.getNumeroInvocazioni() == 4) {
            return true;
        }
        this.setNumeroInvocazioni(this.getNumeroInvocazioni() + 1);
        return false;
    }

}
