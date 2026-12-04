import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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
    }

    public void showMenu() {
        boolean inMenu = true;

        while (inMenu) {
            IO.println();
            IO.println("=== Træner Menu ===");
            IO.println();
            IO.println("1. Register svømmetid");
            IO.println("2. Vis træningsresultater");
            IO.println("3. Vis stævne resultater");
            IO.println("4. Vis top 5 resultater");
            IO.println("0. Tilbage til hovedmenu");
            IO.println();

            int choice = Input.readChoice("Vælg handling: ");

            switch (choice) {
                case 1 -> registerSwimtime();
                case 2 -> showTrainingResults();
                case 3 -> showCompetitionResults();
                case 4 -> showTop5Results();
                case 0 -> inMenu = false;
                default -> IO.println("Ugyldigt valg, prøv igen");
            }
        }
    }
    private void registerSwimtime() {
        boolean inMenu = true;

        while (inMenu) {
            String typedEmail = IO.readln("Indtast konkurrence-svømmerens e-mail (tryk '0' for at gå tilbage): ");

            if (typedEmail.equals("0")) {
                inMenu = false;
                continue;
            }

            Member foundMember;

            foundMember = swimmingClub.findMemberByEmail(typedEmail);

            if (foundMember == null) {
                IO.println("Intet medlem fundet med e-mailen: " + typedEmail + ". Prøv igen.\n");
                continue;
            }
            if (!(foundMember instanceof CompetitionSwimmer swimmer)){
                IO.println("Dette medlem er ikke konkurrencesvømmer.");
            }

            if (foundMember instanceof CompetitionSwimmer swimmer) {

                if (swimmer.getTeam() != loggedInTeam) {
                    IO.println(swimmer.getName() + " tilhører ikke dit hold.");
                    inMenu = false;
                    continue;
                }
                IO.println("Registering af stævneresultat for: " + swimmer.getName());
                String competetionName = IO.readln("Indtast stævnets navn");

                ArrayList<SwimmingDiscipline> disciplines = swimmer.getDisciplines();

                if (disciplines.isEmpty()) {
                    IO.println(swimmer.getName() + " er ikke tilmeldt nogen svømmediscipliner endnu.");
                } else {
                    SwimmingDiscipline chosenDiscipline;

                    if (disciplines.size() == 1) {
                        chosenDiscipline = disciplines.get(0);
                        IO.println(swimmer.getName() + " specialiserer sig i: " + chosenDiscipline);
                    } else {
                        IO.println(swimmer.getName() + " specialiserer sig i:");
                        for (int i = 0; i < disciplines.size(); i++) {
                            IO.println((i + 1) + ". " + disciplines.get(i));
                        }
                        int choice;

                        while (true) {
                            choice = Input.readChoice("Vælg disciplin (nummer): ");

                            if (choice >= 1 && choice <= disciplines.size()) {
                                break;
                            }

                            IO.println("Ugyldigt valg. Vælg et nummer fra listen.");
                        }

                        chosenDiscipline = disciplines.get(choice - 1);
                    }
                    int placement;
                    while (true) {
                        placement = Input.readChoice("Indtast placering");
                        if (placement > 0) {
                            break;
                        } IO.println("Placering skal være større end 0");
                    }
                    double time = 0;
                    boolean validTime = false;

                    while (!validTime) {
                        try {
                            String input = IO.readln("Indtast tid i sekunder for " + chosenDiscipline + ": ");
                            time = Double.parseDouble(input.replace(',', '.'));
                            if (time <= 0.0) {
                                IO.println("Resultatet kan ikke være 0 eller mindre");
                            } else {
                                validTime = true;
                            }

                        } catch (NumberFormatException e) {
                            IO.println("Ugyldig tid. Indtast et tal, f.eks. 65.3 eller 65,3.");
                        }
                    }
                    SwimResult result = new SwimResult(competetionName, chosenDiscipline, placement ,time, LocalDate.now());
                    swimmer.addSwimResult(result);

                    IO.println();
                    IO.println("Tid registreret: " + result);
                }

                inMenu = false;

            } else {
                IO.println(foundMember.getName() + " er et almindeligt medlem og kan ikke få registreret konkurrencetider.");
                inMenu = false;
            }
        }
    }

    private void showTrainingResults() {

        IO.println("--- Registrerede svømmetider ---");
        boolean anyResultsFound = false;

        for (Member member : swimmingClub.getMembers()) {

            if (member instanceof CompetitionSwimmer swimmer && swimmer.getTeam() == loggedInTeam) {
                ArrayList<SwimResult> results = swimmer.getSwimResults();

                if (!results.isEmpty()) {
                    anyResultsFound = true;
                    IO.println("\nSvømmer: " + swimmer.getName() + " (ID: " + swimmer.getMemberID() + ")");

                    for (SwimResult result : results) {
                        IO.println("  - " + result);
                    }
                }
            }
        }

        if (!anyResultsFound) {
            IO.println("Der er endnu ikke registreret nogen svømmetider.");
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
            List<Map.Entry<CompetitionSwimmer, SwimResult>> top5 = swimmingClub.getTop5ForDiscipline(team, discipline);

            if (!top5.isEmpty()) {
                anyResultsFound = true;
                IO.println("\nDisciplin: " + discipline);

                for (int i = 0; i < top5.size(); i++) {
                    CompetitionSwimmer swimmer = top5.get(i).getKey();
                    SwimResult result = top5.get(i).getValue();

                    IO.println((i + 1) + ". " + swimmer.getName() + " - " + result.getTimeInSeconds() + " sek. (" + result.getDate() + ")");
                }
            }
        }

        if (!anyResultsFound) {
            IO.println("Der er endnu ikke registreret nogen svømmetider for dette hold (endnu).");
        }
    }

    private void showCompetitionResults() {
        IO.println(" Stævne Resultater ");
        boolean anyResultFound = false;
        for (Member member : swimmingClub.getMembers()) {
            if (member instanceof CompetitionSwimmer swimmer && swimmer.getTeam() == loggedInTeam) {
                ArrayList<SwimResult> results = swimmer.getSwimResults();
                if (!results.isEmpty()) {
                    anyResultFound = true;
                    IO.println("Svømmer: " + swimmer.getName() + "(ID: " + swimmer.getMemberID() + ")");
                    for (SwimResult result : results) {
                        IO.println(" - " + result);
                    }
                }
            }
            if (!anyResultFound) {
                IO.println("Der er ikke registeret nogen stævneresultat endnu");
            }
            IO.println();
        }
    }
}
