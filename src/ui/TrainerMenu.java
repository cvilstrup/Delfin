package ui;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import model.CompetitionSwimmer;
import model.Member;
import model.CompetitionResult;
import model.TrainingResult;
import model.SwimmingClub;
import model.SwimmingDiscipline;
import model.Team;
import model.Trainer;

public class TrainerMenu {

    private Trainer juniorTrainer;
    private Trainer seniorTrainer;
    private SwimmingClub swimmingClub;
    private Team loggedInTeam;


    public TrainerMenu(Trainer juniorTrainer, Trainer seniorTrainer, SwimmingClub swimmingClub){
        this.juniorTrainer = juniorTrainer;
        this.seniorTrainer = seniorTrainer;
        this.swimmingClub = swimmingClub;
    }

    public void start() {
        String typedEmail = IO.readln("Indtast din e-mail: ");
        String typedPassword = IO.readln("Indtast din adgangskode: ");

        Trainer loggedInTrainer = null;
        String teamName = "";

        if (typedEmail.equalsIgnoreCase(juniorTrainer.getEmail())
                && typedPassword.equals(juniorTrainer.getPassword())) {

            loggedInTrainer = juniorTrainer;
            loggedInTeam = swimmingClub.getJuniorTeam();
            teamName = "Juniorhold";

        } else if (typedEmail.equalsIgnoreCase(seniorTrainer.getEmail())
                && typedPassword.equals(seniorTrainer.getPassword())) {

            loggedInTrainer = seniorTrainer;
            loggedInTeam = swimmingClub.getSeniorTeam();
            teamName = "Seniorhold";
        }

        if (loggedInTrainer == null) {
            IO.println();
            IO.println("Forkert e-mail eller adgangskode. Prøv igen.");
            IO.println();
            return;
        }

        IO.println();
        IO.println("Velkommen, " + loggedInTrainer.getName() + " (" + teamName + ") 😁");
        showMenu();
    }

    private void showMenu() {
        boolean inMenu = true;

        while (inMenu) {
            IO.println();
            IO.println("=== Træner Menu ===");
            IO.println();
            IO.println("1. Registrer træningstid");
            IO.println("2. Registrer stævneresultat");
            IO.println("3. Vis træningsresultater");
            IO.println("4. Vis stævneresultater");
            IO.println("5. Vis top 5 resultater");
            IO.println("0. Tilbage til hovedmenu");
            IO.println();

            int choice = Input.readChoice("Vælg handling: ");

            switch (choice) {
                case 1 -> registerTrainingResult();
                case 2 -> registerCompetitionResult();
                case 3 -> showTrainingResults();
                case 4 -> showCompetitionResults();
                case 5 -> showTop5Results();
                case 0 -> inMenu = false;
                default -> IO.println("Ugyldigt valg, prøv igen");
            }
        }
    }

    private void registerTrainingResult() {
        CompetitionSwimmer swimmer = findSwimmerOnOwnTeam();
        if (swimmer == null) {
            return;
        }

        SwimmingDiscipline discipline = chooseDiscipline(swimmer);
        if (discipline == null) {
            return;
        }

        double time = readTime(discipline);
        LocalDate date = readDate("Indtast datoen for træningen (DD-MM-ÅÅÅÅ): ");
        TrainingResult result = new TrainingResult(discipline, time, date);

        IO.println();
        if (swimmer.registerTrainingResult(result)) {
            IO.println("Ny bedste træningstid registreret: " + result);
        } else {
            IO.println("Tiden blev ikke gemt, fordi " + swimmer.getName() + " allerede har en bedre tid: "
                    + swimmer.getBestTrainingResult(discipline));
        }
    }

    private void registerCompetitionResult() {
        CompetitionSwimmer swimmer = findSwimmerOnOwnTeam();
        if (swimmer == null) {
            return;
        }

        IO.println("Registrering af stævneresultat for: " + swimmer.getName());
        String competitionName = IO.readln("Indtast stævnets navn: ");
        LocalDate date = readDate("Indtast stævnets dato (DD-MM-ÅÅÅÅ): ");

        SwimmingDiscipline discipline = chooseDiscipline(swimmer);
        if (discipline == null) {
            return;
        }

        int placement;
        while (true) {
            placement = Input.readChoice("Indtast placering: ");
            if (placement > 0) {
                break;
            }
            IO.println("Placering skal være større end 0");
        }

        double time = readTime(discipline);
        CompetitionResult result = new CompetitionResult(competitionName, discipline, placement, time, date);
        swimmer.addCompetitionResult(result);

        IO.println();
        IO.println("Stævneresultat registreret: " + result);
    }

    // Returnerer null, hvis træneren går tilbage, eller svømmeren ikke er på trænerens hold
    private CompetitionSwimmer findSwimmerOnOwnTeam() {
        while (true) {
            String typedEmail = IO.readln("Indtast konkurrence-svømmerens e-mail (tryk '0' for at gå tilbage): ");

            if (typedEmail.equals("0")) {
                return null;
            }

            Member foundMember = swimmingClub.findMemberByEmail(typedEmail);

            if (foundMember == null) {
                IO.println("Intet medlem fundet med e-mailen: " + typedEmail + ". Prøv igen.\n");
            } else if (!(foundMember instanceof CompetitionSwimmer swimmer)) {
                IO.println(foundMember.getName() + " er et almindeligt medlem og kan ikke få registreret tider.");
                return null;
            } else if (swimmer.getTeam() != loggedInTeam) {
                IO.println(swimmer.getName() + " tilhører ikke dit hold.");
                return null;
            } else {
                return swimmer;
            }
        }
    }

