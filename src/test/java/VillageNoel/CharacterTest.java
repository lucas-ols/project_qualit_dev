package VillageNoel;

import main.java.VillageNoel.Bâtiments.Cabin;
import main.java.VillageNoel.Bâtiments.Confectionery;
import main.java.VillageNoel.Bâtiments.FoodStorage;
import main.java.VillageNoel.Bâtiments.Workshop;
import main.java.VillageNoel.Enum.Food;
import main.java.VillageNoel.Enum.Gender;
import main.java.VillageNoel.Personnage.Character;
import main.java.VillageNoel.Personnage.Elf;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class CharacterTest {

    // --- Setup (optionnel) ---
    private Character character;
    private Cabin test_building;

    @BeforeEach  // Exécuté avant chaque test
    void setUp() {
        test_building = new Cabin(100.0, 10);  // Utilisation d'une sous-classe concrète de Building
        character = new Elf("Test", Gender.MALE, 5, 10, test_building);  // Utilisation de la classe concrète Elf
    }

    // --- Tests ---
    @Test
    @DisplayName("Vérifie l'initialisation du personnage")
    void testConstructor() {
        assertEquals("Test", character.getName());
        assertEquals(Gender.MALE, character.getGender());
        assertEquals(5, character.getAge());
        assertEquals(10, character.getChristmasMagic());
    }

    @Test
    @DisplayName("Test le déplacement vers un bâtiment valide")
    void testMoveToValidBuilding() {
        Cabin new_building = new Cabin(200.0, 20);
        character.move(new_building);
        // Utilisation du getter pour current_building
        assertEquals(new_building, character.getCurrentBuilding());  // Vérifie que le bâtiment a changé
    }

    @Test
    @DisplayName("Test le déplacement vers un bâtiment invalide")
    void testMoveToInvalidBuilding() {
        Cabin full_building = new Cabin(50.0, 0);  // Capacité = 0
        character.move(full_building);
        // Utilisation du getter pour current_building
        assertNotEquals(full_building, character.getCurrentBuilding());  // Doit rester dans l'ancien bâtiment
    }

    @Test
    @DisplayName("Test la méthode manger")
    void testEating() {
        // Utilisation de l'énumération Food existante
        character.eat(Food.CANDIES, new StringBuilder());
        // Utilisation du getter pour hunger
        assertEquals(0, character.getHunger());  // La faim initiale est 0, manger réduit de 15 (valeur nutritive de BONBONS)
    }

    // --- Méthodes abstraites (à tester via une sous-classe concrète) ---
    @Test
    void testEmitSound() {
        assertEquals("Test : HIHIHIHI", character.emitSound());
    }

    @Test
    void testFrenchDisplayNames() {
        assertEquals("lutin", character.getFrenchDisplayName());
        assertEquals("chalet", test_building.getFrenchDisplayName());
        assertEquals("masculin", character.getGender().getFrenchName());
    }

    @Test
    void testRenamedTypeRecognition() {
        Workshop workshop = new Workshop(250.0, 8);
        assertTrue(workshop.accepts(character));

        Confectionery confectionery = new Confectionery(150.0, 10, new FoodStorage(100));
        Character visitor = new Elf("Visitor", Gender.MALE, 8, 10, confectionery);
        visitor.increaseHunger(100);
        visitor.eat(Food.CANDIES, new StringBuilder());
        assertEquals(85, visitor.getHunger());
    }
}
