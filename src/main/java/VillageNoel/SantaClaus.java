package main.java.VillageNoel;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import main.java.VillageNoel.Bâtiments.Building;
import main.java.VillageNoel.Personnage.Character;

/** Gère le budget d'actions du Père Noël et les opérations proposées dans son menu. */
public class SantaClaus {
    private static final SantaClaus instance = new SantaClaus();
    private int remaining_actions;
    private final int max_actions = 3;

    private SantaClaus() {
        this.remaining_actions = max_actions;
    }

    public static SantaClaus getInstance() {
        return instance;
    }

    public int getRemainingActions() {
        return this.remaining_actions;
    }

    public boolean hasActions() {
        return this.remaining_actions > 0;
    }

    public void useAction() {
        if (this.remaining_actions > 0) {
            this.remaining_actions--;
        }
    }

    // Codes ANSI pour les couleurs (fonctionne sur la plupart des terminaux modernes)
    private static final String reset = "\u001B[0m";
    private static final String red = "\u001B[31m";
    private static final String green = "\u001B[32m";
    private static final String yellow = "\u001B[33m";
    private static final String gray = "\033[0;38;2;79;79;79;49m";
    private static final String white = "\u001B[37m";
    private static final String bold = "\u001B[1m";
    private static final String blue = "\u001B[34m";

    public void inspect(Building building) {
        if (!hasActions()) {
            System.out.println(yellow + "  Plus d'actions disponibles ce tour." + reset);
            return;
        }
        useAction();
        System.out.println("\n" + bold + gray + "╔══════════════════════════════════════════════════════════════════╗" + reset);
        System.out.println(bold + gray + "║" + reset + "           EXAMEN : " + bold + white + building.getFrenchDisplayName() + reset + "                                        " + bold + gray + "║" + reset);
        System.out.println(bold + gray + "╠══════════════════════════════════════════════════════════════════╣" + reset);
        System.out.println(gray + "║" + reset + "  • Propreté : " + getCleanlinessColor(building.getCleanliness().getName()) + building.getCleanliness().getName() + reset + "                                            " + gray + "║" + reset);
        System.out.println(gray + "║" + reset + "  • Magie de Noël : " + gray + building.getTotalChristmasMagic() + " points" + reset + "                              " + gray + "       ║" + reset);
        System.out.println(gray + "║" + reset + "  • Personnages : " + green + building.getPresentCharacters().size() + reset + " présents                                   " + gray + "   ║" + reset);
        System.out.println(bold + gray + "╠══════════════════════════════════════════════════════════════════╣" + reset);
        if (building.getPresentCharacters().isEmpty()) {
            System.out.println(gray + "║" + reset + "  Aucun personnage présent dans ce bâtiment                   " + gray + "║" + reset);
        } else {
            for (Character character : building.getPresentCharacters()) {
                String type = character.isHumanoid() ? green + "Humanoïde" + reset : gray + "Créature" + reset;
                System.out.println(gray + "║" + reset + "  ▸ " + white + character.getName() + reset + " (" + type + ", " + character.getFrenchDisplayName() + ")" + "                       " + gray + "║" + reset);
            }
        }
        System.out.println(bold + gray + "╚══════════════════════════════════════════════════════════════════╝" + reset + "\n");
    }

    private String getCleanlinessColor(String cleanliness) {
        switch (cleanliness.toUpperCase()) {
            case "MAUVAIS": return red;
            case "CORRECT": return yellow;
            case "BON": return green;
            default: return reset;
        }
    }

    public void requestMaintenance(Building building) {
        if (!hasActions()) {
            System.out.println(yellow + "  Plus d'actions disponibles ce tour." + reset);
            return;
        }
        useAction();
        main.java.VillageNoel.Enum.Cleanliness previous_cleanliness = building.getCleanliness();
        building.maintain();
        main.java.VillageNoel.Enum.Cleanliness updated_cleanliness = building.getCleanliness();
        System.out.println("\n" + green + " -> " + building.getFrenchDisplayName() + " a été entretenu !" + reset);
        System.out.println("   Propreté : " + getCleanlinessColor(previous_cleanliness.getName()) + previous_cleanliness.getName() + reset + " -> " + getCleanlinessColor(updated_cleanliness.getName()) + updated_cleanliness.getName() + reset);
    }

