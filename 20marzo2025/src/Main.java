import exceptions.GiocatoreException;
import exceptions.NomeDuplicatoException;
import logic.GestoreSquadra;
import model.Attaccante;
import model.Centrocampista;
import model.Portiere;

import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        try {
            GestoreSquadra grifondoro = new GestoreSquadra("Grifondoro", 7);
            GestoreSquadra serpeverde = new GestoreSquadra("Serpeverde", 7);
            GestoreSquadra tassorosso = new GestoreSquadra("Tassorosso", 7);
            GestoreSquadra corvonero = new GestoreSquadra("Corvonero", 7);

            popolaSquadra(grifondoro);
            popolaSquadra(serpeverde);
            popolaSquadra(tassorosso);
            popolaSquadra(corvonero);

            //Semifinali Grifondoro vs Serpeverde
            System.out.println("---PRIMA SEMIFINALE: Grifondoro vs Serpeverde---");
            List<String> cronaca1 = grifondoro.eseguiPartita(serpeverde);
            cronaca1.forEach(System.out::println);
            GestoreSquadra vincitore1 = trovaVincitore(grifondoro, serpeverde);

            //Semifinali Tassorosso vs Corvonero
            System.out.println("---SECONDA SEMIFINALE: Tassorosso vs Corvonero---");
            List<String> cronaca2 = tassorosso.eseguiPartita(corvonero);
            cronaca2.forEach(System.out::println);
            GestoreSquadra vincitore2 = trovaVincitore(tassorosso, corvonero);


            //finali
            System.out.println("---FINALE---");
            List<String> cronacaFinale = vincitore1.eseguiPartita(vincitore2);
            cronacaFinale.forEach(System.out::println);



        } catch (NomeDuplicatoException | GiocatoreException e) {
            System.err.println(e.getMessage());
        }
    }

    private static final Random rand = new Random();

    private static void popolaSquadra(GestoreSquadra gs) throws NomeDuplicatoException {
        gs.addGiocatore(new Portiere(gs.getNome() + "_Portiere", 100, rand.nextInt(100-1+1) + 1));

        for(int i = 0; i < 3; i++) {
            gs.addGiocatore(new Centrocampista(gs.getNome() + "_Centrocampista" + i, 100, rand.nextInt(100-1+1) + 1));
            gs.addGiocatore(new Attaccante(gs.getNome() + "_Attaccante"+ i, 100, rand.nextInt(100-1+1) + 1));
        }

    }

    private static GestoreSquadra trovaVincitore(GestoreSquadra gs1, GestoreSquadra gs2) {
            return gs1.getGiocatori().isEmpty() ? gs2 : gs1;
    }
}