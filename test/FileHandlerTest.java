import datasource.FileHandler;
import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class FileHandlerTest {
    SwimmingClub swimmingClub;
    FileHandler fileHandler;

    // JUnit laver en tom mappe til hver test og sletter den bagefter
    @TempDir
    Path tempDir;

    @BeforeEach
    void setup(){
        fileHandler = new FileHandler(
                tempDir.resolve("members.csv").toString(),
                tempDir.resolve("trainingresults.csv").toString(),
                tempDir.resolve("competitionresults.csv").toString());
        swimmingClub = new SwimmingClub(
                new Trainer("junior@email.dk", "1234"),
                new Trainer("senior@email.dk", "5678")
        );
    }

    @Test
    void checkMemberInfoIsSavedAndLoadedCorrectly() throws IOException {
        Member member1 = new Member(
                "Peter Hansen",
                LocalDate.of(2005, 5, 15),   // birthday
                "peter@email.dk",
                "1234",
                LocalDate.of(2026, 1, 1),    // renewalDate
                LocalDate.of(2026, 12, 31)   // memberPaymentDue
        );

        swimmingClub.addMember(member1);
        fileHandler.saveAll(swimmingClub);

        SwimmingClub loadedClub = new SwimmingClub(
                new Trainer("junior@email.dk", "1234"),
                new Trainer("senior@email.dk", "5678")
        );
        fileHandler.loadAll(loadedClub);
        Member loaded = loadedClub.getMember(member1.getMemberID());

        assertNotNull(loaded);
        assertEquals(member1.getMemberID(), loaded.getMemberID());
        assertEquals("Peter Hansen", loaded.getName());
        assertEquals(LocalDate.of(2005, 5, 15), loaded.getBirthday());
        assertEquals("peter@email.dk", loaded.getEmail());
        assertEquals("1234", loaded.getPassword());
        assertEquals(MembershipStatus.ACTIVE, loaded.getMembership().getMembershipStatus());
        assertEquals(LocalDate.of(2026, 1, 1), loaded.getMembership().getRenewalDate());
        assertEquals(LocalDate.of(2026, 12, 31), loaded.getMembership().getMemberPaymentDue());
    }

    @Test
    void competitionSwimmerKeepsDisciplinesAndResults() throws IOException {
        CompetitionSwimmer swimmer = new CompetitionSwimmer(
                "Anna Jensen",
                LocalDate.of(2010, 3, 1),
                "anna@email.dk",
                "5678",
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 12, 31),
                swimmingClub.getJuniorTeam(),
                swimmingClub.getSeniorTeam()
        );
        swimmer.addDiscipline(SwimmingDiscipline.CRAWL);
        swimmer.addDiscipline(SwimmingDiscipline.BUTTERFLY);
        swimmer.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 61.0, LocalDate.of(2026, 11, 15)));
        swimmer.addCompetitionResult(new CompetitionResult("DM Odense", SwimmingDiscipline.CRAWL, 3, 62.5, LocalDate.of(2026, 11, 20)));

        swimmingClub.addMember(swimmer);
        fileHandler.saveAll(swimmingClub);

        SwimmingClub loadedClub = new SwimmingClub(
                new Trainer("junior@email.dk", "1234"),
                new Trainer("senior@email.dk", "5678")
        );
        fileHandler.loadAll(loadedClub);
        Member loaded = loadedClub.getMember(swimmer.getMemberID());

        // Skal stadig være en konkurrencesvømmer og ikke et almindeligt medlem
        assertInstanceOf(CompetitionSwimmer.class, loaded);
        CompetitionSwimmer loadedSwimmer = (CompetitionSwimmer) loaded;

        assertEquals(2, loadedSwimmer.getDisciplines().size());
        assertTrue(loadedSwimmer.getDisciplines().contains(SwimmingDiscipline.CRAWL));
        assertTrue(loadedSwimmer.getDisciplines().contains(SwimmingDiscipline.BUTTERFLY));

        TrainingResult training = loadedSwimmer.getBestTrainingResult(SwimmingDiscipline.CRAWL);
        assertNotNull(training);
        assertEquals(61.0, training.getTimeInSeconds());
        assertEquals(LocalDate.of(2026, 11, 15), training.getDate());

        assertEquals(1, loadedSwimmer.getCompetitionResults().size());
        CompetitionResult result = loadedSwimmer.getCompetitionResults().get(0);
        assertEquals("DM Odense", result.getCompetitionName());
        assertEquals(SwimmingDiscipline.CRAWL, result.getDiscipline());
        assertEquals(3, result.getPlacement());
        assertEquals(62.5, result.getTimeInSeconds());
        assertEquals(LocalDate.of(2026, 11, 20), result.getDate());
    }

    @Test
    void onlyBestTrainingTimeIsLoadedWhenFileHasSeveral() throws IOException {
        Files.writeString(tempDir.resolve("members.csv"), """
          COMPETITION_SWIMMER;1;Anna Jensen;2010-03-01;anna@email.dk;5678;ACTIVE;2026-01-01;2026-12-31;CRAWL
          """);
        Files.writeString(tempDir.resolve("trainingresults.csv"), """
          1;CRAWL;64.82;2026-09-12
          1;CRAWL;63.95;2026-10-20
          """);
        fileHandler.loadAll(swimmingClub);

        CompetitionSwimmer swimmer = (CompetitionSwimmer) swimmingClub.getMember(1);
        assertEquals(1, swimmer.getBestTrainingResults().size());
        assertEquals(63.95, swimmer.getBestTrainingResult(SwimmingDiscipline.CRAWL).getTimeInSeconds());
    }

    @Test
    void loadingMissingFileGivesEmptyClub() throws IOException {
        // tempDir er tom, så filerne findes ikke
        fileHandler.loadAll(swimmingClub);
        assertEquals(0, swimmingClub.getMembers().size());
    }

    @Test
    void emptyAndBrokenLinesAreSkipped() throws IOException {
        Files.writeString(tempDir.resolve("members.csv"), """
          MEMBER;1;Peter Hansen;2005-05-15;peter@email.dk;1234;ACTIVE;2026-01-01;2026-12-31;
          DETTE;ER;EN;ØDELAGT;LINJE

          MEMBER;2;Anna Jensen;2000-08-20;anna@email.dk;5678;PASSIVE;2026-01-01;2026-12-31;
          """);
        fileHandler.loadAll(swimmingClub);

        assertEquals(2, swimmingClub.getMembers().size());
        // Linjen efter den ødelagte
        assertNotNull(swimmingClub.getMember(2));
    }

    @Test
    void newMemberGetsHigherIdThanLoadedMembers() throws IOException {
        // Høje ID'er, så testen kun består, hvis indlæsningen hæver ID-tælleren
        Files.writeString(tempDir.resolve("members.csv"), """
          MEMBER;1000;Peter Hansen;2005-05-15;peter@email.dk;1234;ACTIVE;2026-01-01;2026-12-31;
          MEMBER;1001;Anna Jensen;2000-08-20;anna@email.dk;5678;PASSIVE;2026-01-01;2026-12-31;
          """);
        fileHandler.loadAll(swimmingClub);
        int highestMemberIDInFile = 1001;

        // Medlemmet skal oprettes efter loadAll, fordi ID'et gives i konstruktøren
        Member member1 = new Member(
                "Lars Nielsen",
                LocalDate.of(1990, 1, 1),
                "lars@email.dk",
                "9012",
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 12, 31)
        );
        assertTrue(member1.getMemberID() > highestMemberIDInFile);
    }
}
