package main.java.VillageNoel.Enum;

public enum Colours {
    RESET("\u001B[0m"),
    RED("\u001B[31m"),
    GREEN("\u001B[32m"),
    YELLOW("\u001B[33m"),
    BLUE("\u001B[34m"),
    MAGENTA("\u001B[35m"),
    CYAN("\u001B[36m"),
    WHITE("\u001B[37m"),
    BOLD("\u001B[1m"), 
    GRAY("\033[0;38;2;79;79;79;49m");

    private final String ansiColour;

    Colours(String ansiColour) {
        this.ansiColour = ansiColour;
    }

    public String getValue() {
        return ansiColour;
    }
}
