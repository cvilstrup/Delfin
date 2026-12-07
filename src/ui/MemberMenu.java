package ui;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import model.CompetitionSwimmer;
import model.Member;
import model.CompetitionResult;
import model.TrainingResult;
import model.SwimmingClub;

public class MemberMenu {

    SwimmingClub swimmingClub;

    public MemberMenu(SwimmingClub swimmingClub) {
        this.swimmingClub = swimmingClub;
    }

    public void start() {

        if (swimmingClub.getMembers().isEmpty()) {
            IO.println();
            IO.println("Der eksisterer ingen medlemmer i systemet endnu.");
            return;
        }

        Member foundMember = null;

        while (foundMember == null) {
            String typedEmail = IO.readln("Indtast din e-mail (eller 0 for at annullere): ");
            if (typedEmail.equals("0")) {
                return;
            }
            String typedPassword = IO.readln("Indtast din adgangskode: ");

            for (Member member : swimmingClub.getMembers()) {
                if (typedEmail.equalsIgnoreCase(member.getEmail()) && typedPassword.equals(member.getPassword())) {
                    foundMember = member;
                    break;
                }
            }

            if (foundMember == null) {
                IO.println("Forkert e-mail eller adgangskode. Prøv igen.\n");
            }
        }
        IO.println();
        IO.println("Velkommen, " + foundMember.getName() + "😁");

        boolean inMenu = true;
        while (inMenu) {
            IO.println();
            IO.println("=== Medlem Menu ===");
            IO.println();
            IO.println("1. Se info om mit medlemskab");
            IO.println("2. Betal for dit medlemskab");
            IO.println("3. Se mine træningstider");
            IO.println("0. Tilbage til hovedmenu");
            IO.println();

            int choice = Input.readChoice("Vælg handling: ");

            switch (choice) {
                case 1 -> showIndividualMemberInfo(foundMember);
                case 2 -> payMembership(foundMember);
                case 3 -> showIndividualMemberTrainingResults(foundMember);
                case 0 -> inMenu = false;
                default -> IO.println("Ugyldigt valg, prøv igen");
            }
        }
    }

    private void showIndividualMemberInfo(Member foundMember) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d. MMMM yyyy", Locale.forLanguageTag("da-DK"));
        String nextRenewal = foundMember.getMembership().getRenewalDate().plusYears(1).format(formatter);

        IO.println();
        IO.println("Medlems-ID: " + foundMember.getMemberID());
        IO.println("Fødselsdag: " + foundMember.getBirthday().format(formatter));
        IO.println("Medlemsstatus: " + foundMember.getMembership().getMembershipStatus());
        IO.println();
        IO.println("Du betaler " + foundMember.getMembership().calculateMembershipFee(foundMember.getAge()) + " kr. i kontingent. Dit abonnement fornyes d. " + nextRenewal);
        IO.println("Betalingsfrist: " + foundMember.getMembership().getMemberPaymentDue().format(formatter));

        if (foundMember.getMembership().getMemberPaymentDue().isBefore(LocalDate.now())) {
            IO.println("Din betalingsfrist er overskredet. Betal venligst hurtigst muligt.");
        }
    }

    private void payMembership(Member foundMember) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d. MMMM yyyy", Locale.forLanguageTag("da-DK"));

        IO.println();
        IO.println("Du skal betale " + foundMember.getMembership().calculateMembershipFee(foundMember.getAge()) + " kr. senest d. "
                + foundMember.getMembership().getMemberPaymentDue().format(formatter));
        String answer = IO.readln("Vil du betale nu? (JA/NEJ): ");

        if (answer.equalsIgnoreCase("JA")) {
            foundMember.getMembership().payMembershipFee();
            IO.println("Tak for din betaling! Din næste betalingsfrist er d. "
                    + foundMember.getMembership().getMemberPaymentDue().format(formatter));
        } else {
            IO.println("Der blev ikke foretaget nogen betaling.");
        }
    }

    private void showIndividualMemberTrainingResults(Member foundMember) {
        IO.println();
        IO.println("--- " + foundMember.getName() + "'s træningsresultater ---");
        IO.println();

        if (foundMember instanceof CompetitionSwimmer swimmer) {
            IO.println("Svømmer: " + swimmer.getName() + " (ID: " + swimmer.getMemberID() + ")");

            IO.println("\nBedste træningstider:");
            if (swimmer.getBestTrainingResults().isEmpty()) {
                IO.println(" Du har ingen registrerede træningstider (endnu).");
            }
            for (TrainingResult result : swimmer.getBestTrainingResults()) {
                IO.println(" - " + result);
            }

            IO.println("\nStævneresultater:");
            if (swimmer.getCompetitionResults().isEmpty()) {
                IO.println(" Du har ingen registrerede stævneresultater (endnu).");
            }
            for (CompetitionResult result : swimmer.getCompetitionResults()) {
                IO.println(" - " + result);
            }
        } else {
            IO.println("Du er ikke registreret som konkurrencesvømmer.");
        }
    }
}
