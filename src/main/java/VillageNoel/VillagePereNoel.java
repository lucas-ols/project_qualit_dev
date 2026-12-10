package main.java.VillageNoel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import main.java.VillageNoel.Bâtiments.AireDeJeux;
import main.java.VillageNoel.Bâtiments.Atelier;
import main.java.VillageNoel.Bâtiments.Batiment;
import main.java.VillageNoel.Bâtiments.BoutiqueDeJouets;
import main.java.VillageNoel.Bâtiments.BureauDePoste;
import main.java.VillageNoel.Bâtiments.Chalet;
import main.java.VillageNoel.Bâtiments.Confiserie;
import main.java.VillageNoel.Bâtiments.EcoleDeMagie;
import main.java.VillageNoel.Bâtiments.Enclos;
import main.java.VillageNoel.Bâtiments.MaisonDuPereNoel;
import main.java.VillageNoel.Bâtiments.Reserve;
import main.java.VillageNoel.Bâtiments.TourHorloge;
import main.java.VillageNoel.Enum.Nourriture;
import main.java.VillageNoel.Enum.Proprete;
import main.java.VillageNoel.Enum.Sexe;
import main.java.VillageNoel.Personnage.BonhommeDeNeige;
import main.java.VillageNoel.Personnage.Creature;
import main.java.VillageNoel.Personnage.ElfePostier;
import main.java.VillageNoel.Personnage.EnfantVisiteur;
import main.java.VillageNoel.Personnage.EspritDuNord;
import main.java.VillageNoel.Personnage.FeeDeNoel;
import main.java.VillageNoel.Personnage.Humanoide;
import main.java.VillageNoel.Personnage.Lutin;
import main.java.VillageNoel.Personnage.Lycanthrope;
import main.java.VillageNoel.PereNoel;
import main.java.VillageNoel.Personnage.Personnage;
import main.java.VillageNoel.Personnage.Renne;

import java.util.Scanner;

public class VillagePereNoel {
    private static Random random = new Random();
    
    // Codes ANSI pour les couleurs
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String MAGENTA = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    private static final String WHITE = "\u001B[37m";
    private static final String BOLD = "\u001B[1m";

    private static void affamerAleatoirement(ArrayList<Personnage> personnages) {
        System.out.println("\n" + YELLOW + "Certains personnages ont faim..." + RESET);
        for(Personnage p : personnages){
            if(random.nextDouble() < 0.3) {
                p.affamer(10);
            }
        }
        System.out.println();
    }

    private static void fatiguerAleatoirement(ArrayList<Personnage> personnages) {
        System.out.println(YELLOW + "Certains personnages sont fatigués..." + RESET);
        for(Personnage p : personnages){
            if(random.nextDouble() < 0.4) {
                p.fatiguer(10);
            }
        }
        System.out.println();
    }

    private static void emettreSonAleatoirement(ArrayList<Personnage> personnages) {
        System.out.println("\n" + CYAN + "Des bruits retentissent dans le village..." + RESET);
        for(Personnage p : personnages){
            if(random.nextDouble() < 0.1 && !p.getClass().getSimpleName().equals("Lycanthrope")) {
                p.emettreSon();
            }
        }
    }

    private static void salirAleatoirement(ArrayList<Batiment> batiments) {
        System.out.println("\n" + YELLOW + "État des lieux : les bâtiments se salissent..." + RESET);
        for(Batiment b : batiments){
            b.changerPropreter();
        }
    }

    private static void appliquerEffetsAutomatiques(ArrayList<Personnage> personnages) {
        System.out.println("\n" + MAGENTA + "Le village s'active..." + RESET);
        for(Personnage p : personnages){
            int magieAjoutee = p.activitee();
            if(magieAjoutee > 0){
                System.out.println("   " + GREEN + "↑ " + p.getNom() + " gagne " + magieAjoutee + " magie de Noël !" + RESET);
            }
        }
    }

