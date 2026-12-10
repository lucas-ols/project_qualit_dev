package main.java.VillageNoel.Enum;

public enum Cleanliness {

    GOOD("bon"),
    AVERAGE("correct"),
    BAD("mauvais");

    private final String state;

    Cleanliness(String state) {
        this.state = state;
    }

    public String getName() {
        return state;
    }
}
