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
		return 0.10 + (this.getPersonnagesPresents().size()/this.getCapaciteAccueil());
	}
}
