package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Building;
import main.java.VillageNoel.Enum.Colors;
import main.java.VillageNoel.Enum.Gender;
import main.java.VillageNoel.Interface.Behavior;

public class Reindeer extends Creature implements Behavior{

	public Reindeer(String name, Gender gender, int age, int christmas_magic, Building initial_building) {
		super(name, gender, age, christmas_magic, initial_building);
	}
	
	@Override
	protected String getSound() {
		return "HAhaaaaAH";
	}

	@Override
	protected boolean canRest(Building building) {
		if (building.getClass().getSimpleName().equals("Enclosure")) {
			return true;
		}
		return false;
	}

	@Override
	public int behave() {
		return 2;
	}

	@Override
	protected int chooseActivity(Building building, String value, StringBuilder output_buffer) {
		if (building.getClass().getSimpleName().equals("Playground") || building.getClass().getSimpleName().equals("MagicSchool")) {
			output_buffer.append("\n\t│   " + Colors.WHITE.getValue() + value + " se comporte en fantastique" + Colors.RESET.getValue());
			return behave();
		}
		return 0;
	}
}
