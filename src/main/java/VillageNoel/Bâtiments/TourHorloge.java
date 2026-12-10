package main.java.VillageNoel.Bâtiments;

import java.util.ArrayList;

import main.java.VillageNoel.Personnage.Personnage;

public final class TourHorloge extends Batiment{
	
	private static final String GRAY = "\033[0;38;2;79;79;79;49m";
    private static final String WHITE = "\u001B[37m";
	private static final String YELLOW = "\u001B[33m";
	private static final String RESET = "\u001B[0m";

	private static final TourHorloge TOUR = new TourHorloge();

	public int nombre_tour;
	
	private TourHorloge() {
		super(50, 0, true);
		this.nombre_tour = 0;
	}

	@Override
	public Boolean accepter(Personnage p) {
		return false;
	}

	public int totMagieNoel(ArrayList<Batiment> bat) {
		int somme = 0;
		for (Batiment b : bat) {
		    somme += b.getTotalMagieNoel();
		}
		
		System.out.println("\n" +
		    GRAY+"╔══════════════════════════════════════════════════════════════════════╗\n" +
		    "║                    "+WHITE+"RÉSULTATS DU TOUR"+GRAY+"                                 ║\n" +
		    "║    "+WHITE+"Magie de Noël totale : "+YELLOW+ somme + " points"+GRAY+"                                 ║\n" +
		    "║    "+WHITE+"Tour actuel : "+YELLOW+ this.nombre_tour +GRAY+ "                                                   ║\n" +													
		    "╚══════════════════════════════════════════════════════════════════════╝\n"+RESET);
		
		return somme;
	}

	public ArrayList<Personnage> totPersonnages(ArrayList<Batiment> bat){
		ArrayList<Personnage> personnages = new ArrayList<Personnage>();
		for (Batiment b : bat) {
            for (Personnage p : b.getPersonnagesPresents()) {
				personnages.add(p);
			}
        }
		return personnages;
	}

	public void augmentTour(){
		this.nombre_tour =  this.nombre_tour + 1;
	}

	public void getHeure() {
		System.out.println("\n" +
		    GRAY+"╔══════════════════════════════════════════════════════════════════════╗\n" +
		    "║                          "+WHITE+"L'HORLOGE SONNE"+GRAY+"                             ║\n" +
		    "║                          "+WHITE+"Il est " + this.nombre_tour + " heure(s)"+GRAY+"	                       ║\n" +
		    "╚══════════════════════════════════════════════════════════════════════╝\n"+RESET);
	}

	public static TourHorloge getInstance() {
		return TOUR;
	}

	@Override
	public double getProba(){
		return 0.10;
	}
}

