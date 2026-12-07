package model;

import java.time.LocalDate;

public class CompetitionResult extends Result {

    private final String competitionName;
    private final int placement;

    public CompetitionResult(String competitionName, SwimmingDiscipline discipline, int placement, double timeInSeconds, LocalDate date) {
        super(discipline, timeInSeconds, date);
        this.competitionName = competitionName;
        this.placement = placement;
    }

    public String getCompetitionName() {
        return competitionName;
    }

    public int getPlacement() {
        return placement;
    }

    @Override
    public String toString() {
        return competitionName + " - " + getDiscipline() + ", placering " + placement + ": " + getTimeInSeconds() + " sek. (" + getDate() + ")";
    }
}
