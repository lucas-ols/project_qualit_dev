package main.java.VillageNoel;

import java.util.ArrayList;
import java.util.List;
import main.java.VillageNoel.Bâtiments.*;
import main.java.VillageNoel.Enum.Gender;
import main.java.VillageNoel.Personnage.Character;
import main.java.VillageNoel.Personnage.*;

/** Assemble et expose l'état partagé d'une partie : bâtiments, personnages et services uniques. */
public class VillageContext {
    private static VillageContext instance;
    private SantaHouse santa_house;
    private ClockTower clock_tower;
    private Confectionery confectionery;
    private ArrayList<Building> buildings;
    private ArrayList<Character> characters;

    private VillageContext() {}

    public static synchronized VillageContext getInstance() {
        if (instance == null) instance = new VillageContext();
        return instance;
    }

    /** Construit les bâtiments et les personnages; chaque personnage rejoint son bâtiment initial. */
    public void initialize(int initial_christmas_magic) {
        // Bâtiments
        santa_house = SantaHouse.getInstance();
        clock_tower = ClockTower.getInstance();
        FoodStorage food_storage = new FoodStorage(100);
        Building male_cabin = new Cabin(100, 6);
        Building female_cabin = new Cabin(100, 6);
        Building south_enclosure = new Enclosure(300, 4, true);
        Building north_enclosure = new Enclosure(300, 4, true);
        Building east_enclosure = new Enclosure(300, 4, false);
        Building west_enclosure = new Enclosure(300, 4, false);
        confectionery = new Confectionery(150, 10, food_storage);
        Building workshop = new Workshop(250, 8);
        Building post_office = new PostOffice(150, 6);
        Building magic_school = new MagicSchool(200, 6);
        Building toy_shop = new ToyShop(150, 8);
        Building playground = new Playground(500, 10);

        // Personnages
        Humanoid elf_1 = new Elf("Rosine", Gender.FEMALE, 25, initial_christmas_magic, workshop);
        Humanoid elf_2 = new Elf("Armelle", Gender.FEMALE, 42, initial_christmas_magic, workshop);
        Humanoid elf_3 = new Elf("Mickaël", Gender.MALE, 36, initial_christmas_magic, workshop);
        Humanoid elf_4 = new Elf("Gary", Gender.MALE, 1, initial_christmas_magic, workshop);
        Humanoid fairy_1 = new ChristmasFairy("Ambre", Gender.FEMALE, 6937, initial_christmas_magic, workshop);
        Humanoid fairy_2 = new ChristmasFairy("Isaac", Gender.MALE, 6995, initial_christmas_magic, workshop);
        Humanoid mail_elf_1 = new MailElf("Débora", Gender.FEMALE, 24, initial_christmas_magic, post_office);
        Humanoid mail_elf_2 = new MailElf("Killian", Gender.MALE, 20, initial_christmas_magic, post_office);
        Humanoid child_1 = new VisitingChild("Laure", Gender.FEMALE, 8, initial_christmas_magic, playground);
        Humanoid child_2 = new VisitingChild("Sébastien", Gender.MALE, 7, initial_christmas_magic, playground);
        Creature lycanthrope = new Lycanthrope("Louis", Gender.MALE, 56, initial_christmas_magic, playground);
        Creature northern_spirit = new NorthernSpirit("Eve", Gender.FEMALE, 1000, initial_christmas_magic, playground);
        Creature reindeer_1 = new Reindeer("Tornade", Gender.FEMALE, 11, initial_christmas_magic, south_enclosure);
        Creature reindeer_2 = new Reindeer("Rudolphe", Gender.MALE, 12, initial_christmas_magic, south_enclosure);
        Creature snowman_1 = new Snowman("Gabrielle", Gender.FEMALE, 1, initial_christmas_magic, north_enclosure);
        Creature snowman_2 = new Snowman("Gabibou", Gender.MALE, 1, initial_christmas_magic, north_enclosure);

        buildings = new ArrayList<>(List.of(
            male_cabin, female_cabin, south_enclosure, north_enclosure, east_enclosure, west_enclosure,
            confectionery, workshop, post_office, magic_school, toy_shop,
            playground, food_storage, clock_tower, santa_house
        ));

        characters = new ArrayList<>(List.of(
            elf_1, elf_2, elf_3, elf_4, fairy_1, fairy_2,
            mail_elf_1, mail_elf_2, child_1, child_2,
            lycanthrope, northern_spirit, reindeer_1, reindeer_2,
            snowman_1, snowman_2
        ));
    }

    // Getters
    public SantaHouse getSantaHouse() { return santa_house; }
    public ClockTower getClockTower() { return clock_tower; }
    public Confectionery getConfectionery() { return confectionery; }
    public ArrayList<Building> getBuildings() { return buildings; }
    public ArrayList<Character> getCharacters() { return characters; }
}