package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Building;
import main.java.VillageNoel.Enum.Colors;
import main.java.VillageNoel.Enum.Gender;
import main.java.VillageNoel.Interface.Worker;

public class ChristmasFairy extends Humanoid implements Worker {

	public ChristmasFairy(String name, Gender gender, int age, int christmas_magic,Building initial_building) {
		super(name, gender, age, christmas_magic, initial_building);
	}

	@Override
	public int work() {
		return 2;
	}

	@Override
	protected String getSound() {
		return "HIHIHIHI";
	}

	@Override
	protected boolean canRest(Building building) {
		return "Cabin".equals(building.getClass().getSimpleName());
	}

	@Override
	protected int chooseActivity(Building building, String value, StringBuilder output_buffer) {
		if ("Workshop".equals(building.getClass().getSimpleName())) {
			output_buffer.append("\n\t│   " + Colors.WHITE.getValue() + value + " commence a travailler" + Colors.RESET.getValue());
			return work();
		}
		return 0;
	}
}
