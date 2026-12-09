package main.java.VillageNoel.Personage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import main.java.VillageNoel.Bâtiments.Batiment;
import main.java.VillageNoel.Enum.Farces;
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
			System.out.println(n + "se divertit comme un bon lutin");
			return divertir();
		}
		return 0;
	}

	public void faireFarces(){
		double proba = 0.15;
		Batiment bat = getBatiment();
		if (bat.getClass().getSimpleName() != "Ateliers" && Math.random()<proba) {
			Farces[] valeurs = Farces.values();
			Farces type_farces = valeurs[(int) (Math.random() * valeurs.length)];
			List<Personnage> perso =  bat.getPersonnagesPresents();
			switch (type_farces) {
    			case SURPRENDRE:
        			System.out.println("le lutin surprend quelqu'un");
        			break; // Important pour sortir du switch
   				case CACHER:
        			System.out.println("le lutin cache les chausure de quelqu'un");
        			break;
				case MOUILLER:
        			System.out.println("le lutin fait tomber de l'eau sur quelqu'un");
        			break;
				case BATAILLE:
        			System.out.println("le lutin jete un boule de neige sur quelqu'un");
        			break;
			}
			for (Personnage p : perso) {
            	if (p.estHumanoide()) {
					p.voieFarce(1);
				}else{
					p.voieFarce(-1);
				}
            }
        }
	}
}
