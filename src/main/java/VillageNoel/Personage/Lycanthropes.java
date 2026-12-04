package main.java.VillageNoel.Personage;

import main.java.VillageNoel.Batimens.Batiment;
import main.java.VillageNoel.Enum.Sexe;
import main.java.VillageNoel.Interface.Comporter;

public class Lycanthropes extends Creature implements Comporter{

	public Lycanthropes(String nom, Sexe sexe, int age, int magie_noel, Batiment lieu_initial) {
		super(nom, sexe, age, magie_noel, lieu_initial);
	}

	@Override
	protected String getSon() {
		return "HAhaaaaAH";
	}

	@Override
	protected boolean seReposer(Batiment l) {
		if (l.getClass().getSimpleName() == "Enclos") {
			return true;
		}
		return false;
	}

	@Override
	public int seComporter() {
		return 2;
	}

	@Override
	protected int choisirActivitee(Batiment l, String n) {
		if (l.getClass().getSimpleName() == "AireDejeux" || l.getClass().getSimpleName() == "EcoleDeMagie") {
			System.out.println(n + "se comporte comme un bonne creature fantastique");
			return seComporter();
		}
		return 0;
	}

	public void devorer(){

	}
}
