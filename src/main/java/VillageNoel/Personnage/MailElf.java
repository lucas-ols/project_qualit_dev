package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Building;
import main.java.VillageNoel.Enum.Colors;
import main.java.VillageNoel.Enum.Gender;
import main.java.VillageNoel.Interface.Worker;

public class MailElf extends Humanoid implements Worker {

	public MailElf(String name, Gender gender, int age, int christmas_magic,Building initial_building) {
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
		if (building.getClass().getSimpleName().equals("Cabin")) {
			return true;
		}
		return false;
	}

	@Override
	protected int chooseActivity(Building building, String value, StringBuilder output_buffer) {
		if (building.getClass().getSimpleName().equals("PostOffice")) {
			output_buffer.append("\n\t│   " + Colors.WHITE.getValue() + value + " commence a travailler" + Colors.RESET.getValue());
			return work();
		}
		return 0;
	}

}
