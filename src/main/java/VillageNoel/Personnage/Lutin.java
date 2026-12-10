package main.java.VillageNoel.Personnage;

import java.util.List;

import main.java.VillageNoel.Bâtiments.Batiment;
import main.java.VillageNoel.Enum.Colours;
import main.java.VillageNoel.Enum.Farces;
import main.java.VillageNoel.Enum.Sexe;
import main.java.VillageNoel.Interface.Divertir;
import main.java.VillageNoel.Interface.Travailleur;

public class Lutin extends Humanoide implements Travailleur,Divertir {

	public Lutin(String nom, Sexe sexe, int age, int magie_noel,Batiment lieu_initial) {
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
		return "Chalet".equals(l.getClass().getSimpleName());
	}

	@Override
	protected int choisirActivitee(Batiment l, String n, StringBuilder sb) {
		if ("Ateliers".equals(l.getClass().getSimpleName())) {
			sb.append(Colours.YELLOW.getValue() + "\n" + n + " commence a travailler" + Colours.RESET.getValue());
			return travailler();
		}else if ("BoutiqueDeJouets".equals(l.getClass().getSimpleName()) || "AireDeJeux".equals(l.getClass().getSimpleName())) {
			sb.append("\n\t│   " + Colours.WHITE.getValue() + n + " se divertit comme un bon lutin" + Colours.RESET.getValue());
			return divertir();
		}
		return 0;
	}

	public String faireFarces(){
		double proba = 0.15;
		Batiment bat = getBatiment();
		if (!"Ateliers".equals(bat.getClass().getSimpleName()) && Math.random()<proba) {
			Farces[] valeurs = Farces.values();
			Farces type_farces = valeurs[(int) (Math.random() * valeurs.length)];
			List<Personnage> perso =  bat.getPersonnagesPresents();
			for (Personnage p : perso) {
            	if (p.estHumanoide()) {
					p.voieFarce(1);
				}else{
					p.voieFarce(-1);
				}
            }
			return type_farces.getValue();
        }
		return "";
	}
}
