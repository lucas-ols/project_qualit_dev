package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Batiment;
import main.java.VillageNoel.Enum.Colours;
import main.java.VillageNoel.Enum.Sexe;
import main.java.VillageNoel.Interface.Comporter;

public class Renne extends Creature implements Comporter{

	public Renne(String nom, Sexe sexe, int age, int magie_noel, Batiment lieu_initial) {
		super(nom, sexe, age, magie_noel, lieu_initial);
	}
	
	@Override
	protected String getSon() {
		return "HAhaaaaAH";
	}

	@Override
	protected boolean seReposer(Batiment l) {
		if (l.getClass().getSimpleName().equals("Enclos")) {
			return true;
		}
		return false;
	}

	@Override
	public int seComporter() {
		return 2;
	}

	@Override
	protected int choisirActivitee(Batiment l, String n, StringBuilder sb) {
		if (l.getClass().getSimpleName().equals("AireDeJeux") || l.getClass().getSimpleName().equals("EcoleDeMagie")) {
			sb.append("\n\t│   " + Colours.WHITE.getValue() + n + " se comporte en fantastique" + Colours.RESET.getValue());
			return seComporter();
		}
		return 0;
	}
}
