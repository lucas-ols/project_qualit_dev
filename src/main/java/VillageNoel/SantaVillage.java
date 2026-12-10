package main.java.VillageNoel;

import java.util.*;
import java.util.concurrent.*;
import main.java.VillageNoel.Bâtiments.*;
import main.java.VillageNoel.Enum.*;
import main.java.VillageNoel.Personnage.Character;
import main.java.VillageNoel.Personnage.*;

/**
 * Orchestre les tours du village, de ses évolutions parallèles aux actions du joueur.
 */
public class SantaVillage {
    private static final Random random = new Random();
    public static int fatal_encounter_count = 0;
    public static StringBuilder display_buffer = new StringBuilder();

    //Séparateur dans les prints
    private static final String separator = "└─> ";

    //Prints colorés en fonctions de l'importance du print
    private static void printHeader(StringBuilder output_buffer, String message) {
        output_buffer.append("\n").append(Colors.YELLOW.getValue()).append(message).append(Colors.RESET.getValue());
    }

    private static void printText(StringBuilder output_buffer, String message) {
        output_buffer.append("\n\t").append(separator).append(Colors.WHITE.getValue()).append(message).append(Colors.RESET.getValue());
    }

    private static void printError(StringBuilder output_buffer, String message) {
        output_buffer.append("\n\t").append(separator).append(Colors.RED.getValue()).append(message).append(Colors.RESET.getValue());
    }

    private static void printReward(StringBuilder output_buffer, String message) {
        output_buffer.append("\n\t").append(separator).append(Colors.GREEN.getValue()).append(message).append(Colors.RESET.getValue());
    }

    /** Affiche et vide le tampon partagé sous verrou. */
    private static void printAndClear(StringBuilder output_buffer) {
        synchronized (display_buffer) {
            if (!output_buffer.isEmpty()) {
                System.out.println(output_buffer.toString());
            }
            output_buffer.delete(0, output_buffer.length());
        }
    }

    // Évolutions aléatoires et traitements exécutés pendant le tour.

    private static void increaseHungerRandomly(ArrayList<Character> characters) {
        display_buffer.delete(0, display_buffer.length());
        ArrayList<String> hungry_names = new ArrayList<>();
        ArrayList<Character> to_remove = new ArrayList<>();

        // Itération sur une copie pour éviter ConcurrentModificationException
        List<Character> characters_copy = new ArrayList<>(characters);
        for (Character character : characters_copy) {
            if (random.nextDouble() < 0.3) {
                character.increaseHunger(10);
                if(character.getHunger() == 100){
                    to_remove.add(character);
                    printError(display_buffer, character.getName() + " est mort de faim et a été retiré.");
                } else {
                    hungry_names.add(character.getName());
                }
            }
        }

        // Suppression après l'itération
        characters.removeAll(to_remove);

        if (!hungry_names.isEmpty()) {
            printHeader(display_buffer, "Certains personnages ont faim...");
            for (String name : hungry_names) {
                printText(display_buffer, name + " a faim");
            }
            printAndClear(display_buffer);
        }
    }

    private static void increaseFatigueRandomly(ArrayList<Character> characters) {
        display_buffer.delete(0, display_buffer.length());
        ArrayList<String> tired_names = new ArrayList<>();
        List<Character> characters_copy = new ArrayList<>(characters);
        for (Character character : characters_copy) {
            if (random.nextDouble() < 0.4) {
                character.increaseFatigue(10);
                tired_names.add(character.getName());
            }
        }
        if (!tired_names.isEmpty()) {
            printHeader(display_buffer, "Certains personnages sont fatigués...");
            for (String name : tired_names) {
                printText(display_buffer, name + " se sent fatigué");
            }
            printAndClear(display_buffer);
        }
    }

    private static void emitSoundsRandomly(ArrayList<Character> characters) {
        display_buffer.delete(0, display_buffer.length());
        ArrayList<String> sounds = new ArrayList<>();
        List<Character> characters_copy = new ArrayList<>(characters);
        for (Character character : characters_copy) {
            if (random.nextDouble() < 0.1 && !character.getClass().getSimpleName().equals("Lycanthrope")) {
                sounds.add(character.emitSound());
            }
        }
        if (!sounds.isEmpty()) {
            printHeader(display_buffer, "Des bruits retentissent dans le village...");
            for (String sound : sounds) {
                printText(display_buffer, sound);
            }
            printAndClear(display_buffer);
        }
    }

