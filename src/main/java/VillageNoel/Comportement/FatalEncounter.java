package main.java.VillageNoel.Comportement;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import main.java.VillageNoel.Bâtiments.Building;
import main.java.VillageNoel.Personnage.Lycanthrope;
import main.java.VillageNoel.Personnage.Character;

/** Résout une attaque en sélectionnant une victime selon son état et en pénalisant les témoins. */
public class FatalEncounter {

    private static final int witness_magic_loss = 20;
    private static final int resting_weight = 5;
    private static final int noisy_weight = 2;
    private static final Random random = new Random();

    private FatalEncounter() {
    }

    /**
     * Retourne la victime, ou null si aucun humanoïde et prédateur éligibles ne cohabitent.
     * Le jour, les lycanthropes ne sont pas prédateurs; la nuit, tous les non-humanoïdes le sont.
     */
    public static Character trigger(Building building, boolean is_night) {
        List<Character> humanoids = new ArrayList<>();
        List<Character> predators = new ArrayList<>();

        for (Character character : building.getPresentCharacters()) {
            if (character.isHumanoid()) {
                humanoids.add(character);
            } else if (is_night || !(character instanceof Lycanthrope)) {
                predators.add(character);
            }
        }

        if (humanoids.isEmpty() || predators.isEmpty()) {
            return null;
        }

        Character predator = predators.get(random.nextInt(predators.size()));
        Character victim = chooseVictim(humanoids);

        building.removeCharacter(victim);
        victim.leaveBuilding();
        System.out.println(predator.getName() + " a dévoré " + victim.getName() + " !");

        for (Character witness : humanoids) {
            if (witness != victim) {
                witness.reactToDevouring(witness_magic_loss);
            }
        }
        return victim;
    }

    private static Character chooseVictim(List<Character> humanoids) {
        // Le tirage est proportionnel au poids, ce qui favorise le repos et le bruit.
        int total = 0;
        for (Character character : humanoids) {
            total += weight(character);
        }

        int draw = random.nextInt(total);
        for (Character character : humanoids) {
            draw -= weight(character);
            if (draw < 0) {
                return character;
            }
        }
        return humanoids.get(0);
    }

    private static int weight(Character character) {
        int weight = 1;
        if (character.isResting()) {
            weight += resting_weight;
        }
        if (character.isNoisy()) {
            weight += noisy_weight;
        }
        return weight;
    }
}
