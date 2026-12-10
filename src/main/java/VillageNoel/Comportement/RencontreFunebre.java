package main.java.VillageNoel.Comportement;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import main.java.VillageNoel.Bâtiments.Batiment;
import main.java.VillageNoel.Personnage.Lycanthrope;
import main.java.VillageNoel.Personnage.Personnage;
public class RencontreFunebre {

    private static final int PERTE_MAGIE_TEMOINS = 20;
    private static final int POIDS_REPOS = 5;
    private static final int POIDS_BRUYANT = 2;
    private static final Random ALEA = new Random();

    private RencontreFunebre() {
    }

    public static Personnage declencher(Batiment batiment, boolean nuit) {
        List<Personnage> humanoides = new ArrayList<>();
        List<Personnage> predateurs = new ArrayList<>();

        for (Personnage p : batiment.getPersonnagesPresents()) {
            if (p.estHumanoide()) {
                humanoides.add(p);
            } else if (nuit || !(p instanceof Lycanthrope)) {
                predateurs.add(p);
            }
        }

        if (humanoides.isEmpty() || predateurs.isEmpty()) {
            return null;
        }

        Personnage predateur = predateurs.get(ALEA.nextInt(predateurs.size()));
        Personnage victime = choisirVictime(humanoides);

        batiment.retirerPersonnage(victime);
        victime.quitterBatiment();
        System.out.println(predateur.getNom() + " a dévoré " + victime.getNom() + " !");

        for (Personnage temoin : humanoides) {
            if (temoin != victime) {
                temoin.voieDevore(PERTE_MAGIE_TEMOINS);
            }
        }
        return victime;
    }

    private static Personnage choisirVictime(List<Personnage> humanoides) {
        int total = 0;
        for (Personnage p : humanoides) {
            total += poids(p);
        }

        int tirage = ALEA.nextInt(total);
        for (Personnage p : humanoides) {
            tirage -= poids(p);
            if (tirage < 0) {
                return p;
            }
        }
        return humanoides.get(0);
    }

    private static int poids(Personnage p) {
        int poids = 1;
        if (p.getSeRepose()) {
            poids += POIDS_REPOS;
        }
        if (p.estBruyant()) {
            poids += POIDS_BRUYANT;
        }
        return poids;
    }
}
