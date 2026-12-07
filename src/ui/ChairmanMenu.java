package ui;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import model.Chairman;
import model.CompetitionSwimmer;
import model.JuniorTeam;
import model.Member;
import model.MembershipStatus;
import model.SeniorTeam;
import model.SwimmingClub;
import model.SwimmingDiscipline;

public class ChairmanMenu {

    private Chairman chairman;
    private SwimmingClub swimmingClub;

    public ChairmanMenu(Chairman chairman, SwimmingClub swimmingClub) {
        this.chairman = chairman;
        this.swimmingClub = swimmingClub;
    }

    // Denne metode kaldes fra UI.ConsoleUI: chairmanMenu.start();
    public void start() {
        String typedEmail = IO.readln("Indtast din e-mail: ");
        String typedPassword = IO.readln("Indtast din adgangskode: ");

        if (typedEmail.equalsIgnoreCase(chairman.getEmail()) && typedPassword.equals(chairman.getPassword())) {
            IO.println();
            IO.println("Velkommen, " + chairman.getName() + "😁");
            showMenu();
        } else {
            IO.println();
            IO.println("Forkert e-mail eller adgangskode. Prøv igen.");
            IO.println();
        }
    }

    private void showMenu() {
        boolean inMenu = true;

        while (inMenu) {
            IO.println();
            IO.println("=== Formand Menu ===");
            IO.println();
            IO.println("1. Opret medlem");
            IO.println("2. Vis medlemmer");
            IO.println("3. Juster medlemskabstype for et medlem");
            IO.println("4. Juster konkurrence rolle");
            IO.println("5. Fjern Medlem");
            IO.println("0. Tilbage til hovedmenu");
            IO.println();

            int choice = Input.readChoice("Vælg handling: ");

            switch (choice) {
                case 1 -> registerMember();
                case 2 -> showMembers();
                case 3 -> editMembershipStatus();
                case 4 -> editCompetitionRole();
                case 5 -> removeMember();
                case 0 -> inMenu = false;
                default -> IO.println("Ugyldigt valg, prøv igen");
            }
        }
    }

    private void registerMember() {
        boolean doubleMemberEmail = false;

        IO.println();
        IO.println("--- Opret medlem ---");

        String name = IO.readln("Indtast navn: ");
        LocalDate birthday = readChoiceBirthday("Indtast fødselsdag (DD-MM-ÅÅÅÅ): ");

        String email = "";
        String password = "";

        while (!doubleMemberEmail) {
            email = IO.readln("Indtast email: ");
            password = IO.readln("Opret og indtast adgangskode: ");

            if (swimmingClub.isEmailTaken(email)) {
                IO.println();
                IO.println("Denne email er allerede i brug. Brug venligst en anden");
            } else {
                doubleMemberEmail = true;
            }
        }

        String isCompetitiveSwimmer = readCompetitiveChoice();
        LocalDate renewalDate = LocalDate.now();
        LocalDate memberPaymentDue = LocalDate.now().plusDays(14);
        Member member;

        if (isCompetitiveSwimmer.equalsIgnoreCase("JA")) {
            JuniorTeam juniorTeam = swimmingClub.getJuniorTeam();
            SeniorTeam seniorTeam = swimmingClub.getSeniorTeam();

            CompetitionSwimmer swimmer = new CompetitionSwimmer(name, birthday, email, password, renewalDate, memberPaymentDue, juniorTeam, seniorTeam);
            chooseDisciplines(swimmer);
            member = swimmer;
        } else {
            member = new Member(name, birthday, email, password, renewalDate, memberPaymentDue);
        }

        swimmingClub.addMember(member);

        IO.println();
        IO.println("Medlemmet blev oprettet: \n" + member);
    }

    private void showMembers() {
        boolean inList = true;

        while (inList) {
            IO.println("=== Medlemmer ===");
            IO.println();
            for (Member member : swimmingClub.getMembers()) {
                IO.println(member);
                IO.println();
            }
            IO.println();

            int choice = Input.readChoice("Tast 0 for at gå tilbage: ");

            switch (choice) {
                case 0 -> inList = false;
                default -> IO.println("Ugyldigt valg, prøv igen");
            }
        }
    }

