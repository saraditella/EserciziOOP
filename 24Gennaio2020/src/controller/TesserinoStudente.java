package controller;

import exceptions.SaldoInsufficienteException;
import exceptions.TesserinoScadutoException;

import java.time.LocalDate;
import java.util.Objects;

public class TesserinoStudente extends Tesserino {
    private String matricola;
    private double saldo;
    private String fascia;
    private boolean bonus;
    private LocalDate scadenza;

    public TesserinoStudente(String codice, String nome, String cognome, String matricola, double saldo, String fascia, boolean bonus, LocalDate scadenza) {
        super(codice, nome, cognome);
        this.matricola = matricola;
        this.saldo = saldo;
        this.fascia = fascia;
        this.bonus = bonus;
        this.scadenza = scadenza;
    }

    public String getMatricola() {
        return matricola;
    }

    public void setMatricola(String matricola) {
        this.matricola = matricola;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getFascia() {
        return fascia;
    }

    public void setFascia(String fascia) {
        this.fascia = fascia;
    }

    public boolean isBonus() {
        return bonus;
    }

    public void setBonus(boolean bonus) {
        this.bonus = bonus;
    }

    public LocalDate getScadenza() {
        return scadenza;
    }

    public void setScadenza(LocalDate scadenza) {
        this.scadenza = scadenza;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        TesserinoStudente that = (TesserinoStudente) o;
        return Double.compare(saldo, that.saldo) == 0 && fascia == that.fascia && bonus == that.bonus && Objects.equals(matricola, that.matricola) && Objects.equals(scadenza, that.scadenza);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), matricola, saldo, fascia, bonus, scadenza);
    }

    @Override
    public String toString() {
        return "TesserinoStudente{" +
                "matricola='" + matricola + '\'' +
                ", saldo=" + saldo +
                ", fascia=" + fascia +
                ", bonus=" + bonus +
                ", scadenza=" + scadenza +
                "} " + super.toString();
    }

    @Override
    public double paga() throws TesserinoScadutoException {
        if(this.getScadenza().isBefore(LocalDate.now())) {
            throw new TesserinoScadutoException("Il tesserino è scaduto");
        }
        if(this.getSaldo() < this.calcolaPrezzo()) {
            throw new SaldoInsufficienteException("Il saldo risulta insufficiente per questo pasto");
        }

        this.setSaldo(this.getSaldo() - this.calcolaPrezzo());
        return(this.calcolaPrezzo());
    }


    public double calcolaPrezzo() {
        double prezzoPasto = 0.0;
        if(this.getFascia().equalsIgnoreCase("A")) {
            prezzoPasto = 2.50;
        } else if (this.getFascia().equalsIgnoreCase("B")) {
            prezzoPasto = 1.50;
        }

        if(this.isBonus()) {
            prezzoPasto -= 1;
        }
        return prezzoPasto;
    }


    public void versa(double x) {
        if(x < 0) {
            throw new RuntimeException("Impossibile aggiungere una somma negativa al saldo");
        }
        this.setSaldo(this.getSaldo() + x);
    }
}
