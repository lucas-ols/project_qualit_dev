package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Personnage.Character;

public class MagicSchool extends Building{
	
	public MagicSchool(double area, int max_occupancy) {
		super(area, max_occupancy, true);
	}

	@Override
	public Boolean accepts(Character character) {
		if(!character.isHumanoid()) {
			return true;
		}
		return false;
	}

	@Override
	public double getProbability(){
		return 0.20 + (this.getPresentCharacters().size()/this.getMaxOccupancy());
	}
}
