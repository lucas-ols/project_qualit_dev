package main.java.VillageNoel.Enum;

public enum Farces {
    SURPRENDRE("le lutin surprend quelqu'un"),
    CACHER("le lutin cache les chausure de quelqu'un"),
    MOUILLER("le lutin fait tomber de l'eau sur quelqu'un"),
    BATAILLE("le lutin jete un boule de neige sur quelqu'un");

    private final String nom;

    Farces(String nom) {
        this.nom = nom;
    }

    public String getValue() {
        return nom;
    }
}
