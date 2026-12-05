import java.time.LocalDate;

public class CompetitionResult {

    private String competitionName;
    private SwimmingDiscipline discipline;
    private int placement;
    private double timeInSeconds;
    private LocalDate date;

    public CompetitionResult(String competitionName, SwimmingDiscipline discipline, int placement, double timeInSeconds, LocalDate date) {
        this.competitionName = competitionName;
        this.discipline = discipline;
        this.placement = placement;
        this.timeInSeconds = timeInSeconds;
        this.date = date;
    }

    public String getCompetitionName() {
        return competitionName;
    }

    public SwimmingDiscipline getDiscipline() {
        return discipline;
    }

    public int getPlacement() {
        return placement;
    }

    public double getTimeInSeconds() {
        return timeInSeconds;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return competitionName + " - " + discipline + ", placering " + placement + ": " + timeInSeconds + " sek. (" + date + ")";
    }
}
