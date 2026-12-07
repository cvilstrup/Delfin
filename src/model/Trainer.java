package model;

public class Trainer extends Employee {

    public Trainer(String trainerEmail, String trainerPassword) {
        super("Hr. Trænermand", trainerEmail, trainerPassword);
    }

    // Bruges af holdene i model.SwimmingClub, som ikke har et login
    Trainer() {
        this(null, null);
    }
}