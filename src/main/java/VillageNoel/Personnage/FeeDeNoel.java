package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Batiment;
import main.java.VillageNoel.Enum.Colours;
import main.java.VillageNoel.Enum.Sexe;
import main.java.VillageNoel.Interface.Travailleur;

public class FeeDeNoel extends Humanoide implements Travailleur {

	public FeeDeNoel(String nom, Sexe sexe, int age, int magie_noel,Batiment lieu_initial) {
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
		return "Chalet".equals(l.getClass().getSimpleName());
	}

	@Override
	protected int choisirActivitee(Batiment l, String n, StringBuilder sb) {
		if ("Ateliers".equals(l.getClass().getSimpleName())) {
			sb.append("\n\t│   " + Colours.WHITE.getValue() + n + " commence a travailler" + Colours.RESET.getValue());
			return travailler();
		}
		return 0;
	}
}
