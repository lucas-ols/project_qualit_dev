package main.java.VillageNoel.Enum;

/**
 * Gender d'un personnage.
 */
public enum Gender {
    MALE,
    FEMALE;

    public String getFrenchName() {
        return switch (this) {
            case MALE -> "masculin";
            case FEMALE -> "féminin";
        };
    }
}
