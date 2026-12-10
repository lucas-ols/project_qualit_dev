package main.java.VillageNoel.Bâtiments;

import java.util.ArrayList;
import main.java.VillageNoel.Personnage.Character;
import main.java.VillageNoel.Enum.Colors;

/** Horloge unique du village, responsable du compteur de tours et du bilan de magie. */
public final class ClockTower extends Building {
    private static final ClockTower instance = new ClockTower();
    public int turn_count;

    private ClockTower() {
        super(50, 0, true);
        this.turn_count = 0;
    }

    @Override
    public Boolean accepts(Character character) {
        return false;
    }

    /** Calcule et affiche le bilan sous le même verrou que les mises à jour de l'horloge. */
    public synchronized int calculateTotalChristmasMagic(ArrayList<Building> buildings) {
        int total = 0;
        for (Building building : buildings) total += building.getTotalChristmasMagic();

        System.out.println("\n" +
            Colors.GRAY.getValue() + "╔══════════════════════════════════════════════════════════════════════╗\n" +
            "║                    " + Colors.WHITE.getValue() + "RÉSULTATS DU TOUR" + Colors.GRAY.getValue() + "                                 ║\n" +
            "║    " + Colors.WHITE.getValue() + "Magie de Noël totale : " + Colors.YELLOW.getValue() + total + " points" + Colors.GRAY.getValue() + "                                 ║\n" +
            "║    " + Colors.WHITE.getValue() + "Tour actuel : " + Colors.YELLOW.getValue() + this.turn_count + Colors.GRAY.getValue() + "                                                   ║\n" +
            "╚══════════════════════════════════════════════════════════════════════╝\n" + Colors.RESET.getValue());
        return total;
    }

    public synchronized void advanceHour() {
        this.turn_count++;
    }

    public synchronized void displayHour() {
        System.out.println("\n" +
            Colors.GRAY.getValue() + "╔══════════════════════════════════════════════════════════════════════╗\n" +
            "║                          " + Colors.WHITE.getValue() + "L'HORLOGE SONNE" + Colors.GRAY.getValue() + "                             ║\n" +
            "║                          " + Colors.WHITE.getValue() + "Il est " + this.turn_count + " heure(s)" + Colors.GRAY.getValue() + "	                       ║\n" +
            "╚══════════════════════════════════════════════════════════════════════╝\n" + Colors.RESET.getValue());
    }

    public static ClockTower getInstance() {
        return instance;
    }

    @Override
    public double getProbability() {
        return 0.10;
    }
}