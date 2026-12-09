package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Batiment;
import main.java.VillageNoel.Enum.Sexe;
import main.java.VillageNoel.Interface.Travailleur;

public class FeesDeNoel extends Humanoide implements Travailleur {

	public FeesDeNoel(String nom, Sexe sexe, int age, int magie_noel,Batiment lieu_initial) {
		super(nom, sexe, age, magie_noel, lieu_initial);
	}

	@Override
	public int travailler() {
		return 2;
	}

	@Override
	protected String getSon() {
		return "HIHIHIHI";
	}

	@Override
	protected boolean seReposer(Batiment l) {
		if (l.getClass().getSimpleName() == "Chalet") {
			return true;
		}
		return false;
	}

	@Override
	protected int choisirActivitee(Batiment l, String n) {
		if (l.getClass().getSimpleName() == "Ateliers") {
			System.out.println(n + "commence a travailler");
			return travailler();
		}
		return 0;
	}
}
