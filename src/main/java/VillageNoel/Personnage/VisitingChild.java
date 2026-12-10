package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Building;
import main.java.VillageNoel.Enum.Colors;
import main.java.VillageNoel.Enum.Gender;
import main.java.VillageNoel.Interface.Entertainer;

public class VisitingChild extends Humanoid implements Entertainer {

	public VisitingChild(String name, Gender gender, int age, int christmas_magic,Building initial_building) {
		super(name, gender, age, christmas_magic, initial_building);
	}

	@Override
	public int entertain() {
		return 4;
		
	}

	@Override
	protected String getSound() {
		return "HIHIHIHI";
	}

	@Override
	protected boolean canRest(Building building) {
		if (building.getClass().getSimpleName().equals("Cabin")) {
			return true;
		}
		return false;
	}

	@Override
	protected int chooseActivity(Building building, String value, StringBuilder output_buffer) {
		output_buffer.append("\n\t│   " + Colors.WHITE.getValue() + value + " se divertit comme un bon enfant" + Colors.RESET.getValue());
		return entertain() * 2;
	}
}
