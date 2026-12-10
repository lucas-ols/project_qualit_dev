package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Personnage.Personnage;

public class Enclos extends Batiment{

	private String type_creature;
	private boolean est_ouvert;

	public Enclos(double superficie, int capacite_accueil, boolean est_ouvert) {
		super(superficie, capacite_accueil, false);
		this.est_ouvert = est_ouvert;
	}

	@Override
	public Boolean accepter(Personnage p) {
		if(est_ouvert) {
			if(!p.estHumanoide()) {
				if(this.getPersonnagesPresents().isEmpty()) {
					this.type_creature = p.getClass().getSimpleName();
					return true;
				}else if(!this.getPersonnagesPresents().isEmpty()){
					if(this.type_creature.equals(p.getClass().getSimpleName())) {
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
	public double getProba(){
		return 0.15 + (this.getPersonnagesPresents().size()/this.getCapaciteAccueil());
	}

	public boolean estouvert() {
		return est_ouvert;
	}

	public void setEstOuvert(boolean est_ouvert) {
		this.est_ouvert = est_ouvert;
	}
}
