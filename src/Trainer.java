public class Trainer extends Employee {

    Trainer(String trainerEmail, String trainerPassword){
        this.trainerEmail=trainerEmail;
        this.trainerPassword=trainerPassword;
    }

    public String getName() {
        return name;
    }

    public String getTrainerEmail() {
        return trainerEmail;
    }

    public String getTrainerPassword() {
        return trainerPassword;
    Trainer(String trainerEmail, String trainerPassword) {
        super("Hr. Trænermand", trainerEmail, trainerPassword);
    }

    // Bruges af holdene i SwimmingClub, som ikke har et login
    Trainer() {
        this(null, null);
    }
}
