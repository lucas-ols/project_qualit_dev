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
				System.out.println("bienvenue a l'atelier petit " + p.getClass().getSimpleName());
				return true;
			}else {
				System.out.println("l'acces vous est interdis");
				return false;
			}
		}else {
			System.out.println("seule les humanoide peuvent rentrée");
			return false;
		}
	}

	@Override
	public double getProba(){
		return 0.50;
	}
}
