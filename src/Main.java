import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;
import datasource.FileHandler;
import model.Chairman;
import model.SwimmingClub;
import model.Trainer;
import model.Treasurer;
import ui.ConsoleUI;

void main() {

// Indlæser loginoplysninger fra .env-filen, så de ikke står i koden
    Properties env = new Properties();          // 1. en tom "ordbog"
    try (FileReader reader = new FileReader(".env")) {
        env.load(reader);                       // 2. fyld den fra en fil
    } catch (IOException e) {
        // Stopper programmet, hvis .env mangler, da ingen så kan logge ind
        IO.println("Kunne ikke finde .env-filen. Kopiér .env.example til .env og udfyld den.");
        return;
    }

// Opretter formand, kasserer og træner med email og password fra .env
    // 3. getProperty slår en nøgle op
    Chairman chairman = new Chairman(env.getProperty("CHAIRMAN_EMAIL"), env.getProperty("CHAIRMAN_PASSWORD"));
    Treasurer treasurer = new Treasurer(env.getProperty("TREASURER_EMAIL"), env.getProperty("TREASURER_PASSWORD"));
    Trainer juniorTrainer = new Trainer(env.getProperty("JUNIOR_TRAINER_EMAIL"), env.getProperty("JUNIOR_TRAINER_PASSWORD"));
    Trainer seniorTrainer = new Trainer(env.getProperty("SENIOR_TRAINER_EMAIL"), env.getProperty("SENIOR_TRAINER_PASSWORD"));

// Her bliver svømmeklubben oprettet med træneren til begge hold
    SwimmingClub swimmingClub = new SwimmingClub(juniorTrainer, seniorTrainer);


// Her opretter vi UI.ConsoleUI og giver den adgang til biblioteket
    ConsoleUI consoleUI = new ConsoleUI(swimmingClub, chairman, treasurer, juniorTrainer, seniorTrainer);

// Henter gemte medlemmer og svømmeresultater fra filerne
    FileHandler fileHandler = new FileHandler();
    try {
        fileHandler.loadAll(swimmingClub);
    } catch (IOException e) {
        IO.println("Kunne ikke indlæse data: " + e.getMessage());
    }

// Starter ConesoleUI så brugerne kan bruge vores system

    consoleUI.run();

// Gemmer alt når brugeren vælger "Afslut"
    try {
        fileHandler.saveAll(swimmingClub);
    } catch (IOException e) {
        IO.println("Kunne ikke gemme data: " + e.getMessage());
    }
}