package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Building;
import main.java.VillageNoel.Enum.Gender;

public class Humanoid extends Character{
	
	public Humanoid(String name ,Gender gender ,int age ,int christmas_magic, Building initial_building) {
		super(name, gender, age, christmas_magic, initial_building);
	}

	@Override
	public boolean isHumanoid() {
		return true;
	}

	@Override
	protected String getSound() {
		throw new UnsupportedOperationException("Le personnage ne possède pas de méthode : 'getSon'");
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
