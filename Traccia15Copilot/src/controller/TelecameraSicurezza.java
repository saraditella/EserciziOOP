package controller;

import exceptions.AffidabilitaNonCalcolabileException;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.Random;

public class TelecameraSicurezza extends DispositivoSmart {
    private int oreRegistrazioneSettimana;

    public TelecameraSicurezza(String idDispositivo, String ambiente, LocalDate dataUltimaManutenzione, String stato, int oreRegistrazioneSettimana) {
        super(idDispositivo, ambiente, dataUltimaManutenzione, stato);
        this.oreRegistrazioneSettimana = oreRegistrazioneSettimana;
    }

    public int getOreRegistrazioneSettimana() {
        return oreRegistrazioneSettimana;
    }

    public void setOreRegistrazioneSettimana(int oreRegistrazioneSettimana) {
        this.oreRegistrazioneSettimana = oreRegistrazioneSettimana;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TelecameraSicurezza that)) return false;
        if (!super.equals(o)) return false;
        return oreRegistrazioneSettimana == that.oreRegistrazioneSettimana;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), oreRegistrazioneSettimana);
    }

    @Override
    public String toString() {
        return "TelecameraSicurezza{" +
                "oreRegistrazioneSettimana=" + oreRegistrazioneSettimana +
                "} " + super.toString();
    }

    @Override
    public double calcolaAffidabilita() throws AffidabilitaNonCalcolabileException {
        if(this.getStato().equalsIgnoreCase("Disattivato")) {
            throw new AffidabilitaNonCalcolabileException("Impossibile calcolare l'affidabilià di un dispositivo disattivato");
        }
        return (this.getOreRegistrazioneSettimana() * 0.5) / ChronoUnit.DAYS.between(this.getDataUltimaManutenzione(), LocalDate.now());
    }

    @Override
    public void eseguiCicloOperativo() {
        Random rand = new Random();
        System.out.println("Sensore di temperatura avviato per il ciclo operativo");
        DayOfWeek oggi = LocalDate.now().getDayOfWeek();
        if(oggi == DayOfWeek.FRIDAY || oggi == DayOfWeek.SATURDAY) {
            this.setOreRegistrazioneSettimana(this.getOreRegistrazioneSettimana() - 2);
        }
    }
}
