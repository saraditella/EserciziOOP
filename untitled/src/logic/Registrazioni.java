package logic;

import controller.Membro;
import controller.NonMembro;
import controller.Registrazione;
import controller.Studente;
import exceptions.InvalidParameterException;
import exceptions.RegistrationException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Registrazioni {
    private List<Registrazione> registrazioni;

    public Registrazioni() {
        this.registrazioni = new ArrayList<Registrazione>();
    }

    public List<Registrazione> getRegistrazioni() {
        return registrazioni;
    }

    public void setRegistrazioni(List<Registrazione> registrazioni) {
        this.registrazioni = registrazioni;
    }

    public void aggiungiRegistrazione(Registrazione r) {
        for(Registrazione registrazione : this.registrazioni) {
            if(r.getNome().equals(registrazione.getNome()) && r.getCognome().equals(registrazione.getCognome())) {
                throw new RegistrationException("La registrazione di " + r.getNome() + " " + r.getCognome() + " è gia stata inserita tra le registrazioni");
            }

        }
        this.registrazioni.add(r);
        this.registrazioni.sort(Comparator.comparing(Registrazione::getCognome));

    }

    public double dammiTotale() {
        double totale = 0.0;

        for(Registrazione r : this.registrazioni) {
            totale += r.calcolaCosto();
        }

        return totale;
    }

    public double dammiTotalePerTipoPartecipante(String tipo) throws InvalidParameterException {
        double totale = 0.0;

        for(Registrazione r : this.registrazioni) {
            switch (tipo) {
                case "Studente" -> {
                   if(r instanceof Studente) {
                       totale += r.calcolaCosto();
                       break;
                   }
                }
                case "Membro" -> {
                    if(r instanceof Membro) {
                        totale += r.calcolaCosto();
                        break;
                    }
                }
                case "NonMembro" -> {
                    if(r instanceof NonMembro) {
                        totale += r.calcolaCosto();
                        break;
                    }
                }
                default -> {
                    throw new InvalidParameterException("Parametro non valido");
                }
            };
        }
        return totale;
    }

    public double dammiTotalePerTipoPartecipanteLambda(String tipo) {
        double totale;
        switch (tipo) {
            case "Studente" -> {
                totale = registrazioni.stream().filter(r -> r instanceof Studente).mapToDouble(Registrazione::calcolaCosto).sum();
            }
            case "Membro" -> {
                totale = registrazioni.stream().filter(r -> r instanceof Membro).mapToDouble(Registrazione::calcolaCosto).sum();
            }
            case "NonMembro" -> {
                totale = registrazioni.stream().filter(r -> r instanceof NonMembro).mapToDouble(Registrazione::calcolaCosto).sum();
            }
            default -> throw new IllegalStateException("Unexpected value: " + tipo);
        };
         return totale;
    }

    public double dammiTotalePerTipoRegistrazione(int x) throws InvalidParameterException {
        double totale = 0.0;
        if(x < 0 || x > 1) {
            throw new InvalidParameterException("Parametro non valido");
        }
        for(Registrazione r : this.registrazioni) {

            if(x == 0 && !r.isInRitardo()|| x == 1 && r.isInRitardo()) {
                totale += r.calcolaCosto();
            }
        }
        return totale;
    }

    public double dammiTotalePerTipoRegistrazioneLambda(int x) throws InvalidParameterException {
        double totale = 0.0;
        switch(x) {
            case 0 -> {
                totale = registrazioni.stream().filter(r -> !r.isInRitardo()).mapToDouble(Registrazione::calcolaCosto).sum();
            }
            case 1 -> {
                totale = registrazioni.stream().filter(Registrazione::isInRitardo).mapToDouble(Registrazione::calcolaCosto).sum();
            }
            default -> {
                throw new InvalidParameterException("Parametro non valido");
            }
        }

        return totale;
    }

    public Registrazione cerca(String cognome) {
     for(Registrazione r : registrazioni) {
         if(r.getCognome().equals(cognome)) {
             return r;
         }
     }
     return null;
    }

    public Registrazione cercaLambda(String cognome) {
        return registrazioni.stream().filter(r -> r.getCognome().equals(cognome)).findFirst().orElse(null);
    }
}