    private void editMembershipStatus() {
        if (swimmingClub.getMembers().isEmpty()) {
            IO.println();
            IO.println("Der eksisterer ingen medlemmer i svømmeklubben (endnu)");
            IO.println();
            return;
        }

        boolean inMenu = true;

        while (inMenu) {
            String typedEmail = IO.readln("Indtast medlemmets e-mail: ");
            Member foundMember = swimmingClub.findMemberByEmail(typedEmail);

            if (foundMember != null) {
                IO.println();
                IO.println("Du er nu logget ind som: " + foundMember.getName());
                IO.println(foundMember.getName() + " har et " + foundMember.getMembership().getMembershipStatus() + " medlemskab");

                MembershipStatus newMembershipStatus = readNewMembershipStatusChoice();

                if (newMembershipStatus == null) {
                    IO.println("Fejl: Det var ikke muligt at ændre medlemsskabet");
                } else {
                    foundMember.getMembership().setMembershipStatus(newMembershipStatus);
                    IO.println();
                    IO.println(foundMember.getName() + "'s medlemsstatus er nu ændret til " + newMembershipStatus);
                }
                inMenu = false;
            } else {
                IO.println("Forkert e-mail. Prøv igen.");
            }
        }
    }

    private void editCompetitionRole() {
        boolean inMenu = true;

        while (inMenu) {
            String typedEmail = IO.readln("Indtast konkurrence-svømmerens / medlemmets e-mail (eller 0 for at gå tilbage): ");

            if (typedEmail.equals("0")) {
                inMenu = false;
                continue;
            }

            Member foundMember = swimmingClub.findMemberByEmail(typedEmail);

            if (foundMember != null) {
                IO.println();
                IO.println("Medlem fundet: " + foundMember.getName());

                boolean isCurrentlyCompetitive = foundMember instanceof CompetitionSwimmer;

                if (isCurrentlyCompetitive) {
                    IO.println(foundMember.getName() + " er i øjeblikket konkurrencesvømmer.");
                    String answer = IO.readln("Vil du ændre medlemmet til almindeligt medlem? (JA/NEJ): ");

                    if (answer.equalsIgnoreCase("JA")) {
                        Member regularMember = new Member(
                                foundMember.getMemberID(),
                                foundMember.getName(),
                                foundMember.getBirthday(),
                                foundMember.getEmail(),
                                foundMember.getPassword(),
                                foundMember.getMembership().getRenewalDate(),
                                foundMember.getMembership().getMemberPaymentDue(),
                                foundMember.getMembership().getMembershipStatus()
                        );

                        int index = swimmingClub.getMembers().indexOf(foundMember);
                        swimmingClub.getMembers().set(index, regularMember);

                        IO.println();
                        IO.println(foundMember.getName() + " er nu ændret til almindeligt medlem.");
                    } else if (answer.equalsIgnoreCase("NEJ")) {
                        IO.println();
                        IO.println("Der blev ikke foretaget nogle ændringer");
                    }
                } else {
                    IO.println(foundMember.getName() + " er i øjeblikket et almindeligt medlem.");
                    String answer = IO.readln("Vil du ændre medlemmet til konkurrencesvømmer? (JA/NEJ): ");

                    if (answer.equalsIgnoreCase("JA")) {
                        CompetitionSwimmer newSwimmer = new CompetitionSwimmer(
                                foundMember.getMemberID(),
                                foundMember.getName(),
                                foundMember.getBirthday(),
                                foundMember.getEmail(),
                                foundMember.getPassword(),
                                foundMember.getMembership().getRenewalDate(),
                                foundMember.getMembership().getMemberPaymentDue(),
                                foundMember.getMembership().getMembershipStatus(),
                                new ArrayList<>(),
                                swimmingClub.getJuniorTeam(),
                                swimmingClub.getSeniorTeam()
                        );
                        chooseDisciplines(newSwimmer);

                        int index = swimmingClub.getMembers().indexOf(foundMember);
                        swimmingClub.getMembers().set(index, newSwimmer);

                        IO.println(foundMember.getName() + " er nu ændret til konkurrencesvømmer.");
                    } else if (answer.equalsIgnoreCase("NEJ")) {
                        IO.println();
                        IO.println("Der blev ikke foretaget nogle ændringer");
                    }
                }
                inMenu = false;
            } else {
                IO.println("Ingen medlemmer fundet med den e-mail. Prøv igen.");
            }
        }
    }