    private static void dirtyBuildingsRandomly(ArrayList<Building> buildings) {
        List<Building> buildings_copy = new ArrayList<>(buildings);
        for (Building building : buildings_copy) {
            building.changeCleanliness();
        }
    }

    private static void applyAutomaticEffects(ArrayList<Character> characters) {
        display_buffer.delete(0, display_buffer.length());
        printHeader(display_buffer, "Les villageois sont actifs...");
        List<Character> characters_copy = new ArrayList<>(characters);
        for (Character character : characters_copy) {
            int added_magic = character.performActivity(display_buffer);
            if (added_magic > 0) {
                printReward(display_buffer, "+" + added_magic + " magie de Noël !");
            }
        }
        printAndClear(display_buffer);
    }

    private static void feedCharacters(ArrayList<Building> buildings) {
        display_buffer.delete(0, display_buffer.length());
        printHeader(display_buffer, "Heure du repas à la confiserie !");
        List<Building> buildings_copy = new ArrayList<>(buildings);
        for (Building building : buildings_copy) {
            if (building.getClass().getSimpleName().equals("Confectionery")) {
                Confectionery confectionery = (Confectionery) building;
                List<Character> characters_copy = new ArrayList<>(building.getPresentCharacters());
                for (Character character : characters_copy) {
                    if (!character.getClass().getSimpleName().equals("Lycanthrope")) {
                        Food[] foods = Food.values();
                        Food food = foods[random.nextInt(foods.length)];
                        character.eat(food, display_buffer);
                    }
                }
            }
        }
        printAndClear(display_buffer);
    }

    private static void moveRandomly(ArrayList<Character> characters, ArrayList<Building> buildings) {
        display_buffer.delete(0, display_buffer.length());
        printHeader(display_buffer, "Les habitants du village se déplacent...");
        List<Character> characters_copy = new ArrayList<>(characters);
        List<Building> buildings_copy = new ArrayList<>(buildings);
        for (Character character : characters_copy) {
            Building new_location = buildings_copy.get(random.nextInt(buildings_copy.size()));
            if (!new_location.getCleanliness().equals(Cleanliness.BAD)) {
                if(character.move(new_location)) {
                   printText(display_buffer, character.getName() + " s'est déplacé vers " + new_location.getFrenchDisplayName());
                }
            }
        }
        printAndClear(display_buffer);
    }

    private static void checkSnowmanMelting(ArrayList<Building> buildings) {
        display_buffer.delete(0, display_buffer.length());
        printHeader(display_buffer, "Vérification de la fonte des bonhommes de neige...");
        List<Building> buildings_copy = new ArrayList<>(buildings);
        for (Building building : buildings_copy) {
            List<Character> characters = new ArrayList<>(building.getPresentCharacters());
            ArrayList<Character> characters_to_remove = new ArrayList<>();
            for (Character character : characters) {
                if (character instanceof Snowman) {
                    Snowman snowman = (Snowman) character;
                    snowman.checkIndoorStatus();
                    if (snowman.isMelted()) {
                        characters_to_remove.add(character);
                    }
                }
            }
            synchronized (building) {
                for (Character character : characters_to_remove) {
                    building.removeCharacter(character);
                    printError(display_buffer, character.getName() + " a complètement fondu et a été retiré de " + building.getFrenchDisplayName() + " !");
                }
            }
        }
        printAndClear(display_buffer);
    }

    private static void launchPranks(ArrayList<Building> buildings) {
        display_buffer.delete(0, display_buffer.length());
        printHeader(display_buffer, "Les lutins préparent des farces...");
        List<Building> buildings_copy = new ArrayList<>(buildings);
        for (Building building : buildings_copy) {
            List<Character> characters_copy = new ArrayList<>(building.getPresentCharacters());
            for (Character character : characters_copy) {
                if (character instanceof Elf) {
                    Elf elf = (Elf) character;
                    String prank = elf.playPranks();
                    if(!prank.isEmpty())
                        printText(display_buffer, prank);
                }
            }
        }
        printAndClear(display_buffer);
    }

    private static void restockRandomly(ArrayList<Building> buildings) {
        display_buffer.delete(0, display_buffer.length());
        printHeader(display_buffer, "Réapprovisionnement des réserves...");
        List<Building> buildings_copy = new ArrayList<>(buildings);
        for (Building building : buildings_copy) {
            if (building.getClass().getSimpleName().equals("Confectionery")) {
                Confectionery confectionery = (Confectionery) building;
                confectionery.restock();
                printText(display_buffer,"réapprovisionnement éffectué");
            }
        }
        printAndClear(display_buffer);
    }

