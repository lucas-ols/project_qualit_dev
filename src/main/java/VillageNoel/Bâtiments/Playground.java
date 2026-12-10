package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Personnage.Character;

public class Playground extends Building{
	
	public Playground(double area, int max_occupancy) {
		super(area, max_occupancy, false);
	}

	@Override
	public Boolean accepts(Character character) {
		return true;
	}

	@Override
	public double getProbability(){
		return 0.20 + (this.getPresentCharacters().size()/this.getMaxOccupancy());
	}


}

