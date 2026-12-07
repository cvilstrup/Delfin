package model;

import java.time.LocalDate;

public class TrainingResult extends Result {

    public TrainingResult(SwimmingDiscipline discipline, double timeInSeconds, LocalDate date) {
        super(discipline, timeInSeconds, date);
    }
}