    /**
     * Choisit un bâtiment occupé, puis synchronise l'attaque et ses conséquences sur ce bâtiment.
     */
    private static void generateFatalEncounter(ArrayList<Building> buildings) {
        // Utilisation d'un StringBuilder local pour éviter les conflits
        StringBuilder local_display_buffer = new StringBuilder();

        ArrayList<Building> occupied_buildings = new ArrayList<>();
        List<Building> buildings_copy = new ArrayList<>(buildings);

        // Trouver les bâtiments avec personnages
        for (Building building : buildings_copy) {
            if (!building.getPresentCharacters().isEmpty()) {
                occupied_buildings.add(building);
            }
        }

        if (!occupied_buildings.isEmpty()) {
            Collections.shuffle(occupied_buildings);
            Building building = occupied_buildings.get(0);

            // Synchronisation sur le bâtiment pour éviter les conflits
            synchronized (building) {
                List<Character> characters = new ArrayList<>(building.getPresentCharacters());
                ArrayList<Character> werewolves = new ArrayList<>();
                ArrayList<Character> others = new ArrayList<>();

                // Séparer les personnages
                for (Character character : characters) {
                    if (character.getClass().getSimpleName().equals("Lycanthrope")) {
                        werewolves.add(character);
                    } else {
                        others.add(character);
                    }
                }

                // Vérifier qu'on a au moins 1 lycanthrope et 1 victime
                if (!werewolves.isEmpty() && !others.isEmpty()) {
                    Collections.shuffle(werewolves);
                    Collections.shuffle(others);

                    Character werewolf = werewolves.get(0);
                    Character victim = others.get(0);

                    // Vérifier que la victime est TOUJOURS dans le bâtiment
                    if (building.getPresentCharacters().contains(victim)) {
                        printHeader(local_display_buffer, "Rencontres funèbres...");
                        printError(local_display_buffer, werewolf.getName() + " le lycanthrope attaque " + victim.getName() + " !");

                        // Retirer la victime (thread-safe grâce au synchronized)
                        building.removeCharacter(victim);

                        // Pénaliser les témoins (copie pour éviter ConcurrentModificationException)
                        for (Character character : new ArrayList<>(building.getPresentCharacters())) {
                            if (character.isHumanoid()) {
                                character.reactToDevouring(50);
                                printText(local_display_buffer, character.getName() + " a perdu 50 points de magie de Noël (témoin de l'attaque)");
                            }
                        }

                        printError(local_display_buffer, victim.getName() + " a été retiré du jeu.");
                        fatal_encounter_count++;
                    }
                }
            }
        }

        // Affichage thread-safe
        synchronized (display_buffer) {
            if (!local_display_buffer.isEmpty()) {
                System.out.println(local_display_buffer.toString());
            }
        }
    }

    // Thread Pool pour l'exécution parallèle
    private static final ExecutorService executor = Executors.newFixedThreadPool(
        Runtime.getRuntime().availableProcessors()
    );

