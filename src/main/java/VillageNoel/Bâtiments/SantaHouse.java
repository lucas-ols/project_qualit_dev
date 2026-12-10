package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Personnage.Character;

public final class SantaHouse extends Building{
	
	private static final SantaHouse instance = new SantaHouse();
	
	private SantaHouse() {
		super(200, 0,true);
	}

	@Override
	public Boolean accepts(Character character) {
		return false;
	}

	public static SantaHouse getInstance() {
		return instance;
	}

	@Override
	public double getProbability(){
		return 0.05;
	}
}
