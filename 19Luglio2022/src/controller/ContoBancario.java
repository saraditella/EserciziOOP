package controller;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ContoBancario implements Cloneable, Serializable {
   private double saldo;
   private Cliente intestatario;
   private static final long serialVersionUID = 1L;

    public ContoBancario(double saldoIniziale, Cliente cliente) {
        this.saldo = saldoIniziale;
        this.intestatario = cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Cliente getIntestatario() {
        return intestatario;
    }

    public void setIntestatario(Cliente intestatario) {
        this.intestatario = intestatario;
    }

    public void versa(double importo) {
        this.setSaldo(this.getSaldo() + importo);
    }

    public void preleva(double importo) {
        if(importo > this.getSaldo()) {
            throw new RuntimeException("Il saldo è minore dell'importo che si vuole prelevare");
        }
        this.setSaldo(this.getSaldo() - importo);
    }

    public void accreditaInteressi(double tassoPercentuale) {
        if(tassoPercentuale > 0) {
            double interessi = this.getSaldo() * tassoPercentuale / 100.0;
            this.setSaldo(this.getSaldo() + interessi);
        }
    }

    public void addebitaSpese(double tassoPercentuale) {
        if(tassoPercentuale > 0) {
            double spesa = this.getSaldo() * tassoPercentuale / 100.0;
            this.setSaldo(this.getSaldo() - spesa);
        }
    }

    @Override
    public ContoBancario clone() {
        try {
            ContoBancario cloned = (ContoBancario) super.clone();
            cloned.intestatario = intestatario.clone();
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
