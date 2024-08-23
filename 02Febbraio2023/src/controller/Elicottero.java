package controller;

import java.time.LocalDate;

public class Elicottero extends Aeromobile {
    private String destinazione;
    private String identificativoProprietario;

    public Elicottero(String destinazione, String identificativoProprietario) {
        this.destinazione = destinazione;
        this.identificativoProprietario = identificativoProprietario;
    }

    public Elicottero(LocalDate dataUltimaRevisione, LocalDate dataProssimoVolo, int numeroPasseggeriPrenotati, String destinazione, String identificativoProprietario) {
        super(dataUltimaRevisione, dataProssimoVolo, numeroPasseggeriPrenotati);
        this.destinazione = destinazione;
        this.identificativoProprietario = identificativoProprietario;
    }

    public String getDestinazione() {
        return destinazione;
    }

    public void setDestinazione(String destinazione) {
        this.destinazione = destinazione;
    }

    public String getIdentificativoProprietario() {
        return identificativoProprietario;
    }

    public void setIdentificativoProprietario(String identificativoProprietario) {
        this.identificativoProprietario = identificativoProprietario;
    }

    @Override
    public String toString() {
        return "Elicottero{" +
                "destinazione='" + destinazione + '\'' +
                ", identificativoProprietario='" + identificativoProprietario + '\'' +
                "} " + super.toString();
    }
}
