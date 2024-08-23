package controller;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Scommessa {
    private String codiceEvento;
    private double sommaPuntata;
    private double quotazioneScommessa;
    private LocalDate dataEvento;

    public Scommessa(String codiceEvento, double sommaPuntata, double quotazioneScommessa, LocalDate data) {
        this.codiceEvento = codiceEvento;

        if(sommaPuntata > 0) {
            this.sommaPuntata = sommaPuntata;
        } else {
            throw new IllegalArgumentException("La somma puntata non è valida perché è negativa");
        }

        this.quotazioneScommessa = quotazioneScommessa;

        if(!data. isBefore(LocalDate.now())) {
            this.dataEvento = data;
        } else {
            throw new IllegalArgumentException("La data che si vuole impostare non è valida perché successiva alla data odierna");
        }

    }

    public String getCodiceEvento() {
        return codiceEvento;
    }

    public void setCodiceEvento(String codiceEvento) {
        this.codiceEvento = codiceEvento;
    }

    public double getSommaPuntata() {
        return sommaPuntata;
    }

    public void setSommaPuntata(double sommaPuntata) {
        if(sommaPuntata > 0) {
            this.sommaPuntata = sommaPuntata;
        } else {
            throw new IllegalArgumentException("La somma puntata non è valida perché è negativa");
        }
    }

    public double getQuotazioneScommessa() {
        return quotazioneScommessa;
    }

    public void setQuotazioneScommessa(double quotazioneScommessa) {
        this.quotazioneScommessa = quotazioneScommessa;
    }

    public LocalDate getDataEvento() {
        return dataEvento;
    }

    public void setDataEvento(LocalDate dataEvento) {
        if(!dataEvento.isBefore(LocalDate.now())) {
            this.dataEvento = dataEvento;
        } else {
            throw new IllegalArgumentException("La data selezionata non è valida perché successiva alla data odierna");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Scommessa scommessa = (Scommessa) o;
        return Double.compare(sommaPuntata, scommessa.sommaPuntata) == 0 && Double.compare(quotazioneScommessa, scommessa.quotazioneScommessa) == 0 && Objects.equals(codiceEvento, scommessa.codiceEvento) && Objects.equals(dataEvento, scommessa.dataEvento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceEvento, sommaPuntata, quotazioneScommessa, dataEvento);
    }

    @Override
    public String toString() {
        return "Scommessa{" +
                "codiceEvento='" + codiceEvento + '\'' +
                ", sommaPuntata=" + sommaPuntata +
                ", quotazioneScommessa=" + quotazioneScommessa +
                ", dataEvento=" + dataEvento +
                '}';
    }

    public abstract double calcolaVincita();
}
