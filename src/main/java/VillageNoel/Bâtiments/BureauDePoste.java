package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Personnage.Personnage;

public class BureauDePoste extends Batiment{

	public BureauDePoste(double superficie, int capacite_accueil) {
		super(superficie, capacite_accueil, true);
	}

	@Override
	public Boolean accepter(Personnage p) {
		if(p.estHumanoide()) {
			if(p.getClass().getSimpleName().equals("ElfePostier")) {
				System.out.println("bienvenu au bureau de poste");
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
