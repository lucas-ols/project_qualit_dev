package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Personnage.Character;

public class Confectionery extends Building{
	public FoodStorage food_storage;
	
	public Confectionery(double area, int max_occupancy, FoodStorage food_storage) {
		super(area, max_occupancy,true);
		this.food_storage = food_storage;
	}

	@Override
	public Boolean accepts(Character character) {
		return true;
	}

	@Override
	public double getProbability(){
		return 0.20 + (this.getPresentCharacters().size()/this.getMaxOccupancy());
	}

	public void restock() {
		food_storage.stock.replaceAll((food, quantity)->100);
	}
}
