package VillageNoel;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class PersonnageTest {

    // --- Setup (optionnel) ---
    private Personnage personnage;
    private Chalet batimentTest;

    @BeforeEach  // Exécuté avant chaque test
    void setUp() {
        batimentTest = new Chalet(100.0, 10);  // Utilisation d'une sous-classe concrète de Batiment
        personnage = new Lutin("Test", Sexe.MASCULIN, 5, 10, batimentTest);  // Utilisation de Lutins (classe concrète)
    }

    // --- Tests ---
    @Test
    @DisplayName("Vérifie l'initialisation du personnage")
    void testConstructeur() {
        assertEquals("Test", personnage.getNom());
        assertEquals(Sexe.MASCULIN, personnage.getSexe());
        assertEquals(5, personnage.getAge());
        assertEquals(10, personnage.getMagieNoel());
    }

    @Test
    @DisplayName("Test le déplacement vers un bâtiment valide")
    void testDeplacerVersBatimentValide() {
        Chalet nouveauBatiment = new Chalet(200.0, 20);
        personnage.deplacer(nouveauBatiment);
        // Utilisation du getter pour batiment_actuel
        assertEquals(nouveauBatiment, personnage.getBatimentActuel());  // Vérifie que le bâtiment a changé
    }

    @Test
    @DisplayName("Test le déplacement vers un bâtiment invalide")
    void testDeplacerVersBatimentInvalide() {
        Chalet batimentPlein = new Chalet(50.0, 0);  // Capacité = 0
        personnage.deplacer(batimentPlein);
        // Utilisation du getter pour batiment_actuel
        assertNotEquals(batimentPlein, personnage.getBatimentActuel());  // Doit rester dans l'ancien bâtiment
    }

    @Test
    @DisplayName("Test la méthode manger")
    void testManger() {
        // Utilisation de l'énum Nourriture existant
        personnage.manger(Nourriture.BONBONS);
        // Utilisation du getter pour faim
        assertEquals(0, personnage.getFaim());  // La faim initiale est 0, manger réduit de 15 (valeur nutritive de BONBONS)
    }

    // --- Méthodes abstraites (à tester via une sous-classe concrète) ---
    @Test
    void testGetSon() {
        // Un Lutins retourne "HIHIHIHI", pas "Ho ho ho!"
        assertEquals("HIHIHIHI", personnage.getSon());
    }
}
