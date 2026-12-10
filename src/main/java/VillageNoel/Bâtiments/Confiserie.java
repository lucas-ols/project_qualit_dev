package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Personnage.Personnage;

public class Confiserie extends Batiment{
	public Reserve reserve;
	
	public Confiserie(double superficie, int capacite_accueil, Reserve reserve) {
		super(superficie, capacite_accueil,true);
		this.reserve = reserve;
	}

	@Override
	public Boolean accepter(Personnage p) {
		return true;
	}

	@Override
	public double getProba(){
		return 0.20 + (this.getPersonnagesPresents().size()/this.getCapaciteAccueil());
	}

	public void reapprovisionner() {
		reserve.Stock.replaceAll((nourriture, quantite)->100);
	}
}
