package main.java.VillageNoel;

import java.util.ArrayList;
import java.util.List;
import main.java.VillageNoel.Bâtiments.*;
import main.java.VillageNoel.Enum.Sexe;
import main.java.VillageNoel.Personnage.*;

public class VillageContext {
    private static VillageContext instance;
    private MaisonDuPereNoel maisonDuPereNoel;
    private TourHorloge tourHorloge;
    private Confiserie confiserie;
    private ArrayList<Batiment> batiments;
    private ArrayList<Personnage> personnages;

    private VillageContext() {}

    public static synchronized VillageContext getInstance() {
        if (instance == null) instance = new VillageContext();
        return instance;
    }

    public void initialize(int magieInitiale) {
        // Bâtiments
        maisonDuPereNoel = MaisonDuPereNoel.getInstance();
        tourHorloge = TourHorloge.getInstance();
        Reserve reserve = new Reserve(100);
        Batiment chaletMale = new Chalet(100, 6);
        Batiment chaletFemelle = new Chalet(100, 6);
        Batiment enclosSud = new Enclos(300, 4, true);
        Batiment enclosNord = new Enclos(300, 4, true);
        Batiment enclosEst = new Enclos(300, 4, false);
        Batiment enclosOuest = new Enclos(300, 4, false);
        confiserie = new Confiserie(150, 10, reserve);
        Batiment atelier = new Atelier(250, 8);
        Batiment bureauDePoste = new BureauDePoste(150, 6);
        Batiment ecoleDeMagie = new EcoleDeMagie(200, 6);
        Batiment boutiqueDeJouets = new BoutiqueDeJouets(150, 8);
        Batiment aireDeJeux = new AireDeJeux(500, 10);

        // Personnages
        Humanoide lutin1 = new Lutin("Rosine", Sexe.FEMININ, 25, magieInitiale, atelier);
        Humanoide lutin2 = new Lutin("Armelle", Sexe.FEMININ, 42, magieInitiale, atelier);
        Humanoide lutin3 = new Lutin("Mickaël", Sexe.MASCULIN, 36, magieInitiale, atelier);
        Humanoide lutin4 = new Lutin("Gary", Sexe.MASCULIN, 1, magieInitiale, atelier);
        Humanoide fee1 = new FeeDeNoel("Ambre", Sexe.FEMININ, 6937, magieInitiale, atelier);
        Humanoide fee2 = new FeeDeNoel("Isaac", Sexe.MASCULIN, 6995, magieInitiale, atelier);
        Humanoide postier1 = new ElfePostier("Débora", Sexe.FEMININ, 24, magieInitiale, bureauDePoste);
        Humanoide postier2 = new ElfePostier("Killian", Sexe.MASCULIN, 20, magieInitiale, bureauDePoste);
        Humanoide enfant1 = new EnfantVisiteur("Laure", Sexe.FEMININ, 8, magieInitiale, aireDeJeux);
        Humanoide enfant2 = new EnfantVisiteur("Sébastien", Sexe.MASCULIN, 7, magieInitiale, aireDeJeux);
        Creature lycanthrope = new Lycanthrope("Louis", Sexe.MASCULIN, 56, magieInitiale, aireDeJeux);
        Creature esprit = new EspritDuNord("Eve", Sexe.FEMININ, 1000, magieInitiale, aireDeJeux);
        Creature renne1 = new Renne("Tornade", Sexe.FEMININ, 11, magieInitiale, enclosSud);
        Creature renne2 = new Renne("Rudolphe", Sexe.MASCULIN, 12, magieInitiale, enclosSud);
        Creature bonhommeDeNeige1 = new BonhommeDeNeige("Gabrielle", Sexe.FEMININ, 1, magieInitiale, enclosNord);
        Creature bonhommeDeNeige2 = new BonhommeDeNeige("Gabibou", Sexe.MASCULIN, 1, magieInitiale, enclosNord);

        batiments = new ArrayList<>(List.of(
            chaletMale, chaletFemelle, enclosSud, enclosNord, enclosEst, enclosOuest,
            confiserie, atelier, bureauDePoste, ecoleDeMagie, boutiqueDeJouets,
            aireDeJeux, reserve, tourHorloge, maisonDuPereNoel
        ));

        personnages = new ArrayList<>(List.of(
            lutin1, lutin2, lutin3, lutin4, fee1, fee2,
            postier1, postier2, enfant1, enfant2,
            lycanthrope, esprit, renne1, renne2,
            bonhommeDeNeige1, bonhommeDeNeige2
        ));
    }

    // Getters
    public MaisonDuPereNoel getMaisonDuPereNoel() { return maisonDuPereNoel; }
    public TourHorloge getTourHorloge() { return tourHorloge; }
    public Confiserie getConfiserie() { return confiserie; }
    public ArrayList<Batiment> getBatiments() { return batiments; }
    public ArrayList<Personnage> getPersonnages() { return personnages; }
}