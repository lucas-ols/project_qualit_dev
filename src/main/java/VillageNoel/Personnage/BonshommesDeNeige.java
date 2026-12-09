package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Batiment;
import main.java.VillageNoel.Enum.Sexe;
import main.java.VillageNoel.Interface.Comporter;

public class BonshommesDeNeige extends Creature implements Comporter{

	private int pv = 5;

	public BonshommesDeNeige(String nom, Sexe sexe, int age, int magie_noel, Batiment lieu_initial) {
		super(nom, sexe, age, magie_noel, lieu_initial);
	}

	@Override
	protected String getSon() {
		return "HAhaaaaAH";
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
	protected int choisirActivitee(Batiment l, String n) {
		if (l.getClass().getSimpleName() == "AireDejeux" || l.getClass().getSimpleName() == "EcoleDeMagie") {
			System.out.println(n + "se comporte comme une bonne créature fantastique");
			return seComporter();
		}
		return 0;
	}


	public void verifInterieur(){
		Batiment bat = getBatiment();
		if (bat.getInterieur()) {
			this.pv = this.pv - 1;
		}
	}
}
