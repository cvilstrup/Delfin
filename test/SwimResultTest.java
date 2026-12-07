import model.SwimResult;
import model.SwimmingDiscipline;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class SwimResultTest {
    private SwimResult swimResult;
    private SwimmingDiscipline discipline;
    private LocalDate date;
    @BeforeEach
    void setUp() {
        discipline = SwimmingDiscipline.CRAWL;
        date = LocalDate.of(2026, 12, 3);
        swimResult = new SwimResult(discipline, 60.5, date);
    }

    @Test
    void getDiscipline() {
        assertEquals(discipline, swimResult.getDiscipline());
    }

    @Test
    void getTimeInSeconds() {
        assertEquals(60.5, swimResult.getTimeInSeconds());
    }

    @Test
    void getDate() {
        assertEquals(date, swimResult.getDate());
    }

    @Test
    void testToString() {
        String expected = "Crawl: 60.5 sek. (2026-12-03)";
        assertEquals(expected, swimResult.toString());
    }
}
