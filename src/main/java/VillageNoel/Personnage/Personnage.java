package main.java.VillageNoel.Personnage;

import main.java.VillageNoel.Bâtiments.Batiment;
import main.java.VillageNoel.Bâtiments.Confiserie;
import main.java.VillageNoel.Enum.Nourriture;
import main.java.VillageNoel.Enum.Sexe;

public abstract class Personnage {

	private String nom ; 
	private Sexe sexe ; 
	private int age ; 
	private int faim = 0; 
	private int fatigue = 0;
	private Boolean seRepose = false; 
	private int magie_noel;
	private boolean bruyant = false;
	private Batiment batiment_actuel;
	
	public Personnage(String nom ,Sexe sexe ,int age ,int magie_noel,Batiment lieu_initial) {
		this.nom = nom;
		this.sexe = sexe;
		this.age = age;
		this.magie_noel = magie_noel;
		this.bruyant = false;

		this.batiment_actuel = lieu_initial;
        if (lieu_initial != null && lieu_initial.ajouterPersonnage(this)) {
    	this.batiment_actuel = lieu_initial;
        }
	}
	
	//Méthodes abstraites:
    protected abstract String getSon();
    public abstract boolean estHumanoide();

    // Emettre un son
    public void emettreSon() {
        System.out.println(this.nom + " : " + this.getSon());
		this.bruyant = true;
    }
	public void arreterSon() {
		this.bruyant = false;
	}

	public boolean estBruyant() {
		return this.bruyant;
	}
	public boolean getSeRepose() {
		return this.seRepose;
	}

	public String getNom() {
		return this.nom;
	}
	
	public Sexe getSexe() {
		return this.sexe;
	}
	
	public int getAge() {
		return this.age;
	}
	
	public int getMagieNoel() {
		return this.magie_noel;
	}

	public void voieFarce(int n) {
		this.magie_noel = this.magie_noel + n;
	}

	public void voieDevore(int n) {
		this.magie_noel = Math.max(0, this.magie_noel - n);
	}

	public Batiment getBatiment() {
		return this.batiment_actuel;
	}

	public void quitterBatiment() {
		this.batiment_actuel = null;
	}
	
	public int getFaim() {
		return this.faim;
	}

	public void affamer(int faim) {
		if(this.faim < 100) {
			if(this.faim + faim <= 100) {
				this.faim += faim;
			}
			this.faim = 100;
		}
		
	}

	public void fatiguer(int fatigue) {
		if(this.faim < 100) {
			if(this.fatigue + fatigue <= 100) {
				this.fatigue += fatigue;
			}
			this.faim = 100;
		}
		
	}
	
	public Batiment getBatimentActuel() {
		return this.batiment_actuel;
	}
	
	public int getFaim() {
		return this.faim;
	}

	public void affamer(int faim) {
		if(this.faim < 100) {
			if(this.faim + faim <= 100) {
				this.faim += faim;
			}
			this.faim = 100;
		}
		
	}

	public void fatiguer(int fatigue) {
		if(this.faim < 100) {
			if(this.fatigue + fatigue <= 100) {
				this.fatigue += fatigue;
			}
			this.faim = 100;
		}
		
	}
	
	public Batiment getBatimentActuel() {
		return this.batiment_actuel;
	}
	
	public void deplacer(Batiment nouveauBatiment) {
        if (this.seRepose) {
            System.out.println(nom + " se repose actuellement et ne peut pas se déplacer.");
            return;
        }

        if (nouveauBatiment.ajouterPersonnage(this)) {
    		if (this.batiment_actuel != null) {
        		this.batiment_actuel.retirerPersonnage(this);
    		}
    		this.batiment_actuel = nouveauBatiment;
    		System.out.println(nom + " s'est déplacé avec succès.");
		} else {
    		System.out.println(nom + " s'est vu refuser l'accès au bâtiment.");
		}
    }

	protected abstract boolean seReposer(Batiment l);


	public void etatRepos() {
		if (!this.seRepose) {
			if (seReposer(this.batiment_actuel)) {
				this.seRepose = true;
				System.out.println(nom + " se met au repos, bonne nuit.");
			}
		}else{
			 System.out.println(nom + " se repose deja.");
		}
	} 

	protected abstract int choisirActivitee(Batiment l, String n);
	
	public int activitee() {
		int plus = choisirActivitee(batiment_actuel, nom);
		this.magie_noel = this.magie_noel + plus; 
		return plus;
	} 

	public void manger(Nourriture plat) {
		if (this.seRepose) {
			System.out.println(nom + " se repose et ne peut pas manger pour l'instant.");
			return;
		}
		if(batiment_actuel.getClass().getSimpleName().equals("Confiserie")) {
			Confiserie confiserie = (main.java.VillageNoel.Bâtiments.Confiserie) batiment_actuel;
			if(confiserie.reserve.enStock(plat))	{
				this.faim -= plat.getValeurNutritive();
				if (this.faim < 0) {
					this.faim = 0;
				}
				confiserie.reserve.diminuer(plat);
				System.out.println(nom + " a mangé " + plat.getNom() + ". Sa faim est maintenant de " + this.faim);
			} else {
				System.out.println("Il n'y a plus le plat demandé (" + plat.getNom() + ") n'est plus disponible");
			}
		}
	}
}
