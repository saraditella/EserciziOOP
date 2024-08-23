package controller;

import java.time.LocalDate;
import java.time.Period;
import java.util.GregorianCalendar;
import java.util.Objects;

public abstract class Aeromobile {
    LocalDate dataUltimaRevisione;
    LocalDate dataProssimoVolo;
    int numeroPasseggeriPrenotati;

    public Aeromobile() {
        this.dataUltimaRevisione = LocalDate.now();
        this.dataProssimoVolo = null;
        this.numeroPasseggeriPrenotati = 0;
    }

    public Aeromobile(LocalDate dataUltimaRevisione, LocalDate dataProssimoVolo, int numeroPasseggeriPrenotati) {
        if(dataUltimaRevisione.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La data dell'ultima revisione non può essere successiva alla data odierna");
        }
        this.dataUltimaRevisione = dataUltimaRevisione;

        if(dataProssimoVolo.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La data del prossimo volo non può essere precedente alla data odierna");
        }
        this.dataProssimoVolo = dataProssimoVolo;
        this.numeroPasseggeriPrenotati = numeroPasseggeriPrenotati;
    }

    public LocalDate getDataUltimaVersione() {
        return dataUltimaRevisione;
    }

    public void setDataUltimaVersione(LocalDate dataUltimaRevisione) {
        this.dataUltimaRevisione = dataUltimaRevisione;
    }

    public LocalDate getDataProssimoVolo() {
        return dataProssimoVolo;
    }

    public void setDataProssimoVolo(LocalDate dataProssimoVolo) {
        this.dataProssimoVolo = dataProssimoVolo;
    }

    public int getNumeroPasseggeriPrenotati() {
        return numeroPasseggeriPrenotati;
    }

    public void setNumeroPasseggeriPrenotati(int numeroPasseggeriPrenotati) {
        this.numeroPasseggeriPrenotati = numeroPasseggeriPrenotati;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Aeromobile that = (Aeromobile) o;
        return numeroPasseggeriPrenotati == that.numeroPasseggeriPrenotati && Objects.equals(dataUltimaRevisione, that.dataUltimaRevisione) && Objects.equals(dataProssimoVolo, that.dataProssimoVolo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataUltimaRevisione, dataProssimoVolo, numeroPasseggeriPrenotati);
    }

    @Override
    public String toString() {
        return "Aeromobile{" +
                "dataUltimaVersione=" + dataUltimaRevisione +
                ", dataProssimoVolo=" + dataProssimoVolo +
                ", numeroPasseggeriPrenotati=" + numeroPasseggeriPrenotati +
                '}';
    }

    public boolean isExpiredRevision() {
        Period periodoRevisione  = Period.between(dataUltimaRevisione, LocalDate.now());
        int anniPeriodoRevisione = periodoRevisione.getYears();
            if(anniPeriodoRevisione < 3) {
                return true;
            }
            return false;
    }

}


