package Exercises.Exercise10;

public class Athlete {
    private String name;
    private String modality;
    private double score;

    public Athlete(String name, String modality, double score) {
        this.name = name;
        this.modality = modality;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public String getModality() {
        return modality;
    }

    public double getScore() {
        return score;
    }
}
