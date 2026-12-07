import model.SwimmingDiscipline;
import model.TrainingResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class TrainingResultTest {
    private TrainingResult trainingResult;
    private SwimmingDiscipline discipline;
    private LocalDate date;
    @BeforeEach
    void setUp() {
        discipline = SwimmingDiscipline.CRAWL;
        date = LocalDate.of(2026, 12, 3);
        trainingResult = new TrainingResult(discipline, 60.5, date);
    }

    @Test
    void getDiscipline() {
        assertEquals(discipline, trainingResult.getDiscipline());
    }

    @Test
    void getTimeInSeconds() {
        assertEquals(60.5, trainingResult.getTimeInSeconds());
    }

    @Test
    void getDate() {
        assertEquals(date, trainingResult.getDate());
    }

    @Test
    void testToString() {
        String expected = "Crawl: 60.5 sek. (2026-12-03)";
        assertEquals(expected, trainingResult.toString());
    }

    @Test
    void fasterTimeIsSortedFirst() {
        TrainingResult slower = new TrainingResult(discipline, 65.0, date);
        TrainingResult faster = new TrainingResult(discipline, 58.2, date);
        ArrayList<TrainingResult> results = new ArrayList<>();
        results.add(trainingResult);
        results.add(slower);
        results.add(faster);

        Collections.sort(results);

        assertEquals(faster, results.get(0));
        assertEquals(trainingResult, results.get(1));
        assertEquals(slower, results.get(2));
    }
}
