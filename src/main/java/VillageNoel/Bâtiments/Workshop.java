package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Personnage.Character;

public class Workshop extends Building{
	
	public Workshop(double area, int max_occupancy) {
		super(area, max_occupancy, true);
	}

	@Override
	public Boolean accepts(Character character) {
		if(character.isHumanoid()) {
			if(character.getClass().getSimpleName().equals("Elf") || character.getClass().getSimpleName().equals("ChristmasFairy")) {
				return true;
			}else {
				return false;
			}
		}else {
			return false;
		}
	}

	@Override
	public double getProbability(){
		return 0.15 + (this.getPresentCharacters().size()/this.getMaxOccupancy());
	}
}
