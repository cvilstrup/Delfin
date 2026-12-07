package model;

public abstract class Team {
    private String name;
    private Trainer trainer;

    Team(Trainer trainer, String name) {
        this.trainer = trainer;
        this.name = name;
    }

    public Trainer getTrainer() {
        return trainer;
    }
}