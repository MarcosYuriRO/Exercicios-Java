package Exercises.Exercise8;

public class Recipe {
    private String name;
    private int minutesPreparation;

    public Recipe(String name, int minutesPreparation) {
        this.name = name;
        this.minutesPreparation = minutesPreparation;
    }

    //Getters:
    public String getName() {
        return name;
    }

    public int getMinutesPreparation() {
        return minutesPreparation;
    }
}
