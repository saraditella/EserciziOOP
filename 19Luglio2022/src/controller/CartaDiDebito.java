package controller;

import exceptions.SaldoInsufficienteException;

import java.io.Serializable;
import java.util.Objects;

public class CartaDiDebito extends CartaDiCredito implements Serializable {
    private ContoBancario contoCorrente;
    private static final long serialVersionUID = 1L;

    public CartaDiDebito(double saldoIniziale, Cliente cliente, double importoMassimoMensile, double tassoInteresse, ContoBancario contoCorrente) {
        super(saldoIniziale, cliente, importoMassimoMensile, tassoInteresse);
        this.contoCorrente = contoCorrente;
    }

    public ContoBancario getContoCorrente() {
        return contoCorrente;
    }

    public void setContoCorrente(ContoBancario contoCorrente) {
        this.contoCorrente = contoCorrente;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        CartaDiDebito that = (CartaDiDebito) o;
        return Objects.equals(contoCorrente, that.contoCorrente);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), contoCorrente);
    }

    @Override
    public String toString() {
        return "CartaDiDebito{" +
                "contoCorrente=" + contoCorrente +
                "} " + super.toString();
    }

    @Override
    public void saldaEstrattoConto() throws SaldoInsufficienteException {
        double daSaldare = this.getSpesaAttualeMensile();

        if(contoCorrente.getSaldo() < daSaldare) {
            throw new SaldoInsufficienteException("Saldo insufficiente");
        }
        this.contoCorrente.preleva(daSaldare);
        this.versa(daSaldare);
        super.saldaEstrattoConto();
    }

    @Override
    public CartaDiDebito clone() {
        CartaDiDebito cloned = (CartaDiDebito) super.clone();
        cloned.contoCorrente = contoCorrente.clone();
        return cloned;
    }
}
