import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class CompetitionSwimmerTest {

    private CompetitionSwimmer competitionSwimmer;
    private Trainer juniorTrainer;
    private Trainer seniorTrainer;
    private JuniorTeam juniorTeam;
    private SeniorTeam seniorTeam;

    @BeforeEach
    void setUp() {
        juniorTrainer = new Trainer("junior@delfin.sk.dk", "Kode123");
        seniorTrainer = new Trainer("senior@delfin.sk.dk", "Kode123");

        juniorTeam = new JuniorTeam(juniorTrainer, "Juniorholdet");
        seniorTeam = new SeniorTeam(seniorTrainer, "Seniorholdet");

        competitionSwimmer = new CompetitionSwimmer("Hans Petersen",
                                                    LocalDate.of(1951,1,20),
                                                    "hans.petersen@email.dk",
                                                    "Kode123",
                                                    LocalDate.of(2027,11,25),
                                                    LocalDate.of(2027,1,1),
                                                    juniorTeam,seniorTeam);
    }

    @Test
    void getTeam() {
        assertEquals(seniorTeam, competitionSwimmer.getTeam());
    }

    @Test
    void addDiscipline() {
        competitionSwimmer.addDiscipline(SwimmingDiscipline.CRAWL);

        assertEquals(1, competitionSwimmer.getDisciplines().size());
        assertTrue(competitionSwimmer.getDisciplines().contains(SwimmingDiscipline.CRAWL));
    }

    @Test
    void firstTrainingResultIsSaved() {
        TrainingResult result = new TrainingResult(SwimmingDiscipline.CRAWL, 60.0, LocalDate.of(2026, 11, 20));

        assertTrue(competitionSwimmer.registerTrainingResult(result));
        assertEquals(result, competitionSwimmer.getBestTrainingResult(SwimmingDiscipline.CRAWL));
    }

    @Test
    void fasterTrainingResultReplacesOldOne() {
        TrainingResult slow = new TrainingResult(SwimmingDiscipline.CRAWL, 60.0, LocalDate.of(2026, 11, 20));
        TrainingResult fast = new TrainingResult(SwimmingDiscipline.CRAWL, 58.5, LocalDate.of(2026, 11, 27));
        competitionSwimmer.registerTrainingResult(slow);

        assertTrue(competitionSwimmer.registerTrainingResult(fast));
        assertEquals(fast, competitionSwimmer.getBestTrainingResult(SwimmingDiscipline.CRAWL));
        assertEquals(1, competitionSwimmer.getBestTrainingResults().size());
    }

    @Test
    void slowerTrainingResultIsIgnored() {
        TrainingResult fast = new TrainingResult(SwimmingDiscipline.CRAWL, 58.5, LocalDate.of(2026, 11, 20));
        TrainingResult slow = new TrainingResult(SwimmingDiscipline.CRAWL, 60.0, LocalDate.of(2026, 11, 27));
        competitionSwimmer.registerTrainingResult(fast);

        assertFalse(competitionSwimmer.registerTrainingResult(slow));
        assertEquals(fast, competitionSwimmer.getBestTrainingResult(SwimmingDiscipline.CRAWL));
    }

    @Test
    void bestTrainingResultIsKeptPerDiscipline() {
        competitionSwimmer.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 58.5, LocalDate.of(2026, 11, 20)));
        competitionSwimmer.registerTrainingResult(new TrainingResult(SwimmingDiscipline.BUTTERFLY, 65.0, LocalDate.of(2026, 11, 20)));

        assertEquals(2, competitionSwimmer.getBestTrainingResults().size());
        assertNull(competitionSwimmer.getBestTrainingResult(SwimmingDiscipline.BACKSTROKE));
    }

    @Test
    void swimmerCanHaveSeveralCompetitionResults() {
        competitionSwimmer.addCompetitionResult(new CompetitionResult("DM Odense", SwimmingDiscipline.CRAWL, 1, 54.2, LocalDate.of(2026, 11, 20)));
        competitionSwimmer.addCompetitionResult(new CompetitionResult("Sjællandsmesterskab", SwimmingDiscipline.CRAWL, 3, 55.0, LocalDate.of(2026, 10, 5)));

        assertEquals(2, competitionSwimmer.getCompetitionResults().size());
    }

    @Test
    void newSwimmerHasNoResults() {
        assertTrue(competitionSwimmer.getBestTrainingResults().isEmpty());
        assertTrue(competitionSwimmer.getCompetitionResults().isEmpty());
    }

    @Test
    void getDisciplines() {
        assertTrue(competitionSwimmer.getDisciplines().isEmpty());
    }

    @Test
    void testToString() {
        String output = competitionSwimmer.toString();

        assertTrue(output.contains("Konkurrencesvømmer"));
        assertTrue(output.contains("Tilknyttet hold: Senior"));
    }
}