    private static void faireMangerPersonnages(ArrayList<Batiment> batiments) {
        System.out.println("\n" + GREEN + "Heure du repas à la confiserie !" + RESET);
        for (Batiment b : batiments) {
            if (b.getClass().getSimpleName().equals("Confiserie")) {
                Confiserie confiserie = (Confiserie) b;
                for (Personnage p : b.getPersonnagesPresents()) {
                    if (!p.getClass().getSimpleName().equals("Lycanthrope")) {
                        Nourriture[] nourritures = Nourriture.values();
                        Nourriture nourriture = nourritures[random.nextInt(nourritures.length)];
                        p.manger(nourriture);
                    }
                }
            }
        }
    }

    private static void seDeplacerAleatoirement(ArrayList<Personnage> personnages, ArrayList<Batiment> batiments) {
        for(Personnage p : personnages) {
            Batiment nouveauLieu = (Batiment) batiments.get(random.nextInt(batiments.size()));
            if(!nouveauLieu.getDegreProprete().equals(Proprete.MAUVAIS)) {
                p.deplacer(nouveauLieu);
            }
        }
    }

    private static void verifierFonteBonhommesDeNeige(ArrayList<Batiment> batiments) {
        System.out.println("\n" + CYAN + "Vérification de la fonte des bonhommes de neige..." + RESET);
        for (Batiment b : batiments) {
            List<Personnage> personnages = b.getPersonnagesPresents();
            ArrayList<Personnage> aRetirer = new ArrayList<>();
            for (Personnage p : personnages) {
                if (p instanceof BonhommeDeNeige) {
                    BonhommeDeNeige bdneige = (BonhommeDeNeige) p;
                    bdneige.verifInterieur();
                    if (bdneige.estFondu()) {
                        aRetirer.add(p);
                    }
                }
            }
            for (Personnage p : aRetirer) {
                b.retirerPersonnage(p);
                System.out.println("   " + RED + p.getNom() + " a complètement fondu et a été retiré de " + b.getClass().getSimpleName() + " !" + RESET);
            }
        }
    }

    private static void lancerFarces(ArrayList<Batiment> batiments) {
        System.out.println("\n" + MAGENTA + "Les lutins préparent des farces..." + RESET);
        for (Batiment b : batiments) {
            for (Personnage p : b.getPersonnagesPresents()) {
                if (p instanceof Lutin) {
                    Lutin lutin = (Lutin) p;
                    lutin.faireFarces();
                }
            }
        }
        System.out.println();
    }

    private static void augmenterStocksAleatoire(ArrayList<Batiment> batiments) {
        System.out.println("\n" + GREEN + "Réapprovisionnement des réserves..." + RESET);
        for (Batiment b : batiments) {
            if (b.getClass().getSimpleName().equals("Reserve")) {
                b.entretien();
            }
        }
    }

    private static void genererRencontreFunebre(ArrayList<Batiment> batiments) {
        System.out.println("\n" + RED + "Rencontres funèbres..." + RESET);
        double proba = 0.40;
        if (random.nextDouble() < proba) {
            ArrayList<Batiment> batimentsAvecPersonnages = new ArrayList<>();
            for (Batiment b : batiments) {
                if (!b.getPersonnagesPresents().isEmpty()) {
                    batimentsAvecPersonnages.add(b);
                }
            }
            
            if (!batimentsAvecPersonnages.isEmpty()) {
                Collections.shuffle(batimentsAvecPersonnages);
                Batiment bat = batimentsAvecPersonnages.get(0);
                List<Personnage> personnages = bat.getPersonnagesPresents();
                
                ArrayList<Personnage> lycanthropes = new ArrayList<>();
                ArrayList<Personnage> autres = new ArrayList<>();
                
                for (Personnage p : personnages) {
                    if (p.getClass().getSimpleName().equals("Lycanthrope")) {
                        lycanthropes.add(p);
                    } else {
                        autres.add(p);
                    }
                }
                
                if (!lycanthropes.isEmpty() && !autres.isEmpty()) {
                    Collections.shuffle(lycanthropes);
                    Collections.shuffle(autres);
                    
                    Personnage lycan = lycanthropes.get(0);
                    Personnage victime = autres.get(0);
                    
                    System.out.println(lycan.getNom() + " le lycanthrope attaque " + victime.getNom() + " !");
                    bat.retirerPersonnage(victime);
                    
                    for (Personnage p : bat.getPersonnagesPresents()) {
                        if (p.estHumanoide()) {
                            p.voieDevore(50);
                            System.out.println(p.getNom() + " a perdu 50 points de magie de Noël (témoin de l'attaque)");
                        }
                    }
                    System.out.println(victime.getNom() + " a été retiré du jeu.");
                }
            }
        }
    }

