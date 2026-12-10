package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Building;
import main.java.VillageNoel.Enum.Colors;
import main.java.VillageNoel.Enum.Gender;
import main.java.VillageNoel.Interface.Behavior;

/** Bonhomme de neige qui perd un point de vie à chaque vérification effectuée à l'intérieur. */
public class Snowman extends Creature implements Behavior{

	private int health_points = 5;

	public Snowman(String name, Gender gender, int age, int christmas_magic, Building initial_building) {
		super(name, gender, age, christmas_magic, initial_building);
	}

	@Override
	protected String getSound() {
		return "HAhaaaaAH";
	}

	@Override
	protected boolean canRest(Building building) {
		return "Enclosure".equals(building.getClass().getSimpleName());
	}

	@Override
	public int behave() {
		return 2;
	}

	@Override
	protected int chooseActivity(Building building, String value, StringBuilder output_buffer) {
		if (building.getClass().getSimpleName().equals("Playground") || building.getClass().getSimpleName().equals("MagicSchool")) {
			output_buffer.append("\n\t│   " + Colors.WHITE.getValue() + value + " se comporte comme une bonne créature fantastique" + Colors.RESET.getValue());
			return behave();
		}
		return 0;
	}


	/** Réduit la santé à l'intérieur et déclenche la fonte lorsqu'elle atteint zéro. */
	public void checkIndoorStatus(){
		Building building = getBuilding();
		if (building.isIndoors()) {
			this.health_points = this.health_points - 1;
			if (this.health_points <= 0) {
				melt(building);
			}
		}
	}

	public boolean isMelted() {
		return this.health_points <= 0;
	}

	public void melt(Building building) {
		System.out.println(getName() + " a fondu !");
		building.removeCharacter(this);
	}
}