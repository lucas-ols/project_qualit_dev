package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Personnage.Personnage;

public class EcoleDeMagie extends Batiment{
	
	public EcoleDeMagie(double superficie, int capacite_accueil) {
		super(superficie, capacite_accueil, true);
	}

	@Override
	public Boolean accepter(Personnage p) {
		if(!p.estHumanoide()) {
			System.out.println("bienvenu a l'école");
			return true;
		}
		System.out.println("l'école est accessible que au creature");
		return false;
	}

	@Override
	public double getProba(){
		return 0.75;
	}
}
