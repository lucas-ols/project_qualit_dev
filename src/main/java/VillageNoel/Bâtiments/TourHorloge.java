package main.java.VillageNoel.Bâtiments;

import java.util.ArrayList;
import main.java.VillageNoel.Personnage.Personnage;
import main.java.VillageNoel.Enum.Colours;

public final class TourHorloge extends Batiment {
    private static final TourHorloge TOUR = new TourHorloge();
    public int nombre_tour;

    private TourHorloge() {
        super(50, 0, true);
        this.nombre_tour = 0;
    }

    @Override
    public Boolean accepter(Personnage p) {
        return false;
    }

    // Synchronisé pour éviter les conflits d'accès concurrentiels
    public synchronized int totMagieNoel(ArrayList<Batiment> bat) {
        int somme = 0;
        for (Batiment b : bat) somme += b.getTotalMagieNoel();

        System.out.println("\n" +
            Colours.GRAY.getValue() + "╔══════════════════════════════════════════════════════════════════════╗\n" +
            "║                    " + Colours.WHITE.getValue() + "RÉSULTATS DU TOUR" + Colours.GRAY.getValue() + "                                 ║\n" +
            "║    " + Colours.WHITE.getValue() + "Magie de Noël totale : " + Colours.YELLOW.getValue() + somme + " points" + Colours.GRAY.getValue() + "                                 ║\n" +
            "║    " + Colours.WHITE.getValue() + "Tour actuel : " + Colours.YELLOW.getValue() + this.nombre_tour + Colours.GRAY.getValue() + "                                                   ║\n" +
            "╚══════════════════════════════════════════════════════════════════════╝\n" + Colours.RESET.getValue());
        return somme;
    }

    public synchronized void augmentTour() {
        this.nombre_tour++;
    }

    public synchronized void getHeure() {
        System.out.println("\n" +
            Colours.GRAY.getValue() + "╔══════════════════════════════════════════════════════════════════════╗\n" +
            "║                          " + Colours.WHITE.getValue() + "L'HORLOGE SONNE" + Colours.GRAY.getValue() + "                             ║\n" +
            "║                          " + Colours.WHITE.getValue() + "Il est " + this.nombre_tour + " heure(s)" + Colours.GRAY.getValue() + "	                       ║\n" +
            "╚══════════════════════════════════════════════════════════════════════╝\n" + Colours.RESET.getValue());
    }

    public static TourHorloge getInstance() {
        return TOUR;
    }

    @Override
    public double getProba() {
        return 0.10;
    }
}