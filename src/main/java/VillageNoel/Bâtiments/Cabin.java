package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Enum.Gender;
import main.java.VillageNoel.Personnage.Character;

/** Chalet réservé aux humanoïdes du genre défini par son premier occupant. */
public class Cabin extends Building{

	private Gender gender;

	public Cabin(double area, int max_occupancy) {
		super(area, max_occupancy,true);
	}
	@Override
	public Boolean accepts(Character character) {
		if (character.isHumanoid()) {
			if(this.getPresentCharacters().isEmpty()) {
				this.gender = character.getGender();
				return true;
			}else if(this.gender == character.getGender()) {
				return true;
			}else {
				return false;
			}
		}
		return false;
	}

	@Override
	public double getProbability(){
		return 0.10 + (this.getPresentCharacters().size()/this.getMaxOccupancy());
	}
}
