package controller;

import exceptions.SaldoInsufficienteException;

import java.io.Serializable;
import java.util.Objects;

public class CartaDiCredito extends ContoBancario implements Serializable {
    private double importoMassimoMensile;
    private double spesaAttualeMensile;
    private double estrattoConto; //quanto ancora deve essere saldato
    private double tassoInteresse; // % applicata se non saldo
    private static final long serialVersionUID = 1L;

    public CartaDiCredito(double saldoIniziale, Cliente cliente, double importoMassimoMensile, double tassoInteresse) {
        super(saldoIniziale, cliente);
        this.importoMassimoMensile = importoMassimoMensile;
        this.spesaAttualeMensile = 0;
        this.estrattoConto = 0;
        this.tassoInteresse = tassoInteresse;
    }

    public double getImportoMassimoMensile() {
        return importoMassimoMensile;
    }

    public void setImportoMassimoMensile(double importoMassimoMensile) {
        this.importoMassimoMensile = importoMassimoMensile;
    }

    public double getSpesaAttualeMensile() {
        return spesaAttualeMensile;
    }

    public void setSpesaAttualeMensile(double spesaAttualeMensile) {
        this.spesaAttualeMensile = spesaAttualeMensile;
    }

    public double getEstrattoConto() {
        return estrattoConto;
    }

    public void setEstrattoConto(double estrattoConto) {
        this.estrattoConto = estrattoConto;
    }

    public double getTassoInteresse() {
        return tassoInteresse;
    }

    public void setTassoInteresse(double tassoInteresse) {
        this.tassoInteresse = tassoInteresse;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CartaDiCredito that = (CartaDiCredito) o;
        return Double.compare(importoMassimoMensile, that.importoMassimoMensile) == 0 && Double.compare(spesaAttualeMensile, that.spesaAttualeMensile) == 0 && Double.compare(estrattoConto, that.estrattoConto) == 0 && Double.compare(tassoInteresse, that.tassoInteresse) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(importoMassimoMensile, spesaAttualeMensile, estrattoConto, tassoInteresse);
    }

    @Override
    public String toString() {
        return "CartaDiCredito{" +
                "importoMassimoMensile=" + importoMassimoMensile +
                ", spesaAttualeMensile=" + spesaAttualeMensile +
                ", estrattoConto=" + estrattoConto +
                ", tassoInteresse=" + tassoInteresse +
                "} " + super.toString();
    }

    @Override
    public void preleva(double importo) {
        if(this.getSpesaAttualeMensile() + importo > this.getImportoMassimoMensile()) {
            throw new IllegalArgumentException("Impossibile prelevare questa somma perché hai superato il limite di importo prelevabile mensilmente");
        }
        super.preleva(importo);
        this.spesaAttualeMensile += importo;
    }

    public void saldaEstrattoConto() throws SaldoInsufficienteException {
        if(this.getSaldo() >= this.estrattoConto) {
            super.preleva(estrattoConto);
            this.setEstrattoConto(0);
        } else {
            throw new IllegalArgumentException("Fondi insufficienti per saldare il debito");
        }
    }

    public void emettiEstrattoConto() {
        if(this.estrattoConto > 0) {
            this.estrattoConto += this.estrattoConto * this.tassoInteresse;
        }
        this.setSpesaAttualeMensile(0);
    }

    public void aggiungiSpesa(double importo) {
        this.estrattoConto += importo;
    }

    @Override
    public CartaDiCredito clone() {
        CartaDiCredito cloned = (CartaDiCredito) super.clone();
        return cloned;
    }
}
