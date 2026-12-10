package main.java.VillageNoel;

import java.util.*;
import java.util.concurrent.*;
import main.java.VillageNoel.Bâtiments.*;
import main.java.VillageNoel.Enum.*;
import main.java.VillageNoel.Personnage.*;

public class VillagePereNoel {
    private static final Random random = new Random();
    public static int nbRencontreFunebres = 0;
    public static StringBuilder affichage = new StringBuilder();

    //Séparateur dans les prints
    private static final String SEPARATOR = "└─> ";

    //Prints colorés en fonctions de l'importance du print
    private static void printHeader(StringBuilder sb, String message) {
        sb.append("\n").append(Colours.YELLOW.getValue()).append(message).append(Colours.RESET.getValue());
    }

    private static void printText(StringBuilder sb, String message) {
        sb.append("\n\t").append(SEPARATOR).append(Colours.WHITE.getValue()).append(message).append(Colours.RESET.getValue());
    }

    private static void printError(StringBuilder sb, String message) {
        sb.append("\n\t").append(SEPARATOR).append(Colours.RED.getValue()).append(message).append(Colours.RESET.getValue());
    }

    private static void printReward(StringBuilder sb, String message) {
        sb.append("\n\t").append(SEPARATOR).append(Colours.GREEN.getValue()).append(message).append(Colours.RESET.getValue());
    }

    /**
     * Affiche le contenu du StringBuilder et le vide.
     */
    private static void printAndClear(StringBuilder sb) {
        synchronized (affichage) {
            if (!sb.isEmpty()) {
                System.out.println(sb.toString());
            }
            sb.delete(0, sb.length());
        }
    }

    // ========== MÉTHODES REFACTORISÉES (THREAD-SAFE) ==========

    private static void affamerAleatoirement(ArrayList<Personnage> personnages) {
        affichage.delete(0, affichage.length());
        ArrayList<String> hungryNames = new ArrayList<>();
        ArrayList<Personnage> toRemove = new ArrayList<>();

        // Itération sur une copie pour éviter ConcurrentModificationException
        List<Personnage> personnagesCopy = new ArrayList<>(personnages);
        for (Personnage p : personnagesCopy) {
            if (random.nextDouble() < 0.3) {
                p.affamer(10);
                if(p.getFaim() == 100){
                    toRemove.add(p);
                    printError(affichage, p.getNom() + " est mort de faim et a été retiré.");
                } else {
                    hungryNames.add(p.getNom());
                }
            }
        }

        // Suppression après l'itération
        personnages.removeAll(toRemove);

        if (!hungryNames.isEmpty()) {
            printHeader(affichage, "Certains personnages ont faim...");
            for (String name : hungryNames) {
                printText(affichage, name + " a faim");
            }
            printAndClear(affichage);
        }
    }

    private static void fatiguerAleatoirement(ArrayList<Personnage> personnages) {
        affichage.delete(0, affichage.length());
        ArrayList<String> tiredNames = new ArrayList<>();
        List<Personnage> personnagesCopy = new ArrayList<>(personnages);
        for (Personnage p : personnagesCopy) {
            if (random.nextDouble() < 0.4) {
                p.fatiguer(10);
                tiredNames.add(p.getNom());
            }
        }
        if (!tiredNames.isEmpty()) {
            printHeader(affichage, "Certains personnages sont fatigués...");
            for (String name : tiredNames) {
                printText(affichage, name + " se sent fatigué");
            }
            printAndClear(affichage);
        }
    }

    private static void emettreSonAleatoirement(ArrayList<Personnage> personnages) {
        affichage.delete(0, affichage.length());
        ArrayList<String> sounds = new ArrayList<>();
        List<Personnage> personnagesCopy = new ArrayList<>(personnages);
        for (Personnage p : personnagesCopy) {
            if (random.nextDouble() < 0.1 && !p.getClass().getSimpleName().equals("Lycanthrope")) {
                sounds.add(p.emettreSon());
            }
        }
        if (!sounds.isEmpty()) {
            printHeader(affichage, "Des bruits retentissent dans le village...");
            for (String sound : sounds) {
                printText(affichage, sound);
            }
            printAndClear(affichage);
        }
    }

    private static void salirAleatoirement(ArrayList<Batiment> batiments) {
        List<Batiment> batimentsCopy = new ArrayList<>(batiments);
        for (Batiment b : batimentsCopy) {
            b.changerProprete();
        }
    }

