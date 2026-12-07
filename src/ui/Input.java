package ui;

public class Input {
    public static int readChoice(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(IO.readln(prompt));
            } catch (NumberFormatException e) {
                IO.println("Indtast venligst et gyldigt tal.");
            }
        }
    }
}
