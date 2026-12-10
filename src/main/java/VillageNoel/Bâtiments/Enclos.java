package main.java.VillageNoel.Bâtiments;

import main.java.VillageNoel.Personnage.Personnage;

public class Enclos extends Batiment{

	private String type_creature;
	private boolean est_ouvert;

	public Enclos(double superficie, int capacite_accueil, boolean est_ouvert) {
		super(superficie, capacite_accueil, false);
		this.est_ouvert = est_ouvert;
	}

	@Override
	public Boolean accepter(Personnage p) {
		if(est_ouvert) {
			if(!p.estHumanoide()) {
				if(this.getPersonnagesPresents().isEmpty()) {
					this.type_creature = p.getClass().getSimpleName();
					System.out.println("l'enclos est vide, vous pouvez rentrée");
					return true;
				}else if(!this.getPersonnagesPresents().isEmpty()){
					if(this.type_creature.equals(p.getClass().getSimpleName())) {
						System.out.println("les votre sont deja la, vous pouver rentrée");
						return true;
					}else {
						System.out.println("ce n'est pas vos congenere, l'entrée vous est interdite");
						return false;
					}
				}
			}
			System.out.println("seule les creatures peuvent rentrée");
			return false;
		}
		System.out.println("L\'enclos est fermé pour l'instant");
		return false;
		
	}

	@Override
	public double getProba(){
		return 0.50;
	}

	public boolean estouvert() {
		return est_ouvert;
	}

	public void setEstOuvert(boolean est_ouvert) {
		this.est_ouvert = est_ouvert;
	}
}
