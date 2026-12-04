import java.time.LocalDate;

public class SwimResult {

        private String competetionName;
        private SwimmingDiscipline discipline;
        private int placement;
        private double timeInSeconds;
        private LocalDate date;

        public SwimResult(String competetionName, SwimmingDiscipline discipline, int placement, double timeInSeconds, LocalDate date) {
            this.competetionName = competetionName;
            this.discipline = discipline;
            this.placement = placement;
            this.timeInSeconds = timeInSeconds;
            this.date = date;
        }

    public String getCompetetionName() {
        return competetionName;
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
            return "Stævne" + competetionName + discipline + "placering"+ placement + ": " + timeInSeconds + " sek. (" + date + ")";
        }

}
