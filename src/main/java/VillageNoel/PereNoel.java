package main.java.VillageNoel;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import main.java.VillageNoel.Bâtiments.Batiment;
import main.java.VillageNoel.Personnage.Personnage;

public class PereNoel {
    private static final PereNoel instance = new PereNoel();
    private int actions_restantes;
    private final int actions_max = 3;

    private PereNoel() {
        this.actions_restantes = actions_max;
    }

    public static PereNoel getInstance() {
        return instance;
    }

    public void resetActions() {
        this.actions_restantes = actions_max;
    }

    public int getActionsRestantes() {
        return this.actions_restantes;
    }

    public boolean aDesActions() {
        return this.actions_restantes > 0;
    }

    public void utiliserAction() {
        if (this.actions_restantes > 0) {
            this.actions_restantes--;
        }
    }

    // Codes ANSI pour les couleurs (fonctionne sur la plupart des terminaux modernes)
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String GRAY = "\033[0;38;2;79;79;79;49m";
    private static final String WHITE = "\u001B[37m";
    private static final String BOLD = "\u001B[1m";

    public void examiner(Batiment b) {
        if (!aDesActions()) {
            System.out.println(YELLOW + "  Plus d'actions disponibles ce tour." + RESET);
            return;
        }
        utiliserAction();
        System.out.println("\n" + BOLD + GRAY + "╔══════════════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(BOLD + GRAY + "║" + RESET + "           EXAMEN : " + BOLD + WHITE + b.getClass().getSimpleName() + RESET + "                                        " + BOLD + GRAY + "║" + RESET);
        System.out.println(BOLD + GRAY + "╠══════════════════════════════════════════════════════════════════╣" + RESET);
        System.out.println(GRAY + "║" + RESET + "  • Propreté : " + getPropreteColor(b.getDegreProprete().getNom()) + b.getDegreProprete().getNom() + RESET + "                                            " + GRAY + "║" + RESET);
        System.out.println(GRAY + "║" + RESET + "  • Magie de Noël : " + GRAY + b.getTotalMagieNoel() + " points" + RESET + "                              " + GRAY + "       ║" + RESET);
        System.out.println(GRAY + "║" + RESET + "  • Personnages : " + GREEN + b.getPersonnagesPresents().size() + RESET + " présents                                   " + GRAY + "   ║" + RESET);
        System.out.println(BOLD + GRAY + "╠══════════════════════════════════════════════════════════════════╣" + RESET);
        if (b.getPersonnagesPresents().isEmpty()) {
            System.out.println(GRAY + "║" + RESET + "  Aucun personnage présent dans ce bâtiment                   " + GRAY + "║" + RESET);
        } else {
            for (Personnage p : b.getPersonnagesPresents()) {
                String type = p.estHumanoide() ? GREEN + "Humanoïde" + RESET : GRAY + "Créature" + RESET;
                System.out.println(GRAY + "║" + RESET + "  ▸ " + WHITE + p.getNom() + RESET + " (" + type + ", " + p.getClass().getSimpleName() + ")" + "                       " + GRAY + "║" + RESET);
            }
        }
        System.out.println(BOLD + GRAY + "╚══════════════════════════════════════════════════════════════════╝" + RESET + "\n");
    }

    private String getPropreteColor(String propreté) {
        switch (propreté.toUpperCase()) {
            case "MAUVAIS": return RED;
            case "CORRECT": return YELLOW;
            case "BON": return GREEN;
            default: return RESET;
        }
    }

    public void demanderEntretien(Batiment b) {
        if (!aDesActions()) {
            System.out.println(YELLOW + "  Plus d'actions disponibles ce tour." + RESET);
            return;
        }
        utiliserAction();
        main.java.VillageNoel.Enum.Proprete oldProprete = b.getDegreProprete();
        b.entretien();
        main.java.VillageNoel.Enum.Proprete newProprete = b.getDegreProprete();
        System.out.println("\n" + GREEN + " -> " + b.getClass().getSimpleName() + " a été entretenu !" + RESET);
        System.out.println("   Propreté : " + getPropreteColor(oldProprete.getNom()) + oldProprete.getNom() + RESET + " → " + getPropreteColor(newProprete.getNom()) + newProprete.getNom() + RESET);
    }

    public boolean transferer(Personnage p, Batiment src, Batiment dest) {
        if (!aDesActions()) {
            System.out.println(YELLOW + "  Plus d'actions disponibles ce tour." + RESET);
            return false;
        }
        utiliserAction();
        if (src.getPersonnagesPresents().contains(p)) {
            src.retirerPersonnage(p);
            if (dest.peutAccueillir(p)) {
                dest.ajouterPersonnage(p);
                p.deplacer(dest);
                System.out.println(GREEN + "  " + p.getNom() + " a été transféré de " + src.getClass().getSimpleName() + 
                                   " vers " + dest.getClass().getSimpleName() + " !" + RESET);
                return true;
            } else {
                src.ajouterPersonnage(p);
                System.out.println(RED + "  Transfert échoué : " + dest.getClass().getSimpleName() + 
                                   " ne peut pas accueillir " + p.getNom() + " !" + RESET);
                return false;
            }
        }
        System.out.println(RED + "  Le personnage " + p.getNom() + " n'est pas dans " + src.getClass().getSimpleName() + " !" + RESET);
        return false;
    }

    public void passerTour() {
        this.actions_restantes = 0;
        System.out.println(YELLOW + "   Le Père Noël passe son tour. À vous de jouer au prochain tour !" + RESET);
    }

    public void afficherMenu(ArrayList<Batiment> batiments) {
        System.out.println("\n" + BOLD + GRAY + "╔══════════════════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(BOLD + GRAY + "║" + RESET + "                    " + BOLD + WHITE + "MENU DU PÈRE NOËL" + RESET + "                                 " + BOLD + GRAY + "║" + RESET);
        System.out.println(BOLD + GRAY + "╠══════════════════════════════════════════════════════════════════════╣" + RESET);
        System.out.println(GRAY + "║" + RESET + "  " + GRAY + "Actions restantes : " + GREEN + this.actions_restantes + "/" + this.actions_max + RESET + "                                             " + GRAY + "║" + RESET);
        System.out.println(BOLD + GRAY + "╠══════════════════════════════════════════════════════════════════════╣" + RESET);
        System.out.println(GRAY + "║" + RESET + "  " + YELLOW + "1. Examiner un bâtiment" + RESET +"                                             " + GRAY + "║" + RESET);
        System.out.println(GRAY + "║" + RESET + "  " + GREEN + "2. Entretenir un bâtiment" + RESET + "                                           " + GRAY + "║" + RESET);
        System.out.println(GRAY + "║" + RESET + "  " + GRAY + "3. Transférer un personnage" + RESET + "                                         " + GRAY + "║" + RESET);
        System.out.println(GRAY + "║" + RESET + "  " + RED +    "4. Passer son tour" + RESET + "                                                  " + GRAY + "║" + RESET);
        System.out.println(BOLD + GRAY + "╚══════════════════════════════════════════════════════════════════════╝" + RESET);
        
        System.out.println(BOLD + "\nBâtiments disponibles :" + RESET);
        for (int i = 0; i < batiments.size(); i++) {
            Batiment bat = batiments.get(i);
            String propreté = getPropreteColor(bat.getDegreProprete().getNom()) + bat.getDegreProprete().getNom() + RESET;
            int nbPersos = bat.getPersonnagesPresents().size();
            System.out.println("  " + (i + 1) + ". " + bat.getClass().getSimpleName() + 
                             " [" + propreté + ", " + nbPersos + " pers.]");
        }
        System.out.println();
    }

    public void jouerTour(ArrayList<Batiment> batiments, Scanner scanner) {
        resetActions();
        
        System.out.println("\n" + BOLD + GRAY + "╔══════════════════════════════════════════════════════════════════════╗" + RESET);
        System.out.println(BOLD + GRAY + "║" + RESET + "                    " + BOLD + WHITE + "TOUR DU PÈRE NOËL" + RESET + "                                 " + BOLD + GRAY + "║" + RESET);
        System.out.println(BOLD + GRAY + "║" + RESET + "               Vous avez " + GREEN + this.actions_max + " actions" + RESET + " pour gérer le village.             " + BOLD + GRAY + "║" + RESET);
        System.out.println(BOLD + GRAY + "╚══════════════════════════════════════════════════════════════════════╝" + RESET);
        
        while (aDesActions()) {
            afficherMenu(batiments);
            System.out.print("Choisissez une action (1-4) : ");
            
            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Veuillez entrer un nombre valide.");
                continue;
            }
            
            int choix = scanner.nextInt();
            scanner.nextLine();
            
            switch (choix) {
                case 1: // Examiner
                    System.out.print("Sélectionnez un bâtiment (1-" + batiments.size() + ") : ");
                    if (scanner.hasNextInt()) {
                        int idx = scanner.nextInt() - 1;
                        scanner.nextLine();
                        if (idx >= 0 && idx < batiments.size()) {
                            examiner(batiments.get(idx));
                        } else {
                            System.out.println("Numéro de bâtiment invalide.");
                        }
                    } else {
                        scanner.next();
                        System.out.println("Entrée invalide.");
                    }
                    break;
                    
                case 2: // Entretenir
                    System.out.print("Sélectionnez un bâtiment à entretenir (1-" + batiments.size() + ") : ");
                    if (scanner.hasNextInt()) {
                        int idx = scanner.nextInt() - 1;
                        scanner.nextLine();
                        if (idx >= 0 && idx < batiments.size()) {
                            demanderEntretien(batiments.get(idx));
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
                    for (int i = 0; i < batiments.size(); i++) {
                        System.out.println((i + 1) + ". " + batiments.get(i).getClass().getSimpleName() + 
                                         " (" + batiments.get(i).getPersonnagesPresents().size() + " personnages)");
                    }
                    System.out.print("Source (1-" + batiments.size() + ") : ");
                    if (scanner.hasNextInt()) {
                        int srcIdx = scanner.nextInt() - 1;
                        scanner.nextLine();
                        if (srcIdx >= 0 && srcIdx < batiments.size()) {
                            Batiment src = batiments.get(srcIdx);
                            if (src.getPersonnagesPresents().isEmpty()) {
                                System.out.println("Aucun personnage dans ce bâtiment.");
                                break;
                            }
                            
                            System.out.println("Personnages dans " + src.getClass().getSimpleName() + ":");
                            List<Personnage> personnages = src.getPersonnagesPresents();
                            for (int i = 0; i < personnages.size(); i++) {
                                System.out.println((i + 1) + ". " + personnages.get(i).getNom() + 
                                                 " (" + personnages.get(i).getClass().getSimpleName() + ")");
                            }
                            System.out.print("Sélectionnez un personnage (1-" + personnages.size() + ") : ");
                            if (scanner.hasNextInt()) {
                                int persoIdx = scanner.nextInt() - 1;
                                scanner.nextLine();
                                if (persoIdx >= 0 && persoIdx < personnages.size()) {
                                    Personnage p = personnages.get(persoIdx);
                                    
                                    System.out.println("Sélectionnez le bâtiment destination :");
                                    for (int i = 0; i < batiments.size(); i++) {
                                        System.out.println((i + 1) + ". " + batiments.get(i).getClass().getSimpleName());
                                    }
                                    System.out.print("Destination (1-" + batiments.size() + ") : ");
                                    if (scanner.hasNextInt()) {
                                        int destIdx = scanner.nextInt() - 1;
                                        scanner.nextLine();
                                        if (destIdx >= 0 && destIdx < batiments.size()) {
                                            Batiment dest = batiments.get(destIdx);
                                            transferer(p, src, dest);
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
                    passerTour();
                    break;
                    
                default:
                    System.out.println(RED + "❌ Choix invalide. Veuillez entrer un nombre entre 1 et 4." + RESET);
            }
        }
        
        if (!aDesActions()) {
            System.out.println("\n" + YELLOW + "✨ Fin de votre tour. Le village continue son évolution..." + RESET);
        }
    }
}
