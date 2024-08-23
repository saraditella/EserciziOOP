package controller;

import exceptions.ImpattoNonCalcolabileException;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Objects;
import java.util.Random;

public class ColoniaIndustriale extends ColoniaBio {
    private int efficienzaProduzione;
    private boolean usoBioreattore;

    public ColoniaIndustriale(String codiceColonia, String nome, LocalDate dataInoculo, int durataCrescitaOre, String stato, int efficienzaProduzione, boolean usoBioreattore) {
        super(codiceColonia, nome, dataInoculo, durataCrescitaOre, stato);
        this.efficienzaProduzione = efficienzaProduzione;
        this.usoBioreattore = usoBioreattore;
    }

    public int getEfficienzaProduzione() {
        return efficienzaProduzione;
    }

    public void setEfficienzaProduzione(int efficienzaProduzione) {
        this.efficienzaProduzione = efficienzaProduzione;
    }

    public boolean isUsoBioreattore() {
        return usoBioreattore;
    }

    public void setUsoBioreattore(boolean usoBioreattore) {
        this.usoBioreattore = usoBioreattore;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ColoniaIndustriale that)) return false;
        if (!super.equals(o)) return false;
        return efficienzaProduzione == that.efficienzaProduzione && usoBioreattore == that.usoBioreattore;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), efficienzaProduzione, usoBioreattore);
    }

    @Override
    public String toString() {
        return "ColoniaIndustriale{" +
                "efficienzaProduzione=" + efficienzaProduzione +
                ", usoBioreattore=" + usoBioreattore +
                "} " + super.toString();
    }

    @Override
    public double calcolaImpatto() throws ImpattoNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Sospesa")) {
            throw new ImpattoNonCalcolabileException("Impossibile calcolare l'impatto di una colonia sospesa");
        }
        return this.getEfficienzaProduzione() * 3 + (this.isUsoBioreattore()? 15 : 0);
    }

    @Override
    public void test() {
        DayOfWeek oggi = LocalDate.now().getDayOfWeek();
        if(oggi == DayOfWeek.SUNDAY || oggi == DayOfWeek.WEDNESDAY) {
            this.setEfficienzaProduzione(this.getEfficienzaProduzione() + 2);
            System.out.println("Colonia Industriale testata");
        }
    }
}
