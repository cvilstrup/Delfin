import java.time.LocalDate;

// Fælles for træningstider og stævneresultater; et resultat er altid den ene af de to
public abstract class Result {

    private final SwimmingDiscipline discipline;
    private final double timeInSeconds;
    private final LocalDate date;

    public Result(SwimmingDiscipline discipline, double timeInSeconds, LocalDate date) {
        this.discipline = discipline;
        this.timeInSeconds = timeInSeconds;
        this.date = date;
    }

    public SwimmingDiscipline getDiscipline() {
        return discipline;
    }

    public double getTimeInSeconds() {
        return timeInSeconds;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return discipline + ": " + timeInSeconds + " sek. (" + date + ")";
    }
}
