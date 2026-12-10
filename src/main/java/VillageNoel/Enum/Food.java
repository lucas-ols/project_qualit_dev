package main.java.VillageNoel.Enum;

public enum Food {

    COOKIE("Biscuit", 50),
    HOT_CHOCOLATE("Chocolats chauds", 150),
    MARSHMALLOWS("Guimauves", 20),
    OATMEAL("Gruau d'avoine", 35),
    CANDY_CANE("Sucre d'orge", 25),
    CANDIES("Bonbons", 15);

    private final int nutritional_value;
    private final String name;

    Food(String name, int nutritional_value) {
        this.name = name;
        this.nutritional_value = nutritional_value;
    }

    public String getName() {
        return name;
    }

    public int getNutritionalValue() {
        return nutritional_value;
    }
}