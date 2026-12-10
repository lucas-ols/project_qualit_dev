package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Interface.Comporter;
import main.java.VillageNoel.Personnage.Creature;
import main.java.VillageNoel.Personnage.Personnage;

public class AireDeJeux extends Batiment{
	
	public AireDeJeux(double superficie, int capacite_accueil) {
		super(superficie, capacite_accueil, false);
	}

	@Override
	public Boolean accepter(Personnage p) {
		return true;
	}

	@Override
	public double getProba(){
		return 0.75;
	}


}

