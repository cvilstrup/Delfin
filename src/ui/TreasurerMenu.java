package ui;

import model.Member;
import model.SwimmingClub;
import model.Treasurer;

public class TreasurerMenu {

    private Treasurer treasurer;
    private SwimmingClub swimmingClub;

    public TreasurerMenu(Treasurer treasurer, SwimmingClub swimmingClub) {
        this.treasurer = treasurer;
        this.swimmingClub = swimmingClub;
    }

    public void start() {
        String typedEmail = IO.readln("Indtast din e-mail: ");
        String typedPassword = IO.readln("Indtast din adgangskode: ");

        if (typedEmail.equalsIgnoreCase(treasurer.getEmail()) && typedPassword.equals(treasurer.getPassword())) {

            IO.println();
            IO.println("Velkommen, " + treasurer.getName() + "😁");

            boolean inMenu = true;

            while (inMenu) {

                IO.println();
                IO.println("=== Kasserer Menu ===");
                IO.println("1. Vis kontingenter");
                IO.println("2. Vis medlemmer i restance");
                IO.println("0. Tilbage til hovedmenu");
                IO.println();

                int choice = Input.readChoice("Vælg handling: ");

                switch (choice) {
                    case 1 -> showExpectedRevenue();
                    case 2 -> showMembersInArrears();
                    case 0 -> inMenu = false;
                    default -> IO.println("Ugyldigt valg, prøv igen");
                }
            }

        } else {
            IO.println();
            IO.println("Forkert e-mail eller adgangskode. Prøv igen.");
            IO.println();
        }
    }


// Viser kassereren det samlede forventede kontingent for alle medlemmer
private void showExpectedRevenue() {
    IO.println();
    IO.println("--- Forventet kontingent ---");
    IO.println("Antal medlemmer: " + swimmingClub.getMembers().size());
    IO.println("Samlet forventet kontingent: " + swimmingClub.calculateRevenue() + " kr.");
}

private void showMembersInArrears() {
    for (Member member : swimmingClub.membersInArrea()) {
        IO.println(member);
        IO.println();
    }
}
}