    private static void appliquerEffetsAutomatiques(ArrayList<Personnage> personnages) {
        affichage.delete(0, affichage.length());
        printHeader(affichage, "Les villageois sont actifs...");
        List<Personnage> personnagesCopy = new ArrayList<>(personnages);
        for (Personnage p : personnagesCopy) {
            int magieAjoutee = p.activitee(affichage);
            if (magieAjoutee > 0) {
                printReward(affichage, "+" + magieAjoutee + " magie de Noël !");
            }
        }
        printAndClear(affichage);
    }

    private static void faireMangerPersonnages(ArrayList<Batiment> batiments) {
        affichage.delete(0, affichage.length());
        printHeader(affichage, "Heure du repas à la confiserie !");
        List<Batiment> batimentsCopy = new ArrayList<>(batiments);
        for (Batiment b : batimentsCopy) {
            if (b.getClass().getSimpleName().equals("Confiserie")) {
                Confiserie confiserie = (Confiserie) b;
                List<Personnage> personnagesCopy = new ArrayList<>(b.getPersonnagesPresents());
                for (Personnage p : personnagesCopy) {
                    if (!p.getClass().getSimpleName().equals("Lycanthrope")) {
                        Nourriture[] nourritures = Nourriture.values();
                        Nourriture nourriture = nourritures[random.nextInt(nourritures.length)];
                        p.manger(nourriture, affichage);
                    }
                }
            }
        }
        printAndClear(affichage);
    }

    private static void seDeplacerAleatoirement(ArrayList<Personnage> personnages, ArrayList<Batiment> batiments) {
        affichage.delete(0, affichage.length());
        printHeader(affichage, "Les habitants du village se déplacent...");
        List<Personnage> personnagesCopy = new ArrayList<>(personnages);
        List<Batiment> batimentsCopy = new ArrayList<>(batiments);
        for (Personnage p : personnagesCopy) {
            Batiment nouveauLieu = batimentsCopy.get(random.nextInt(batimentsCopy.size()));
            if (!nouveauLieu.getDegreProprete().equals(Proprete.MAUVAIS)) {
                if(p.deplacer(nouveauLieu)) {
                   printText(affichage, p.getNom() + " s'est déplacé vers " + nouveauLieu.getClass().getSimpleName());
                }
            }
        }
        printAndClear(affichage);
    }

    private static void verifierFonteBonhommesDeNeige(ArrayList<Batiment> batiments) {
        affichage.delete(0, affichage.length());
        printHeader(affichage, "Vérification de la fonte des bonhommes de neige...");
        List<Batiment> batimentsCopy = new ArrayList<>(batiments);
        for (Batiment b : batimentsCopy) {
            List<Personnage> personnages = new ArrayList<>(b.getPersonnagesPresents());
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
            synchronized (b) {
                for (Personnage p : aRetirer) {
                    b.retirerPersonnage(p);
                    printError(affichage, p.getNom() + " a complètement fondu et a été retiré de " + b.getClass().getSimpleName() + " !");
                }
            }
        }
        printAndClear(affichage);
    }

    private static void lancerFarces(ArrayList<Batiment> batiments) {
        affichage.delete(0, affichage.length());
        printHeader(affichage, "Les lutins préparent des farces...");
        List<Batiment> batimentsCopy = new ArrayList<>(batiments);
        for (Batiment b : batimentsCopy) {
            List<Personnage> personnagesCopy = new ArrayList<>(b.getPersonnagesPresents());
            for (Personnage p : personnagesCopy) {
                if (p instanceof Lutin) {
                    Lutin lutin = (Lutin) p;
                    String farce = lutin.faireFarces();
                    if(!farce.isEmpty())
                        printText(affichage, farce);
                }
            }
        }
        printAndClear(affichage);
    }

    private static void augmenterStocksAleatoire(ArrayList<Batiment> batiments) {
        affichage.delete(0, affichage.length());
        printHeader(affichage, "Réapprovisionnement des réserves...");
        List<Batiment> batimentsCopy = new ArrayList<>(batiments);
        for (Batiment b : batimentsCopy) {
            if (b.getClass().getSimpleName().equals("Confiserie")) {
                Confiserie c = (Confiserie) b;
                c.reapprovisionner();
                printText(affichage,"réapprovisionnement éffectué");
            }
        }
        printAndClear(affichage);
    }

