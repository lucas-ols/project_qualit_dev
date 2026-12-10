package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Building;
import main.java.VillageNoel.Enum.Gender;

public abstract class Creature extends Character{
	
	public Creature(String name ,Gender gender ,int age ,int christmas_magic,Building initial_building) {
		super(name, gender, age, christmas_magic, initial_building);
        
	}

	@Override
	public boolean isHumanoid() {
		return false;
	}

	@Override
	protected String getSound() {
		return "HAhaaaaAH";
	}

	@Override
	protected boolean canRest(Building building) {
		throw new UnsupportedOperationException("Le personnage ne possède pas de méthode : 'seReposer'");
	}

	@Override
	protected int chooseActivity(Building building, String value, StringBuilder output_buffer) {
		throw new UnsupportedOperationException("Le personnage ne possède pas de méthode : 'choisirActivitee'");
	}

}
