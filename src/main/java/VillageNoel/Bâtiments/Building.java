package main.java.VillageNoel.Bâtiments;

import java.util.ArrayList;
import java.util.List;

import main.java.VillageNoel.Enum.Food;
import main.java.VillageNoel.Enum.Cleanliness;
import main.java.VillageNoel.Enum.Colors;
import main.java.VillageNoel.Interface.Behavior;
import main.java.VillageNoel.Interface.ChristmasMagicSource;
import main.java.VillageNoel.Personnage.Character;

/**
 * Contrat commun des bâtiments : capacité, occupants, état de propreté et règles propres aux sous-types.
 */
public abstract class Building implements ChristmasMagicSource{
    
    private double area;
    private int max_occupancy;
    private Cleanliness cleanliness;
    private Boolean is_indoors;
    private List<Character> present_characters;

    public Building(double area, int max_occupancy, Boolean is_indoors) {
        this.area = area;
        this.max_occupancy = max_occupancy;
        this.cleanliness = Cleanliness.GOOD;
        this.is_indoors = is_indoors;
        this.present_characters = new ArrayList<>();
    }

    public double getArea(){
        return this.area;
    }

    public int getMaxOccupancy(){
        return this.max_occupancy;
    }

    public Cleanliness getCleanliness(){
        return this.cleanliness;
    }

    public Boolean isIndoors(){
        return this.is_indoors;
    }

    public List<Character> getPresentCharacters(){
        return this.present_characters;
    }

    /** Renvoie le libellé français à afficher, indépendant de l'identifiant anglais de la classe. */
    public String getFrenchDisplayName() {
        return switch (getClass().getSimpleName()) {
            case "Playground" -> "aire de jeux";
            case "Workshop" -> "atelier";
            case "ToyShop" -> "boutique de jouets";
            case "PostOffice" -> "bureau de poste";
            case "Cabin" -> "chalet";
            case "Confectionery" -> "confiserie";
            case "MagicSchool" -> "école de magie";
            case "Enclosure" -> "enclos";
            case "SantaHouse" -> "maison du Père Noël";
            case "FoodStorage" -> "réserve";
            case "ClockTower" -> "tour de l'horloge";
            default -> "bâtiment";
        };
    }

    public boolean canConsume(Food food){
        System.out.println(getFrenchDisplayName() + " : n'est pas un lieu où vous pouvez manger");
        return false;
    }
    
    @Override
	public int getTotalChristmasMagic() {
    	int total = 0;
    	for (Character character : present_characters) {
            total += character.getChristmasMagic();
        }
    	return total;
	}
    
    public void displayInfo() {
        System.out.println("═════════════════ INFORMATIONS DU BÂTIMENT ═════════════════");
        System.out.println("- Superficie : " + this.getArea() + " m²");
        System.out.println("- Capacité d'accueil : " + this.getMaxOccupancy() + " personnes");
        System.out.println("- Degré de propreté : " + this.getCleanliness().getName());
        System.out.println("- A l'interieur: " + this.isIndoors());
        System.out.println("- Nombre de personnages présents : " + this.getPresentCharacters().size());
        
        System.out.println("- Personnages à l'intérieur :");
        if (this.present_characters.isEmpty()) {
            System.out.println("  (Le bâtiment est actuellement vide)");
        } else {
            for (Character character : this.present_characters) {
                System.out.println("  * " + character.getName() + " (sexe : " + character.getGender().getFrenchName() + ", âge : " + character.getAge() + ", magie de Noël : " + character.getChristmasMagic() + ")");
            }
        }
        System.out.println("════════════════════════════════════════════════════════════");
    }

    public abstract Boolean accepts(Character character);
    
    /** Combine la limite de capacité commune avec les critères d'accueil du sous-type. */
    public boolean canAccommodate(Character character) {
        if (present_characters.size() >= max_occupancy) {
            return false;
        }else {
        	return accepts(character);
        }
    }

    public boolean addCharacter(Character character) {
        if (canAccommodate(character)) {
        	present_characters.add(character);
            return true;
        }
        return false;
    }

    
    public void removeCharacter(Character character) {
    	present_characters.remove(character);
    }
    
    public void maintain() {
        this.cleanliness = Cleanliness.GOOD;
        System.out.println("le batiment a ete entretenu");
    }

    public abstract double getProbability();

    public void changeCleanliness(){
        double probability = this.getProbability();
        if(Math.random()<probability){
            switch (cleanliness) {
                case GOOD:
                    this.cleanliness = Cleanliness.AVERAGE;
                    break;
            
                case AVERAGE:
                    this.cleanliness = Cleanliness.BAD;
                    break;

                case BAD:
                    break;
            }
        }
    }

    public void entertain(StringBuilder output_buffer){
    	for (Character character : present_characters) {
            character.performActivity(output_buffer);
        }

    }

    public void applyAutomaticEffect(StringBuilder output_buffer) {
		for(Character character : this.getPresentCharacters()) {
			// Seuls les personnages dotés du comportement automatique participent à cette phase.
			if(character instanceof Behavior) {
				int added_magic = character.performActivity(output_buffer);
                output_buffer.append(Colors.GREEN.getValue()+ character.getName() + " gagne " + added_magic + " magie de Noël !\n");
			}
		}
	}

}