    public static void main(String[] args) {
        int magie_initiale = 50;
        int magie_totale_maximale = 1400;
        int magie_totale_minimale = 500;

        /*
        Batiments
        */
        MaisonDuPereNoel maisonDuPereNoel = MaisonDuPereNoel.getInstance();
        TourHorloge tourHorloge = TourHorloge.getInstance();
        Reserve reserve = new Reserve(100);
        Batiment chaletMale = new Chalet(100, 6);
        Batiment chaletFemelle = new Chalet(100, 6);
        Batiment enclosSud = new Enclos(300, 4, true);
        Batiment enclosNord = new Enclos(300, 4, true);
        Batiment enclosEst = new Enclos(300, 4, false);
        Batiment enclosOuest = new Enclos(300, 4, false);
        Confiserie confiserie = new Confiserie(150,10,reserve);
        Batiment atelier = new Atelier(250, 8);
        Batiment bureauDePoste = new BureauDePoste(150, 6);
        Batiment ecoleDeMagie = new EcoleDeMagie(200, 6);
        Batiment boutiqueDeJouets = new BoutiqueDeJouets(150, 8);
        Batiment aireDeJeux = new AireDeJeux(500, 10);
        

        /*
        Personnages
        */
        //personnages qui débutent la simulation dans l'atelier
        Humanoide lutin1 = new Lutin("Rosine", Sexe.FEMININ, 25, magie_initiale, atelier);
        Humanoide lutin2 = new Lutin("Armelle", Sexe.FEMININ, 42, magie_initiale, atelier);
        Humanoide lutin3 = new Lutin("Mickaël", Sexe.MASCULIN, 36, magie_initiale, atelier);
        Humanoide lutin4 = new Lutin("Gary", Sexe.MASCULIN, 1, magie_initiale, atelier);
        Humanoide fee1 = new FeeDeNoel("Ambre", Sexe.FEMININ, 6937, magie_initiale, atelier);
        Humanoide fee2 = new FeeDeNoel("Isaac", Sexe.MASCULIN, 6995, magie_initiale, atelier);
        //personnages qui débutent la simulation dans le bureau de poste
        Humanoide postier1 = new ElfePostier("Débora", Sexe.FEMININ, 24, magie_initiale, bureauDePoste);
        Humanoide postier2 = new ElfePostier("Killian", Sexe.MASCULIN, 20, magie_initiale, bureauDePoste);
        //personnages qui débutent la simulation dans l'aire de jeux
        Humanoide Enfant1 = new EnfantVisiteur("Laure", Sexe.FEMININ, 8, magie_initiale, aireDeJeux);
        Humanoide Enfant2 = new EnfantVisiteur("Sébastien", Sexe.MASCULIN, 7, magie_initiale, aireDeJeux);
        Creature lycanthrope = new Lycanthrope("Louis", Sexe.MASCULIN, 56, magie_initiale, aireDeJeux);
        Creature esprit = new EspritDuNord("Eve", Sexe.FEMININ, 1000, magie_initiale, aireDeJeux);

        //personnages qui débutent la simulation dans l'enclos sud
        Creature renne1 =  new Renne("Tornade", Sexe.FEMININ, 11, magie_initiale, enclosSud);
        Creature renne2 =  new Renne("Rudolphe", Sexe.MASCULIN, 12, magie_initiale, enclosSud);
        //personnages qui débutent la simulation dans l'enclos nord
        Creature bonhommeDeNeige1 = new BonhommeDeNeige("Gabrielle", Sexe.FEMININ, 1, magie_initiale, enclosNord);
        Creature bonhommeDeNeige2 = new BonhommeDeNeige("Gabibou", Sexe.MASCULIN, 1, magie_initiale, enclosNord);

        ArrayList<Batiment> batiments = new ArrayList<>(List.of(
            chaletMale, chaletFemelle, enclosSud, enclosNord, enclosEst, enclosOuest,
            confiserie, atelier, bureauDePoste, ecoleDeMagie, boutiqueDeJouets,
            aireDeJeux, reserve, tourHorloge, maisonDuPereNoel
        ));

        int magieTotale = 0;
        PereNoel pereNoel = PereNoel.getInstance();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            tourHorloge.augmentTour();
            
            // Afficher le numéro du tour
            System.out.println("\n" + BOLD + BLUE + "═══════════════════════════════════════════════════════════════════════" + RESET);
            tourHorloge.getHeure();
            
            // Effets aléatoires sur les personnages
            affamerAleatoirement(tourHorloge.totPersonnages(batiments));
            fatiguerAleatoirement(tourHorloge.totPersonnages(batiments));
            faireMangerPersonnages(batiments);
            
            // Vérifier la fonte des bonhommes de neige
            verifierFonteBonhommesDeNeige(batiments);
            
            // Effets sur les bâtiments
            salirAleatoirement(batiments);
            confiserie.reapprovisionner();
            augmenterStocksAleatoire(batiments);
            
            // Événements aléatoires
            emettreSonAleatoirement(tourHorloge.totPersonnages(batiments));
            lancerFarces(batiments);
            seDeplacerAleatoirement(tourHorloge.totPersonnages(batiments), batiments);
            genererRencontreFunebre(batiments);
            
            // Activer les effets des personnages
            appliquerEffetsAutomatiques(tourHorloge.totPersonnages(batiments));
            
            // Tour du Père Noël (joueur)
            pereNoel.jouerTour(batiments, scanner);
            
            // Vérifier victoire ou défaite
            magieTotale = tourHorloge.totMagieNoel(batiments);
            if(magieTotale >= magie_totale_maximale) {
                System.out.println("\n" + BOLD + GREEN + "╔══════════════════════════════════════════════════════════════════════╗" + RESET);
                System.out.println(BOLD + GREEN + "║" + RESET + "                    " + BOLD + WHITE + "🎉 VICTOIRE ! 🎉" + RESET + "                    " + BOLD + GREEN + "║" + RESET);
                System.out.println(BOLD + GREEN + "║" + RESET + "  Le village a gagné ! La magie de Noël a atteint son apogée !       " + BOLD + GREEN + "║" + RESET);
                System.out.println(BOLD + GREEN + "║" + RESET + "  Magie de Noël totale : " + MAGENTA + magieTotale + " points" + RESET + "                              " + BOLD + GREEN + "║" + RESET);
                System.out.println(BOLD + GREEN + "╚══════════════════════════════════════════════════════════════════════╝" + RESET);
                scanner.close();
                break;
            } else if(magieTotale <= magie_totale_minimale) {
                System.out.println("\n" + BOLD + RED + "╔══════════════════════════════════════════════════════════════════════╗" + RESET);
                System.out.println(BOLD + RED + "║" + RESET + "                    " + BOLD + WHITE + "💀 DÉFAITE ! 💀" + RESET + "                    " + BOLD + RED + "║" + RESET);
                System.out.println(BOLD + RED + "║" + RESET + "  Les lycanthropes ont gagné ! La magie de Noël est trop faible...     " + BOLD + RED + "║" + RESET);
                System.out.println(BOLD + RED + "║" + RESET + "  Magie de Noël totale : " + MAGENTA + magieTotale + " points" + RESET + "                              " + BOLD + RED + "║" + RESET);
                System.out.println(BOLD + RED + "╚══════════════════════════════════════════════════════════════════════╝" + RESET);
                scanner.close();
                break;
            }
        }
    }
}