    private void removeMember() {
        boolean inMenu = true;

        while (inMenu) {
            IO.println();
            IO.println("Fjern Medlem");
            if (swimmingClub.getMembers().isEmpty()) {
                IO.println("Der eksisterer ikke nogen medlemmer i svømmeklubben");
                return;
            }
            int typeID = Input.readChoice("Indtast medlemmets ID eller tryk 0 for at gå tilbage: ");
            if (typeID == 0) {
                inMenu = false;
                continue;
            }
            Member foundMember = swimmingClub.getMember(typeID);
            if (foundMember != null) {
                IO.println();
                IO.println("Medlem fundet:");
                IO.println("Navn: " + foundMember.getName());
                IO.println("Medlems-ID: " + foundMember.getMemberID());
                IO.println("E-mail: " + foundMember.getEmail());
                IO.println("Medlemsstatus: " + foundMember.getMembership().getMembershipStatus());
                String answer = IO.readln("Er du sikker på, at du vil fjerne medlemmet? (Ja/Nej): ");
                if (answer.equalsIgnoreCase("Ja")) {
                    swimmingClub.removeMember(foundMember);
                    IO.println();
                    IO.println(foundMember.getName() + " er nu blevet fjernet fra svømmeklubben");
                } else {
                    IO.println();
                    IO.println("Medlemmet er ikke blevet fjernet");
                }
                inMenu = false;
            } else {
                IO.println();
                IO.println("Intet medlem er fundet med dette ID. Prøv igen");
            }
        }
    }

    private LocalDate readChoiceBirthday(String message) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        while (true) {
            try {
                String input = IO.readln(message);
                return LocalDate.parse(input, formatter);
            } catch (DateTimeParseException e) {
                IO.println("Fejl: Ugyldig dato. Brug formatet DD-MM-ÅÅÅÅ (f.eks. 15-05-1995).");
            }
        }
    }

    private void chooseDisciplines(CompetitionSwimmer swimmer) {
        SwimmingDiscipline[] disciplines = SwimmingDiscipline.values();
        boolean choosing = true;

        while (choosing) {
            IO.println();
            IO.println("Vælg disciplin:");
            for (int i = 0; i < disciplines.length; i++) {
                IO.println((i + 1) + ". " + disciplines[i]);
            }
            IO.println();
            IO.println("0. Færdig");

            int choice = Input.readChoice("Vælg: ");
            if (choice == 0) {
                choosing = false;
            } else if (choice >= 1 && choice <= disciplines.length) {
                swimmer.addDiscipline(disciplines[choice - 1]);
            } else {
                IO.println("Ugyldigt valg, prøv igen");
            }
        }
    }

    private String readCompetitiveChoice() {
        try {
            IO.println();
            String message = IO.readln("Er medlemmet en konkurrencesvømmer? (JA eller NEJ): ");
            String messageUpper = message.toUpperCase();
            return String.valueOf(messageUpper);
        } catch (NumberFormatException e) {
            return "Fejl.";
        }
    }

    private MembershipStatus readNewMembershipStatusChoice() {
        try {
            IO.println();
            String message = IO.readln("Hvad skal medlemstypen ændres til? (ACTIVE eller PASSIVE): ");
            String messageUpper = message.toUpperCase();
            return MembershipStatus.valueOf(messageUpper);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

}
