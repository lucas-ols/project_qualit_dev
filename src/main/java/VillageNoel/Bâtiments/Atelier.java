package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Personnage.Personnage;

public class Atelier extends Batiment{
	
	public Atelier(double superficie, int capacite_accueil) {
		super(superficie, capacite_accueil, true);
	}

	@Override
	public Boolean accepter(Personnage p) {
		if(p.estHumanoide()) {
			if(p.getClass().getSimpleName().equals("Lutin") || p.getClass().getSimpleName().equals("FeeDeNoel")) {
				return true;
			}else {
				return false;
			}
		}else {
			return false;
		}
	}

	@Override
	public double getProba(){
		return 0.15 + (this.getPersonnagesPresents().size()/this.getCapaciteAccueil());
	}
}
