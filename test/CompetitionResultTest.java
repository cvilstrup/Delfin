import model.CompetitionResult;
import model.SwimmingDiscipline;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class CompetitionResultTest {
    private CompetitionResult competitionResult;
    private LocalDate date;
    @BeforeEach
    void setUp() {
        date = LocalDate.of(2026, 12, 3);
        competitionResult = new CompetitionResult("DM Odense", SwimmingDiscipline.CRAWL, 2, 60.5, date);
    }

    @Test
    void getCompetitionName() {
        assertEquals("DM Odense", competitionResult.getCompetitionName());
    }

    @Test
    void getDiscipline() {
        assertEquals(SwimmingDiscipline.CRAWL, competitionResult.getDiscipline());
    }

    @Test
    void getPlacement() {
        assertEquals(2, competitionResult.getPlacement());
    }

    @Test
    void getTimeInSeconds() {
        assertEquals(60.5, competitionResult.getTimeInSeconds());
    }

    @Test
    void getDate() {
        assertEquals(date, competitionResult.getDate());
    }

    @Test
    void testToString() {
        String expected = "DM Odense - Crawl, placering 2: 60.5 sek. (2026-12-03)";
        assertEquals(expected, competitionResult.toString());
    }
}