    private static void genererRencontreFunebre(ArrayList<Batiment> batiments) {
        // Utilisation d'un StringBuilder local pour éviter les conflits
        StringBuilder localAffichage = new StringBuilder();

        ArrayList<Batiment> batimentsAvecPersonnages = new ArrayList<>();
        List<Batiment> batimentsCopy = new ArrayList<>(batiments);

        // Trouver les bâtiments avec personnages
        for (Batiment b : batimentsCopy) {
            if (!b.getPersonnagesPresents().isEmpty()) {
                batimentsAvecPersonnages.add(b);
            }
        }

        if (!batimentsAvecPersonnages.isEmpty()) {
            Collections.shuffle(batimentsAvecPersonnages);
            Batiment bat = batimentsAvecPersonnages.get(0);

            // Synchronisation sur le bâtiment pour éviter les conflits
            synchronized (bat) {
                List<Personnage> personnages = new ArrayList<>(bat.getPersonnagesPresents());
                ArrayList<Personnage> lycanthropes = new ArrayList<>();
                ArrayList<Personnage> autres = new ArrayList<>();

                // Séparer les personnages
                for (Personnage p : personnages) {
                    if (p.getClass().getSimpleName().equals("Lycanthrope")) {
                        lycanthropes.add(p);
                    } else {
                        autres.add(p);
                    }
                }

                // Vérifier qu'on a au moins 1 lycanthrope et 1 victime
                if (!lycanthropes.isEmpty() && !autres.isEmpty()) {
                    Collections.shuffle(lycanthropes);
                    Collections.shuffle(autres);

                    Personnage lycan = lycanthropes.get(0);
                    Personnage victime = autres.get(0);

                    // Vérifier que la victime est TOUJOURS dans le bâtiment
                    if (bat.getPersonnagesPresents().contains(victime)) {
                        printHeader(localAffichage, "Rencontres funèbres...");
                        printError(localAffichage, lycan.getNom() + " le lycanthrope attaque " + victime.getNom() + " !");

                        // Retirer la victime (thread-safe grâce au synchronized)
                        bat.retirerPersonnage(victime);

                        // Pénaliser les témoins (copie pour éviter ConcurrentModificationException)
                        for (Personnage p : new ArrayList<>(bat.getPersonnagesPresents())) {
                            if (p.estHumanoide()) {
                                p.voieDevore(50);
                                printText(localAffichage, p.getNom() + " a perdu 50 points de magie de Noël (témoin de l'attaque)");
                            }
                        }

                        printError(localAffichage, victime.getNom() + " a été retiré du jeu.");
                        nbRencontreFunebres++;
                    }
                }
            }
        }

        // Affichage thread-safe
        synchronized (affichage) {
            if (!localAffichage.isEmpty()) {
                System.out.println(localAffichage.toString());
            }
        }
    }

    // Thread Pool pour l'exécution parallèle
    private static final ExecutorService executor = Executors.newFixedThreadPool(
        Runtime.getRuntime().availableProcessors()
    );