    public boolean transferCharacter(Character character, Building source_building, Building destination_building) {
        if (!hasActions()) {
            System.out.println(yellow + "  Plus d'actions disponibles ce tour." + reset);
            return false;
        }
        useAction();
        if (source_building.getPresentCharacters().contains(character)) {
            source_building.removeCharacter(character);
            if (destination_building.canAccommodate(character)) {
                destination_building.addCharacter(character);
                character.move(destination_building);
                System.out.println(green + "  " + character.getName() + " a été transféré de " + source_building.getFrenchDisplayName() + 
                                   " vers " + destination_building.getFrenchDisplayName() + " !" + reset);
                return true;
            } else {
                // Rétablir l'occupation de départ si la destination refuse le personnage.
                source_building.addCharacter(character);
                System.out.println(red + "  Transfert échoué : " + destination_building.getFrenchDisplayName() + 
                                   " ne peut pas accueillir " + character.getName() + " !" + reset);
                return false;
            }
        }
        System.out.println(red + "  Le personnage " + character.getName() + " n'est pas dans " + source_building.getFrenchDisplayName() + " !" + reset);
        return false;
    }

    public void endTurn() {
        System.out.println(yellow + "   Le Père Noël passe son tour. À vous de jouer au prochain tour !" + reset);
    }

    public void displayMenu(ArrayList<Building> buildings) {
        System.out.println("\n" + bold + gray + "╔══════════════════════════════════════════════════════════════════════╗" + reset);
        System.out.println(bold + gray + "║" + reset + "                    " + bold + white + "MENU DU PÈRE NOËL" + reset + "                                 " + bold + gray + "║" + reset);
        System.out.println(bold + gray + "╠══════════════════════════════════════════════════════════════════════╣" + reset);
        System.out.println(gray + "║" + reset + "  " + white + "Actions restantes : " + green + this.remaining_actions + "/" + this.max_actions + reset + "                                             " + gray + "║" + reset);
        System.out.println(bold + gray + "╠══════════════════════════════════════════════════════════════════════╣" + reset);
        System.out.println(gray + "║" + reset + "  " + yellow + "1. Examiner un bâtiment" + reset +"                                             " + gray + "║" + reset);
        System.out.println(gray + "║" + reset + "  " + green + "2. Entretenir un bâtiment" + reset + "                                           " + gray + "║" + reset);
        System.out.println(gray + "║" + reset + "  " + blue + "3. Transférer un personnage" + reset + "                                         " + gray + "║" + reset);
        System.out.println(gray + "║" + reset + "  " + red +    "4. Passer son tour" + reset + "                                                  " + gray + "║" + reset);
        System.out.println(bold + gray + "╚══════════════════════════════════════════════════════════════════════╝" + reset);
        
        System.out.println(bold + "\nBâtiments disponibles :" + reset);
        for (int index = 0; index < buildings.size(); index++) {
            Building building = buildings.get(index);
            String cleanliness = getCleanlinessColor(building.getCleanliness().getName()) + building.getCleanliness().getName() + reset;
            int character_count = building.getPresentCharacters().size();
            System.out.println("  " + (index + 1) + ". " + building.getFrenchDisplayName() + 
                             " [" + cleanliness + ", " + character_count + " pers.]");
        }
        System.out.println();
    }