    public static void main(String[] args) {
        int initial_christmas_magic = 50;
        int max_total_christmas_magic = 1400;
        int min_total_christmas_magic = 500;

        // Initialisation via Singleton
        VillageContext village_context = VillageContext.getInstance();
        village_context.initialize(initial_christmas_magic);

        ClockTower clock_tower = village_context.getClockTower();
        Confectionery confectionery = village_context.getConfectionery();
        ArrayList<Building> buildings = village_context.getBuildings();
        ArrayList<Character> characters = village_context.getCharacters();

        SantaClaus santa_claus = SantaClaus.getInstance();
        Scanner scanner = new Scanner(System.in);

        try {
            while (true) {
                // Phase séquentielle : Mise à jour du tour
                clock_tower.advanceHour();
                clock_tower.displayHour();

                // Phase parallèle : Actions indépendantes
                List<Future<?>> futures = new ArrayList<>();
                futures.add(executor.submit(() -> increaseHungerRandomly(characters)));
                futures.add(executor.submit(() -> increaseFatigueRandomly(characters)));
                futures.add(executor.submit(() -> {
                    feedCharacters(buildings);
                    confectionery.restock();
                }));
                futures.add(executor.submit(() -> {
                    checkSnowmanMelting(buildings);
                    dirtyBuildingsRandomly(buildings);
                    restockRandomly(buildings);
                }));
                futures.add(executor.submit(() -> {
                    emitSoundsRandomly(characters);
                    launchPranks(buildings);
                    moveRandomly(characters, buildings);
                }));
                futures.add(executor.submit(() -> generateFatalEncounter(buildings)));

                // Attendre la fin des tâches parallèles
                for (Future<?> future : futures) {
                    try {
                        future.get();
                    } catch (Exception exception) {
                        System.err.println("Erreur dans une tâche : " + exception.getMessage());
                    }
                }

                // Phase séquentielle : Effets automatiques et tour du Père Noël
                applyAutomaticEffects(characters);
                santa_claus.playTurn(buildings, scanner);

                // Vérifier victoire/défaite
                int total_christmas_magic = clock_tower.calculateTotalChristmasMagic(buildings);
                if (total_christmas_magic >= max_total_christmas_magic) {
                    System.out.println("\n" + Colors.BOLD.getValue() + Colors.GREEN.getValue() +
                        "╔══════════════════════════════════════════════════════════════════════╗" +
                        Colors.RESET.getValue());
                    System.out.println(Colors.BOLD.getValue() + Colors.GREEN.getValue() + "║" + Colors.RESET.getValue() +
                        "                    " + Colors.BOLD.getValue() + Colors.WHITE.getValue() + " VICTOIRE ! " + Colors.RESET.getValue() +
                        "                                      " + Colors.BOLD.getValue() + Colors.GREEN.getValue() + "║" + Colors.RESET.getValue());
                    System.out.println(Colors.BOLD.getValue() + Colors.GREEN.getValue() + "║" + Colors.RESET.getValue() +
                        "  Le village a gagné ! La magie de Noël a atteint son apogée !        " +
                        Colors.BOLD.getValue() + Colors.GREEN.getValue() + "║" + Colors.RESET.getValue());
                    System.out.println(Colors.BOLD.getValue() + Colors.GREEN.getValue() + "║" + Colors.RESET.getValue() +
                        "  Magie de Noël totale : " + Colors.YELLOW.getValue() + total_christmas_magic + " points" + Colors.RESET.getValue() +
                        "                                  " + Colors.BOLD.getValue() + Colors.GREEN.getValue() + "║" + Colors.RESET.getValue());
                    System.out.println(Colors.BOLD.getValue() + Colors.GREEN.getValue() +
                        "╚══════════════════════════════════════════════════════════════════════╝" + Colors.RESET.getValue());
                    break;
                } else if (total_christmas_magic <= min_total_christmas_magic) {
                    System.out.println("\n" + Colors.BOLD.getValue() + Colors.RED.getValue() +
                        "╔══════════════════════════════════════════════════════════════════════╗" + Colors.RESET.getValue());
                    System.out.println(Colors.BOLD.getValue() + Colors.RED.getValue() + "║" + Colors.RESET.getValue() +
                        "                    " + Colors.BOLD.getValue() + Colors.WHITE.getValue() + " DÉFAITE ! " + Colors.RESET.getValue() +
                        "                    " + Colors.BOLD.getValue() + Colors.RED.getValue() + "║" + Colors.RESET.getValue());
                    System.out.println(Colors.BOLD.getValue() + Colors.RED.getValue() + "║" + Colors.RESET.getValue() +
                        "  Les lycanthropes ont gagné ! La magie de Noël est trop faible...    " +
                        Colors.BOLD.getValue() + Colors.RED.getValue() + "║" + Colors.RESET.getValue());
                    System.out.println(Colors.BOLD.getValue() + Colors.RED.getValue() + "║" + Colors.RESET.getValue() +
                        "  Magie de Noël totale : " + Colors.YELLOW.getValue() + total_christmas_magic + " points" + Colors.RESET.getValue() +
                        "                                   " + Colors.BOLD.getValue() + Colors.RED.getValue() + "║" + Colors.RESET.getValue());
                    System.out.println(Colors.BOLD.getValue() + Colors.RED.getValue() +
                        "╚══════════════════════════════════════════════════════════════════════╝" + Colors.RESET.getValue());
                    break;
                }
            }
            System.out.println(fatal_encounter_count);
        } finally {
            executor.shutdown();
            try {
                if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException exception) {
                executor.shutdownNow();
            }
            scanner.close();
        }
    }
}