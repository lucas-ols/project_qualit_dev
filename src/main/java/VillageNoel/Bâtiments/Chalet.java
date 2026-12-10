package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Enum.Sexe;
import main.java.VillageNoel.Personnage.Personnage;

public class Chalet extends Batiment{

	private Sexe sexe;

	public Chalet(double superficie, int capacite_accueil) {
		super(superficie, capacite_accueil,true);
	}
	@Override
	public Boolean accepter(Personnage p) {
		if (p.estHumanoide()) {
			if(this.getPersonnagesPresents().isEmpty()) {
				this.sexe = p.getSexe();
				return true;
			}else if(this.sexe == p.getSexe()) {
				return true;
			}else {
				return false;
			}
		}
		return false;
	}

	@Override
	public double getProba(){
		return 0.10 + (this.getPersonnagesPresents().size()/this.getCapaciteAccueil());
	}
}