    public void playTurn(ArrayList<Building> buildings, Scanner scanner) {
        
        System.out.println("\n" + bold + gray + "╔══════════════════════════════════════════════════════════════════════╗" + reset);
        System.out.println(bold + gray + "║" + reset + "                    " + bold + white + "TOUR DU PÈRE NOËL" + reset + "                                 " + bold + gray + "║" + reset);
        System.out.println(bold + gray + "║" + white + "               Vous avez " + green + this.max_actions + " actions" + reset + " pour gérer le village.             " + bold + gray + "║" + reset);
        System.out.println(bold + gray + "╚══════════════════════════════════════════════════════════════════════╝" + reset);
        
        while (hasActions()) {
            displayMenu(buildings);
            System.out.print("Choisissez une action (1-4) : ");
            
            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Veuillez entrer un nombre valide.");
                continue;
            }
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1: // Examiner
                    System.out.print("Sélectionnez un bâtiment (1-" + buildings.size() + ") : ");
                    if (scanner.hasNextInt()) {
                        int index = scanner.nextInt() - 1;
                        scanner.nextLine();
                        if (index >= 0 && index < buildings.size()) {
                            inspect(buildings.get(index));
                        } else {
                            System.out.println("Numéro de bâtiment invalide.");
                        }
                    } else {
                        scanner.next();
                        System.out.println("Entrée invalide.");
                    }
                    break;
                    
                case 2: // Entretenir
                    System.out.print("Sélectionnez un bâtiment à entretenir (1-" + buildings.size() + ") : ");
                    if (scanner.hasNextInt()) {
                        int index = scanner.nextInt() - 1;
                        scanner.nextLine();
                        if (index >= 0 && index < buildings.size()) {
                            requestMaintenance(buildings.get(index));
                        } else {
                            System.out.println("Numéro de bâtiment invalide.");
                        }
                    } else {
                        scanner.next();
                        System.out.println("Entrée invalide.");
                    }
                    break;
                    
                case 3: // Transférer
                    System.out.println("Sélectionnez le bâtiment source :");
                    for (int index = 0; index < buildings.size(); index++) {
                        System.out.println((index + 1) + ". " + buildings.get(index).getFrenchDisplayName() + 
                                         " (" + buildings.get(index).getPresentCharacters().size() + " personnages)");
                    }
                    System.out.print("Source (1-" + buildings.size() + ") : ");
                    if (scanner.hasNextInt()) {
                        int source_index = scanner.nextInt() - 1;
                        scanner.nextLine();
                        if (source_index >= 0 && source_index < buildings.size()) {
                            Building source_building = buildings.get(source_index);
                            if (source_building.getPresentCharacters().isEmpty()) {
                                System.out.println("Aucun personnage dans ce bâtiment.");
                                break;
                            }
                            
                            System.out.println("Personnages dans " + source_building.getFrenchDisplayName() + ":");
                            List<Character> characters = source_building.getPresentCharacters();
                            for (int index = 0; index < characters.size(); index++) {
                                System.out.println((index + 1) + ". " + characters.get(index).getName() + " (" + characters.get(index).getFrenchDisplayName() + ")");
                            }
                            System.out.print("Sélectionnez un personnage (1-" + characters.size() + ") : ");
                            if (scanner.hasNextInt()) {
                                int character_index = scanner.nextInt() - 1;
                                scanner.nextLine();
                                if (character_index >= 0 && character_index < characters.size()) {
                                    Character character = characters.get(character_index);
                                    
                                    System.out.println("Sélectionnez le bâtiment destination : ");

                                    for (int index = 0; index < buildings.size(); index++) {
                                        System.out.println((index + 1) + ". " + buildings.get(index).getFrenchDisplayName());
                                    }

                                    System.out.print("Destination (1-" + buildings.size() + ") : ");
                                    
                                    if (scanner.hasNextInt()) {
                                        int destination_index = scanner.nextInt() - 1;
                                        scanner.nextLine();
                                        if (destination_index >= 0 && destination_index < buildings.size()) {
                                            Building destination_building = buildings.get(destination_index);
                                            transferCharacter(character, source_building, destination_building);
                                        } else {
                                            System.out.println("Numéro de bâtiment invalide.");
                                        }
                                    } else {
                                        scanner.next();
                                        System.out.println("Entrée invalide.");
                                    }
                                } else {
                                    System.out.println("Numéro de personnage invalide.");
                                }
                            } else {
                                scanner.next();
                                System.out.println("Entrée invalide.");
                            }
                        } else {
                            System.out.println("Numéro de bâtiment invalide.");
                        }
                    } else {
                        scanner.next();
                        System.out.println("Entrée invalide.");
                    }
                    break;
                    
                case 4: // Passer tour
                    endTurn();
                    break;
                    
                default:
                    System.out.println(red + "! Choix invalide. Veuillez entrer un nombre entre 1 et 4. !" + reset);
            }
        }
        
        if (!hasActions()) {
            System.out.println("\n" + yellow + "* Fin de votre tour. Le village continue son évolution... *" + reset);
        }
    }
}
