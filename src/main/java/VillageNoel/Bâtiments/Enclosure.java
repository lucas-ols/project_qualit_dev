package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Personnage.Character;

/** Enclos extérieur qui n'accepte, lorsqu'il est ouvert, que des créatures d'une même classe. */
public class Enclosure extends Building{

	private String creature_type;
	private boolean is_open;

	public Enclosure(double area, int max_occupancy, boolean is_open) {
		super(area, max_occupancy, false);
		this.is_open = is_open;
	}

	@Override
	public Boolean accepts(Character character) {
		if(is_open) {
			if(!character.isHumanoid()) {
				if(this.getPresentCharacters().isEmpty()) {
					this.creature_type = character.getClass().getSimpleName();
					return true;
				}else if(!this.getPresentCharacters().isEmpty()){
					if(this.creature_type.equals(character.getClass().getSimpleName())) {
						return true;
					}else {
						return false;
					}
				}
			}
			return false;
		}
		return false;
		
	}

	@Override
	public double getProbability(){
		return 0.15 + (this.getPresentCharacters().size()/this.getMaxOccupancy());
	}

	public boolean isOpen() {
		return is_open;
	}

	public void setOpen(boolean is_open) {
		this.is_open = is_open;
	}
}
