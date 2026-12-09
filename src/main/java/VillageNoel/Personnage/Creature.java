package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Batiment;
import main.java.VillageNoel.Enum.Sexe;

public abstract class Creature extends Personnage{
	
	public Creature(String nom ,Sexe sexe ,int age ,int magie_noel,Batiment lieu_initial) {
		super(nom, sexe, age, magie_noel, lieu_initial);
        
	}

	@Override
	public boolean estHumanoide() {
		return false;
	}

	@Override
	protected String getSon() {
		return "HAhaaaaAH";
	}

	@Override
	protected boolean seReposer(Batiment l) {
		throw new UnsupportedOperationException("Le personnage ne possède pas de méthode : 'seReposer'");
	}

	@Override
	protected int choisirActivitee(Batiment l, String n) {
		throw new UnsupportedOperationException("Le personnage ne possède pas de méthode : 'choisirActivitee'");
	}

	protected abstract void devorer();
}
