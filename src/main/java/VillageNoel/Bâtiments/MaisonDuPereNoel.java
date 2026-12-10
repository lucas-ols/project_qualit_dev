package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Personnage.Personnage;

public final class MaisonDuPereNoel extends Batiment{
	
	private static final MaisonDuPereNoel MAISON = new MaisonDuPereNoel();
	
	private MaisonDuPereNoel() {
		super(200, 0,true);
	}

	@Override
	public Boolean accepter(Personnage p) {
		return false;
	}

	public static MaisonDuPereNoel getInstance() {
		return MAISON;
	}

	@Override
	public double getProba(){
		return 0.10;
	}
}
