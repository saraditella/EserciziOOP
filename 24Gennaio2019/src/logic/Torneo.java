package logic;

import controller.PartitaBasket;
import controller.PartitaCalcio;
import controller.Squadra;
import exceptions.SquadraSenzaBudgetException;
import exceptions.SquadreUgualiException;

import java.util.*;

public class Torneo {
    private String nome;
    private List<Squadra> squadre;

    public Torneo(String nome) {
        this.nome = nome;
        this.squadre = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Squadra> getSquadre() {
        return squadre;
    }

    public void setSquadre(List<Squadra> squadre) {
        this.squadre = squadre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Torneo torneo = (Torneo) o;
        return Objects.equals(nome, torneo.nome) && Objects.equals(squadre, torneo.squadre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, squadre);
    }

    @Override
    public String toString() {
        return "Torneo{" +
                "nome='" + nome + '\'' +
                ", squadre=" + squadre +
                '}';
    }

    public void aggiungiSquadra(Squadra squadra) {
        if(!this.squadre.contains(squadra)) {
            this.squadre.add(squadra);
            this.squadre.sort(Comparator.comparing(Squadra::getPunti).reversed());
        } else {
            throw new RuntimeException("La squadra è già stata inserita nella lista delle squadre partecipanti al torneo");
        }
    }

    public void giocaPartita() throws SquadreUgualiException, SquadraSenzaBudgetException {
        if(this.squadre.size() < 2) {
            throw new RuntimeException("Servono almeno due squadre per giocare una partita");
        }
            Random rand = new Random();
            Squadra squadra1;
            Squadra squadra2;

            do{
                squadra1 = this.squadre.get(rand.nextInt(this.squadre.size()));
                squadra2 = this.squadre.get(rand.nextInt(this.squadre.size()));
            } while(squadra1.equals(squadra2));

            if(squadra1.getBudget() < 0 || squadra2.getBudget() < 0) {
                throw new SquadraSenzaBudgetException("Una delle due squadre non ha budget");
            }
            switch(rand.nextInt(2)) {
                case 0 -> {
                    PartitaBasket partitaBasket = new PartitaBasket(squadra1, squadra2);
                    partitaBasket.gioca();

                }
                case 1 -> {
                    PartitaCalcio partitaCalcio = new PartitaCalcio(squadra1, squadra2);
                    partitaCalcio.gioca();
                }
            }
        System.out.println("Giocata partita: " + squadra1.getNome() + " vs " + squadra2.getNome());

    }

    public String classifica() {
        String classifica = "Classifica per numero di punti ottenuti: ";
        for(int i = 0; i < this.squadre.size(); i++) {
            classifica += i + "° classificato: " + this.squadre.get(i).getNome() + " con " + this.squadre.get(i).getPunti() + " punti.\n";
        }
        return classifica;
    }

    public void giocaTutteLePartite() {
        for(int i = 0; i < squadre.size(); i++) {
            for(int j = i + 1; j < squadre.size(); j++) {
                Squadra squadra1 = squadre.get(i);
                Squadra squadra2 = squadre.get(j);

                PartitaBasket partitaBasket = null;
                try {
                    partitaBasket = new PartitaBasket(squadra1, squadra2);
                } catch (SquadreUgualiException e) {
                    throw new RuntimeException(e);
                }
                partitaBasket.gioca();
                System.out.println("Giocata partita BASKET: " + squadra1.getNome() + " vs " + squadra2.getNome());

                // Gioca calcio (con eccezione controllata)
                try {
                    PartitaCalcio partitaCalcio = new PartitaCalcio(squadra1, squadra2);
                    partitaCalcio.gioca();
                    System.out.println("Giocata partita CALCIO: " + squadra1.getNome() + " vs " + squadra2.getNome());
                } catch (SquadreUgualiException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        // Riordina classifica
        this.squadre.sort(Comparator.comparing(Squadra::getPunti).reversed());
    }
}




