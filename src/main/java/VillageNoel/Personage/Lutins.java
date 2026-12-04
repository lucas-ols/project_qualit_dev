package main.java.VillageNoel.Personage;

import main.java.VillageNoel.Batimens.Batiment;
import main.java.VillageNoel.Enum.Sexe;
import main.java.VillageNoel.Interface.Divertir;
import main.java.VillageNoel.Interface.Travailleur;

public class Lutins extends Humanoide implements Travailleur,Divertir {

	public Lutins(String nom, Sexe sexe, int age, int magie_noel,Batiment lieu_initial) {
		super(nom, sexe, age, magie_noel, lieu_initial);
	}

	@Override
	public int divertir() {
		return 2;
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
		}else if (l.getClass().getSimpleName() == "BoutiqueDeJouets" || l.getClass().getSimpleName() == "AireDeJeux") {
			System.out.println(n + "se divertie comme un bon lutin");
			return divertir();
		}
		return 0;
	}

}
