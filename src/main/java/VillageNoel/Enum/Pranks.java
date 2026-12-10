package main.java.VillageNoel.Enum;

public enum Pranks {
    STARTLE("le lutin surprend quelqu'un"),
    HIDE_SHOES("le lutin cache les chausure de quelqu'un"),
    SPLASH_WATER("le lutin fait tomber de l'eau sur quelqu'un"),
    SNOWBALL_FIGHT("le lutin jete un boule de neige sur quelqu'un");

    private final String name;

    Pranks(String name) {
        this.name = name;
    }

    public String getValue() {
        return name;
    }
}