    // Returnerer null, hvis svømmeren ikke er tilmeldt nogen discipliner
    private SwimmingDiscipline chooseDiscipline(CompetitionSwimmer swimmer) {
        ArrayList<SwimmingDiscipline> disciplines = swimmer.getDisciplines();

        if (disciplines.isEmpty()) {
            IO.println(swimmer.getName() + " er ikke tilmeldt nogen svømmediscipliner endnu.");
            return null;
        }

        if (disciplines.size() == 1) {
            IO.println(swimmer.getName() + " specialiserer sig i: " + disciplines.get(0));
            return disciplines.get(0);
        }

        IO.println(swimmer.getName() + " specialiserer sig i:");
        for (int i = 0; i < disciplines.size(); i++) {
            IO.println((i + 1) + ". " + disciplines.get(i));
        }

        while (true) {
            int choice = Input.readChoice("Vælg disciplin (nummer): ");
            if (choice >= 1 && choice <= disciplines.size()) {
                return disciplines.get(choice - 1);
            }
            IO.println("Ugyldigt valg. Vælg et nummer fra listen.");
        }
    }

    private double readTime(SwimmingDiscipline discipline) {
        while (true) {
            try {
                String input = IO.readln("Indtast tid i sekunder for " + discipline + ": ");
                double time = Double.parseDouble(input.replace(',', '.'));
                if (time > 0.0) {
                    return time;
                }
                IO.println("Resultatet kan ikke være 0 eller mindre");
            } catch (NumberFormatException e) {
                IO.println("Ugyldig tid. Indtast et tal, f.eks. 65.3 eller 65,3.");
            }
        }
    }

    private LocalDate readDate(String message) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        while (true) {
            try {
                LocalDate date = LocalDate.parse(IO.readln(message), formatter);
                if (date.isAfter(LocalDate.now())) {
                    IO.println("Datoen kan ikke ligge i fremtiden.");
                } else {
                    return date;
                }
            } catch (DateTimeParseException e) {
                IO.println("Fejl: Ugyldig dato. Brug formatet DD-MM-ÅÅÅÅ (f.eks. 04-12-2026).");
            }
        }
    }

    private void showTrainingResults() {
        IO.println("--- Bedste træningstider ---");
        boolean anyResultsFound = false;

        for (Member member : swimmingClub.getMembers()) {
            if (member instanceof CompetitionSwimmer swimmer && swimmer.getTeam() == loggedInTeam) {
                ArrayList<TrainingResult> results = swimmer.getBestTrainingResults();

                if (!results.isEmpty()) {
                    anyResultsFound = true;
                    IO.println("\nSvømmer: " + swimmer.getName() + " (ID: " + swimmer.getMemberID() + ")");

                    for (TrainingResult result : results) {
                        IO.println("  - " + result);
                    }
                }
            }
        }

        if (!anyResultsFound) {
            IO.println("Der er endnu ikke registreret nogen træningstider.");
        }

        IO.println();
    }

    private void showCompetitionResults() {
        IO.println("--- Stævneresultater ---");
        boolean anyResultsFound = false;

        for (Member member : swimmingClub.getMembers()) {
            if (member instanceof CompetitionSwimmer swimmer && swimmer.getTeam() == loggedInTeam) {
                ArrayList<CompetitionResult> results = swimmer.getCompetitionResults();

                if (!results.isEmpty()) {
                    anyResultsFound = true;
                    IO.println("\nSvømmer: " + swimmer.getName() + " (ID: " + swimmer.getMemberID() + ")");

                    for (CompetitionResult result : results) {
                        IO.println("  - " + result);
                    }
                }
            }
        }

        if (!anyResultsFound) {
            IO.println("Der er endnu ikke registreret nogen stævneresultater.");
        }

        IO.println();
    }

    private void showTop5Results() {
        IO.println("--- Delfinens Top 5 resultater ---");

        IO.println("\n--- Delfinens Juniorhold ---");
        printTop5ForTeam(swimmingClub.getJuniorTeam());

        IO.println("\n--- Delfinens Seniorhold ---");
        printTop5ForTeam(swimmingClub.getSeniorTeam());

        IO.println();
    }

    private void printTop5ForTeam(Team team) {
        boolean anyResultsFound = false;

        for (SwimmingDiscipline discipline : SwimmingDiscipline.values()) {
            List<Map.Entry<CompetitionSwimmer, TrainingResult>> top5 = swimmingClub.getTop5ForDiscipline(team, discipline);

            if (!top5.isEmpty()) {
                anyResultsFound = true;
                IO.println("\nDisciplin: " + discipline);

                for (int i = 0; i < top5.size(); i++) {
                    CompetitionSwimmer swimmer = top5.get(i).getKey();
                    TrainingResult result = top5.get(i).getValue();

                    IO.println((i + 1) + ". " + swimmer.getName() + " - " + result.getTimeInSeconds() + " sek. (" + result.getDate() + ")");
                }
            }
        }

        if (!anyResultsFound) {
            IO.println("Der er endnu ikke registreret nogen svømmetider for dette hold (endnu).");
        }
    }
}
