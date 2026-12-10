package main.java.VillageNoel.Personnage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import main.java.VillageNoel.Bâtiments.Batiment;
import main.java.VillageNoel.Enum.Proprete;
import main.java.VillageNoel.Enum.Sexe;
import main.java.VillageNoel.Interface.Comporter;

public class BonhommeDeNeige extends Creature implements Comporter{

	private int pv = 5;

	public BonhommeDeNeige(String nom, Sexe sexe, int age, int magie_noel, Batiment lieu_initial) {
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
		if (l.getClass().getSimpleName().equals("AireDeJeux") || l.getClass().getSimpleName().equals("EcoleDeMagie")) {
			System.out.println(n + " se comporte comme une bonne créature fantastique");
			return seComporter();
		}
		return 0;
	}

	public void devorer(){
		double proba = 0.05;
		Batiment bat = getBatiment();
        if(Math.random()<proba){
			List<Personnage> perso =  bat.getPersonnagesPresents();
			List<Personnage> humain = new ArrayList<>();
			for (Personnage p : perso) {
                if (p.estHumanoide()) {
					humain.add(p);
				}
            }
        	Collections.shuffle(humain);
			Personnage persoChoisi = humain.get(0);
			bat.retirerPersonnage(persoChoisi);
			for (Personnage p : bat.getPersonnagesPresents()) {
                p.voieDevore(2);
            }
        }
	}

	public void verifInterieur(){
		Batiment bat = getBatiment();
		if (bat.getInterieur()) {
			this.pv = this.pv - 1;
			if (this.pv <= 0) {
				fondre(bat);
			}
		}
	}

	public boolean estFondu() {
		return this.pv <= 0;
	}

	public void fondre(Batiment bat) {
		System.out.println(getNom() + " a fondu !");
		bat.retirerPersonnage(this);
	}
}