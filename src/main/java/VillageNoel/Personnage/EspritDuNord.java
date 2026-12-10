package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Batiment;
import main.java.VillageNoel.Enum.Colours;
import main.java.VillageNoel.Enum.Sexe;
import main.java.VillageNoel.Interface.Comporter;

public class EspritDuNord extends Creature implements Comporter{

	public EspritDuNord(String nom, Sexe sexe, int age, int magie_noel, Batiment lieu_initial) {
		super(nom, sexe, age, magie_noel, lieu_initial);
	}

	@Override
	protected boolean seReposer(Batiment l) {
		return "Enclos".equals(l.getClass().getSimpleName());
	}

	@Override
	public int seComporter() {
		return 2;
	}

	@Override
	protected int choisirActivitee(Batiment l, String n, StringBuilder sb) {
		if ("AireDeJeux".equals(l.getClass().getSimpleName()) || "EcoleDeMagie".equals(l.getClass().getSimpleName())) {
			sb.append("\n\t│   " + Colours.WHITE.getValue() + n + " se comporte comme une bonne créature fantastique" + Colours.RESET.getValue());
			return seComporter();
		}
		return 0;
	}

}
