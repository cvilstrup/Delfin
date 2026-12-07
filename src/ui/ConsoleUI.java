package ui;

import model.Chairman;
import model.SwimmingClub;
import model.Trainer;
import model.Treasurer;

public class ConsoleUI {

    private ChairmanMenu chairmanMenu;
    private TrainerMenu trainerMenu;
    private TreasurerMenu treasurerMenu;
    private MemberMenu memberMenu;

    public ConsoleUI(SwimmingClub swimmingClub, Chairman chairman, Treasurer treasurer, Trainer juniorTrainer, Trainer seniorTrainer) {
        this.chairmanMenu = new ChairmanMenu(chairman, swimmingClub);
        this.trainerMenu = new TrainerMenu(juniorTrainer, seniorTrainer, swimmingClub);
        this.treasurerMenu = new TreasurerMenu(treasurer, swimmingClub);
        this.memberMenu = new MemberMenu(swimmingClub);
    }

    public void run() {
        boolean running = true;

        while (running) {
            showMenu();
            int choice = Input.readChoice("Vælg bruger: ");

            switch (choice) {
                case 1 -> chairmanMenu.start();
                case 2 -> trainerMenu.start();
                case 3 -> treasurerMenu.start();
                case 4 -> memberMenu.start();
                case 0 -> running = false;
                default -> IO.println("Ugyldigt valg, prøv venligst igen");
            }
        }
    }

    private void showMenu() {
        IO.println();
        IO.println("=== Hovedmenu ===");
        IO.println();
        IO.println("1. Formand");
        IO.println("2. Træner");
        IO.println("3. Kasserer");
        IO.println("4. Medlem");
        IO.println("0. Afslut");
        IO.println();
    }
}
