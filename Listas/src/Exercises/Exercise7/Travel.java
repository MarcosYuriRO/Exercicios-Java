package Exercises.Exercise7;

public class Travel {
    private String destiny;
    private double daysDuration;

    public Travel(String destiny, double daysDuration) {
        this.destiny = destiny;
        this.daysDuration = daysDuration;
    }

    //Getters:
    public String getDestiny() {
        return destiny;
    }

    public double getDaysDuration() {
        return daysDuration;
    }
}
