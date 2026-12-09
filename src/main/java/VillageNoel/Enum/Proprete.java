package main.java.VillageNoel.Enum;

public enum Propreter {

    BON("bon"),
    CORRECT("correct"),
    MAUVAIS("mauvais");

    private final String etat;

    Propreter(String etat) {
        this.etat = etat;
    }

    public String getNom() {
        return etat;
    }
}
