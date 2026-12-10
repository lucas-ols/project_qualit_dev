package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Building;
import main.java.VillageNoel.Bâtiments.Confectionery;
import main.java.VillageNoel.Enum.Food;
import main.java.VillageNoel.Enum.Gender;

/**
 * État commun des personnages; les sous-classes définissent leur type, leurs activités et leur repos.
 */
public abstract class Character {

	private String name ; 
	private Gender gender ; 
	private int age ; 
	private int hunger = 0; 
	private int fatigue = 0;
	private Boolean is_resting = false; 
	private int christmas_magic;
	private boolean noisy = false;
	private Building current_building;
	
	public Character(String name ,Gender gender ,int age ,int christmas_magic,Building initial_building) {
		this.name = name;
		this.gender = gender;
		this.age = age;
		this.christmas_magic = christmas_magic;
		this.noisy = false;

		this.current_building = initial_building;
        if (initial_building != null && initial_building.addCharacter(this)) {
    	this.current_building = initial_building;
        }
	}
	
	//Méthodes abstraites:
    protected abstract String getSound();
    public abstract boolean isHumanoid();

    // Emettre un son
    public String emitSound() {
		this.noisy = true;
        return this.name + " : " + this.getSound();
		
    }
	public void stopSound() {
		this.noisy = false;
	}

	public boolean isNoisy() {
		return this.noisy;
	}
	public boolean isResting() {
		return this.is_resting;
	}

	public String getName() {
		return this.name;
	}

	/** Fournit le libellé français sans exposer le nom anglais de la classe dans l'interface. */
	public String getFrenchDisplayName() {
		return switch (getClass().getSimpleName()) {
			case "Snowman" -> "bonhomme de neige";
			case "MailElf" -> "elfe postier";
			case "VisitingChild" -> "enfant visiteur";
			case "NorthernSpirit" -> "esprit du Nord";
			case "ChristmasFairy" -> "fée de Noël";
			case "Humanoid" -> "humanoïde";
			case "Elf" -> "lutin";
			case "Lycanthrope" -> "lycanthrope";
			case "Reindeer" -> "renne";
			case "Creature" -> "créature";
			default -> "personnage";
		};
	}
	
	public Gender getGender() {
		return this.gender;
	}
	
	public int getAge() {
		return this.age;
	}
	
	public int getChristmasMagic() {
		return this.christmas_magic;
	}

	public void reactToPrank(int value) {
		this.christmas_magic = this.christmas_magic + value;
	}

	public void reactToDevouring(int value) {
		this.christmas_magic = Math.max(0, this.christmas_magic - value);
	}

	public Building getBuilding() {
		return this.current_building;
	}

	public void leaveBuilding() {
		this.current_building = null;
	}
	
	public int getHunger() {
		return this.hunger;
	}

	public void increaseHunger(int hunger) {
		if(this.hunger < 100) {
			if(this.hunger + hunger <= 100) {
				this.hunger += hunger;
			}
			this.hunger = 100;
		}
		
	}

	public void increaseFatigue(int fatigue) {
		if(this.hunger < 100) {
			if(this.fatigue + fatigue <= 100) {
				this.fatigue += fatigue;
			}
			this.hunger = 100;
		}
		
	}
	
	public Building getCurrentBuilding() {
		return this.current_building;
	}
	
	public boolean move(Building new_building) {
        if (this.is_resting) {
            System.out.println(name + " se repose actuellement et ne peut pas se déplacer.");
            return false;
        }

		// Conserver le bâtiment actuel si le nouveau refuse le personnage.
        if (new_building.addCharacter(this)) {
    		if (this.current_building != null) {
        		this.current_building.removeCharacter(this);
    		}
    		this.current_building = new_building;
			return true;
		}
		return false;
    }

	protected abstract boolean canRest(Building building);


	public void rest() {
		if (!this.is_resting) {
			if (canRest(this.current_building)) {
				this.is_resting = true;
				System.out.println(name + " se met au repos, bonne nuit.");
			}
		}else{
			 System.out.println(name + " se repose deja.");
		}
	} 

	protected abstract int chooseActivity(Building building, String value, StringBuilder output_buffer);
	
	public int performActivity(StringBuilder output_buffer) {
		// La sous-classe choisit l'activité; seule la magie qu'elle renvoie est appliquée ici.
		int magic_increase = chooseActivity(current_building, name, output_buffer);
		this.christmas_magic = this.christmas_magic + magic_increase; 
		return magic_increase;
	} 

	/** Mange uniquement depuis une confiserie disposant du stock demandé et réduit la faim. */
	public void eat(Food food, StringBuilder output_buffer) {
		if (this.is_resting) {
			output_buffer.append("\n" + name + " se repose et ne peut pas manger pour l'instant.");
			return;
		}
		if(current_building.getClass().getSimpleName().equals("Confectionery")) {
			Confectionery confectionery = (main.java.VillageNoel.Bâtiments.Confectionery) current_building;
			if(confectionery.food_storage.isInStock(food))	{
				this.hunger -= food.getNutritionalValue();
				if (this.hunger < 0) {
					this.hunger = 0;
				}
				confectionery.food_storage.decreaseStock(food);
				output_buffer.append("\n" + name + " a mangé " + food.getName() + ". Sa faim est maintenant de " + this.hunger);
			} else {
				output_buffer.append("\nIl n'y a plus le plat demandé (" + food.getName() + ") n'est plus disponible");
			}
		}
	}
}
