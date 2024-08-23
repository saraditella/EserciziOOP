package logic;

import controller.Passeggero;
import controller.Volo;
import exceptions.*;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class CompagniaAerea {
    private List<Passeggero> passeggeri;
    private List<Volo> voli;
    private String nome;
    private double incassoCompagnia;
    private int numeroPasseggeridellaCompagnia;

    public CompagniaAerea(List<Passeggero> passeggeri, List<Volo> voli, String nome, double incassoCompagnia, int numeroPasseggeridellaCompagnia) {
        this.passeggeri = passeggeri;
        this.voli = voli;
        this.nome = nome;
        this.incassoCompagnia = incassoCompagnia;
        this.numeroPasseggeridellaCompagnia = numeroPasseggeridellaCompagnia;
    }

    public List<Passeggero> getPasseggeri() {
        return passeggeri;
    }

    public void setPasseggeri(List<Passeggero> passeggeri) {
        this.passeggeri = passeggeri;
    }

    public List<Volo> getVoli() {
        return voli;
    }

    public void setVoli(List<Volo> voli) {
        this.voli = voli;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getIncassoCompagnia() {
        return incassoCompagnia;
    }

    public void setIncassoCompagnia(double incassoCompagnia) {
        this.incassoCompagnia = incassoCompagnia;
    }

    public int getNumeroPasseggeridellaCompagnia() {
        return numeroPasseggeridellaCompagnia;
    }

    public void setNumeroPasseggeridellaCompagnia(int numeroPasseggeridellaCompagnia) {
        this.numeroPasseggeridellaCompagnia = numeroPasseggeridellaCompagnia;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CompagniaAerea that = (CompagniaAerea) o;
        return Double.compare(incassoCompagnia, that.incassoCompagnia) == 0 && numeroPasseggeridellaCompagnia == that.numeroPasseggeridellaCompagnia && Objects.equals(passeggeri, that.passeggeri) && Objects.equals(voli, that.voli) && Objects.equals(nome, that.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(passeggeri, voli, nome, incassoCompagnia, numeroPasseggeridellaCompagnia);
    }

    @Override
    public String toString() {
        return "CompagniaAerea{" +
                "passeggeri=" + passeggeri +
                ", voli=" + voli +
                ", nome='" + nome + '\'' +
                ", incassoCompagnia=" + incassoCompagnia +
                ", numeroPasseggeridellaCompagnia=" + numeroPasseggeridellaCompagnia +
                '}';
    }

    public void aggiungiPasseggero(Passeggero passeggero) {
        for(Passeggero p : passeggeri) {
            if(p.getCognome().equals(passeggero.getCognome()) && p.getNome().equals(passeggero.getNome())) {
               throw new InserimentoPasseggeroException("Passeggero già presente");
            }
        }

        this.passeggeri.add(passeggero);
        Comparator<Passeggero> comparator = Comparator.comparing(Passeggero::getCognome);
        this.passeggeri.sort(comparator);
    }

    public void aggiungiVolo(Volo volo) {
        for(Volo v : this.voli) {
            if(v.getCodiceVolo().equals(volo.getCodiceVolo())) {
                throw new InserimentoVoloException("Volo già presente");
            }
        }
        this.voli.add(volo);
        Comparator<Volo> comparator = Comparator.comparing(Volo::getData);
        this.voli.sort(comparator);
    }

    public void prenotaVolo(String codiceVolo, Passeggero passeggero, String classe) throws LimitePuntiFedeltaException, ClasseIndisponibileException {
        for(Volo v : this.voli) {
            if(v.getCodiceVolo().equals(codiceVolo)) {
                if(classe.equalsIgnoreCase("Economy") && v.getPostiDisponibiliEconomy() == 0) {
                    throw new OverbookingException("I posti in economy sono terminati.");
                } else if(classe.equalsIgnoreCase("Business") && v.getPostiDisponibiliBusiness() == 0) {
                    throw new OverbookingException("I posti in business sono terminati.");
                }
                passeggero.guadagnaPunti(v.getMiglia());
                v.riduciPostiDisponibili(classe);
                this.aggiungiPasseggero(passeggero);
                this.setIncassoCompagnia(this.getIncassoCompagnia() + v.calcolaPrezzoBiglietto(classe));
                if(passeggeri.contains(passeggero)) {
                    this.setNumeroPasseggeridellaCompagnia(this.getNumeroPasseggeridellaCompagnia() + 1);
                    this.aggiungiPasseggero(passeggero);
                }
                break;
            }
        }


    }
}
