package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Batiment;
import main.java.VillageNoel.Enum.Colours;
import main.java.VillageNoel.Enum.Sexe;
import main.java.VillageNoel.Interface.Divertir;

public class EnfantVisiteur extends Humanoide implements Divertir {

	public EnfantVisiteur(String nom, Sexe sexe, int age, int magie_noel,Batiment lieu_initial) {
		super(nom, sexe, age, magie_noel, lieu_initial);
	}

	@Override
	public int divertir() {
		return 4;
		
	}

	@Override
	protected String getSon() {
		return "HIHIHIHI";
	}

	@Override
	protected boolean seReposer(Batiment l) {
		if (l.getClass().getSimpleName().equals("Chalet")) {
			return true;
		}
		return false;
	}

	@Override
	protected int choisirActivitee(Batiment l, String n, StringBuilder sb) {
		sb.append("\n\t│   " + Colours.WHITE.getValue() + n + " se divertit comme un bon enfant" + Colours.RESET.getValue());
		return divertir() * 2;
	}
}
