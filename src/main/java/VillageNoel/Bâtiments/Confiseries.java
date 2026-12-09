package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Personnage.Personnage;

public class Confiseries extends Batiment{
	
	public Confiseries(double superficie, int capacite_accueil) {
		super(superficie, capacite_accueil,true);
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
