package main.java.VillageNoel.Bâtiments;

import java.util.HashMap;
import java.util.Map;

import main.java.VillageNoel.Enum.Food;
import main.java.VillageNoel.Personnage.Character;

/** Réserve partagée dont chaque type de nourriture commence avec 100 unités et est réapprovisionné à 100. */
public class FoodStorage extends Building{
	private static final int max_occupancy = 0;

	private Food cookie = Food.COOKIE ; 
	private Food chocolate = Food.HOT_CHOCOLATE ; 
	private Food marshmallow = Food.MARSHMALLOWS ; 
	private Food oatmeal = Food.OATMEAL ; 
	private Food candy_cane = Food.CANDY_CANE ; 
	private Food candies = Food.CANDIES ;

	Map<Food, Integer> stock = new HashMap<>(Map.of(
		cookie,100,
		chocolate,100,
		marshmallow,100,
		oatmeal,100,
		candy_cane,100,
		candies,100
	));

	public void decreaseStock(Food value){
		stock.put(value, stock.get(value) - 1);
	}

	public Boolean isInStock(Food value){
		int total = stock.get(value);
		if (total > 0) {
			return true;
		}else{
			return false;
		}
	}

	public FoodStorage(double area) {
		super(area, max_occupancy, true);
	}

	@Override
	public Boolean accepts(Character character) {
		return false;
	}

	@Override
	public double getProbability(){
		return 0.001;
	}

	public void restock() {
		stock.replaceAll((food, quantity) -> 100);
	}
}
