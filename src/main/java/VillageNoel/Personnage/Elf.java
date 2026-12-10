package main.java.VillageNoel.Personnage;

import java.util.List;

import main.java.VillageNoel.Bâtiments.Building;
import main.java.VillageNoel.Enum.Colors;
import main.java.VillageNoel.Enum.Pranks;
import main.java.VillageNoel.Enum.Gender;
import main.java.VillageNoel.Interface.Entertainer;
import main.java.VillageNoel.Interface.Worker;

public class Elf extends Humanoid implements Worker,Entertainer {

	public Elf(String name, Gender gender, int age, int christmas_magic,Building initial_building) {
		super(name, gender, age, christmas_magic, initial_building);
	}

	@Override
	public int entertain() {
		return 2;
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
			output_buffer.append(Colors.YELLOW.getValue() + "\n" + value + " commence a travailler" + Colors.RESET.getValue());
			return work();
		}else if ("ToyShop".equals(building.getClass().getSimpleName()) || "Playground".equals(building.getClass().getSimpleName())) {
			output_buffer.append("\n\t│   " + Colors.WHITE.getValue() + value + " se divertit comme un bon lutin" + Colors.RESET.getValue());
			return entertain();
		}
		return 0;
	}

	/** Hors de l'atelier, une farce a 15 % de chances : les humanoïdes gagnent 1 point, les créatures en perdent 1. */
	public String playPranks(){
		double probability = 0.15;
		Building building = getBuilding();
		if (!"Workshop".equals(building.getClass().getSimpleName()) && Math.random()<probability) {
			Pranks[] values = Pranks.values();
			Pranks prank_type = values[(int) (Math.random() * values.length)];
			List<Character> characters = building.getPresentCharacters();
			for (Character character : characters) {
            	if (character.isHumanoid()) {
					character.reactToPrank(1);
				}else{
					character.reactToPrank(-1);
				}
            }
			return prank_type.getValue();
        }
		return "";
	}
}
