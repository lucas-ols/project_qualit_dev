package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Personnage.Personnage;

public class BoutiqueDeJouets extends Batiment{
	public BoutiqueDeJouets(double superficie, int capacite_accueil) {
		super(superficie, capacite_accueil, true);
	}
	@Override
	public Boolean accepter(Personnage p) {
		if (p.estHumanoide()) {
			return true;
		}
		return false;
	}

	@Override
	public double getProba(){
		return 0.20 + (this.getPersonnagesPresents().size()/this.getCapaciteAccueil());
	}
}
