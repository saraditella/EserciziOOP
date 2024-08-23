package controller;

import java.time.LocalDate;
import java.util.Objects;

public class ScommessaCalcistica extends Scommessa {
    private String competizione;
    private String squadraA;
    private String squadraB;
    private String scommessa;

    public ScommessaCalcistica(String codiceEvento, double sommaPuntata, double quotazioneScommessa, LocalDate data, String competizione, String squadraA, String squadraB, String scommessa) {
        super(codiceEvento, sommaPuntata, quotazioneScommessa, data);
        this.competizione = competizione;
        this.squadraA = squadraA;
        this.squadraB = squadraB;
        this.scommessa = scommessa;
    }

    public String getCompetizione() {
        return competizione;
    }

    public void setCompetizione(String competizione) {
        this.competizione = competizione;
    }

    public String getSquadraA() {
        return squadraA;
    }

    public void setSquadraA(String squadraA) {
        this.squadraA = squadraA;
    }

    public String getSquadraB() {
        return squadraB;
    }

    public void setSquadraB(String squadraB) {
        this.squadraB = squadraB;
    }

    public String getScommessa() {
        return scommessa;
    }

    public void setScommessa(String scommessa) {
        this.scommessa = scommessa;
    }

    @Override
    public String toString() {
        return "ScommessaCalcistica{" +
                "competizione='" + competizione + '\'' +
                ", squadraA='" + squadraA + '\'' +
                ", squadraB='" + squadraB + '\'' +
                ", scommessa=" + scommessa +
                "} " + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ScommessaCalcistica that = (ScommessaCalcistica) o;
        return scommessa == that.scommessa && Objects.equals(competizione, that.competizione) && Objects.equals(squadraA, that.squadraA) && Objects.equals(squadraB, that.squadraB);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), competizione, squadraA, squadraB, scommessa);
    }

    @Override
    public double calcolaVincita() {
        return this.getQuotazioneScommessa() * this.getSommaPuntata();
    }
}
