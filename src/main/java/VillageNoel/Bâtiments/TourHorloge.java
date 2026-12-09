package main.java.VillageNoel.Bâtiments;

import java.util.ArrayList;

import main.java.VillageNoel.Personnage.Personnage;

public final class TourHorloge extends Batiment{
	
	private static final TourHorloge TOUR = new TourHorloge();

	public int nombre_tour;
	
	private TourHorloge() {
		super(560, 0, true);
		this.nombre_tour = 0;
	}

	@Override
	public Boolean accepter(Personnage p) {
		return false;
	}

	public void totMagieNoel(ArrayList<Batiment> bat) {
		int somme = 0;
    	for (Batiment b : bat) {
            somme += b.getTotalMagieNoel();
        }
    	System.out.println("Le total de magie de noel est de :" + somme);
	}

	public void augmentTour(){
		this.nombre_tour =  this.nombre_tour + 1;
	}

	public void getHeure(){
		System.out.println("Il est " + this.nombre_tour + " heure");

	}

	public static TourHorloge getInstance() {
		return TOUR;
	}

	@Override
	public double getProba(){
		return 0.10;
	}
}