    public static void main(String[] args) {
        int magie_initiale = 50;
        int magie_totale_maximale = 1400;
        int magie_totale_minimale = 500;

        // Initialisation via Singleton
        VillageContext villageContext = VillageContext.getInstance();
        villageContext.initialize(magie_initiale);

        TourHorloge tourHorloge = villageContext.getTourHorloge();
        Confiserie confiserie = villageContext.getConfiserie();
        ArrayList<Batiment> batiments = villageContext.getBatiments();
        ArrayList<Personnage> personnages = villageContext.getPersonnages();

        PereNoel pereNoel = PereNoel.getInstance();
        Scanner scanner = new Scanner(System.in);

        try {
            while (true) {
                // Phase séquentielle : Mise à jour du tour
                tourHorloge.augmentTour();
                tourHorloge.getHeure();

                // Phase parallèle : Actions indépendantes
                List<Future<?>> futures = new ArrayList<>();
                futures.add(executor.submit(() -> affamerAleatoirement(personnages)));
                futures.add(executor.submit(() -> fatiguerAleatoirement(personnages)));
                futures.add(executor.submit(() -> {
                    faireMangerPersonnages(batiments);
                    confiserie.reapprovisionner();
                }));
                futures.add(executor.submit(() -> {
                    verifierFonteBonhommesDeNeige(batiments);
                    salirAleatoirement(batiments);
                    augmenterStocksAleatoire(batiments);
                }));
                futures.add(executor.submit(() -> {
                    emettreSonAleatoirement(personnages);
                    lancerFarces(batiments);
                    seDeplacerAleatoirement(personnages, batiments);
                }));
                futures.add(executor.submit(() -> genererRencontreFunebre(batiments)));

                // Attendre la fin des tâches parallèles
                for (Future<?> future : futures) {
                    try {
                        future.get();
                    } catch (Exception e) {
                        System.err.println("Erreur dans une tâche : " + e.getMessage());
                    }
                }

                // Phase séquentielle : Effets automatiques et tour du Père Noël
                appliquerEffetsAutomatiques(personnages);
                pereNoel.jouerTour(batiments, scanner);

                // Vérifier victoire/défaite
                int magieTotale = tourHorloge.totMagieNoel(batiments);
                if (magieTotale >= magie_totale_maximale) {
                    System.out.println("\n" + Colours.BOLD.getValue() + Colours.GREEN.getValue() +
                        "╔══════════════════════════════════════════════════════════════════════╗" +
                        Colours.RESET.getValue());
                    System.out.println(Colours.BOLD.getValue() + Colours.GREEN.getValue() + "║" + Colours.RESET.getValue() +
                        "                    " + Colours.BOLD.getValue() + Colours.WHITE.getValue() + " VICTOIRE ! " + Colours.RESET.getValue() +
                        "                                      " + Colours.BOLD.getValue() + Colours.GREEN.getValue() + "║" + Colours.RESET.getValue());
                    System.out.println(Colours.BOLD.getValue() + Colours.GREEN.getValue() + "║" + Colours.RESET.getValue() +
                        "  Le village a gagné ! La magie de Noël a atteint son apogée !        " +
                        Colours.BOLD.getValue() + Colours.GREEN.getValue() + "║" + Colours.RESET.getValue());
                    System.out.println(Colours.BOLD.getValue() + Colours.GREEN.getValue() + "║" + Colours.RESET.getValue() +
                        "  Magie de Noël totale : " + Colours.YELLOW.getValue() + magieTotale + " points" + Colours.RESET.getValue() +
                        "                                  " + Colours.BOLD.getValue() + Colours.GREEN.getValue() + "║" + Colours.RESET.getValue());
                    System.out.println(Colours.BOLD.getValue() + Colours.GREEN.getValue() +
                        "╚══════════════════════════════════════════════════════════════════════╝" + Colours.RESET.getValue());
                    break;
                } else if (magieTotale <= magie_totale_minimale) {
                    System.out.println("\n" + Colours.BOLD.getValue() + Colours.RED.getValue() +
                        "╔══════════════════════════════════════════════════════════════════════╗" + Colours.RESET.getValue());
                    System.out.println(Colours.BOLD.getValue() + Colours.RED.getValue() + "║" + Colours.RESET.getValue() +
                        "                    " + Colours.BOLD.getValue() + Colours.WHITE.getValue() + " DÉFAITE ! " + Colours.RESET.getValue() +
                        "                    " + Colours.BOLD.getValue() + Colours.RED.getValue() + "║" + Colours.RESET.getValue());
                    System.out.println(Colours.BOLD.getValue() + Colours.RED.getValue() + "║" + Colours.RESET.getValue() +
                        "  Les lycanthropes ont gagné ! La magie de Noël est trop faible...    " +
                        Colours.BOLD.getValue() + Colours.RED.getValue() + "║" + Colours.RESET.getValue());
                    System.out.println(Colours.BOLD.getValue() + Colours.RED.getValue() + "║" + Colours.RESET.getValue() +
                        "  Magie de Noël totale : " + Colours.YELLOW.getValue() + magieTotale + " points" + Colours.RESET.getValue() +
                        "                                   " + Colours.BOLD.getValue() + Colours.RED.getValue() + "║" + Colours.RESET.getValue());
                    System.out.println(Colours.BOLD.getValue() + Colours.RED.getValue() +
                        "╚══════════════════════════════════════════════════════════════════════╝" + Colours.RESET.getValue());
                    break;
                }
            }
            System.out.println(nbRencontreFunebres);
        } finally {
            executor.shutdown();
            try {
                if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
            }
            scanner.close();
        }
    }
}