import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
                tempDir.resolve("swimresults.csv").toString());
        swimmingClub = new SwimmingClub();
    }

    @Test
    void checkMemberInfoIsSavedAndLoadedCorrectly(){
        Member member1 = new Member(
                "Peter Hansen",
                LocalDate.of(2005, 5, 15),   // birthday
                "peter@email.dk",
                "1234",
                LocalDate.of(2026, 1, 1),    // renewalDate
                LocalDate.of(2026, 12, 31)   // memberPaymentDue
        );

        swimmingClub.addMember(member1);

        try {
            fileHandler.saveAll(swimmingClub);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try {
            fileHandler.loadAll(swimmingClub);
        } catch (IOException e) {
            IO.println("Kunne ikke indlæse data: " + e.getMessage());
        }
        swimmingClub.getMember();
        assertEquals();
    }
}