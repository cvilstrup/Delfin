package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class CompetitionSwimmer extends Member {
    private JuniorTeam juniorTeam;
    private SeniorTeam seniorTeam;
    private ArrayList<SwimmingDiscipline> disciplines = new ArrayList<>();
    // Kun den bedste træningstid gemmes for hver disciplin, så listen har højst én tid pr. disciplin
    private ArrayList<TrainingResult> bestTrainingResults = new ArrayList<>();
    private ArrayList<CompetitionResult> competitionResults = new ArrayList<>();

    public CompetitionSwimmer(String name, LocalDate birthday, String email, String password, LocalDate renewalDate, LocalDate memberPaymentDue,
                              JuniorTeam juniorTeam, SeniorTeam seniorTeam) {
        super(name, birthday, email, password, renewalDate, memberPaymentDue);
        this.juniorTeam = juniorTeam;
        this.seniorTeam = seniorTeam;
    }

    public CompetitionSwimmer(int existingMemberID, String name, LocalDate birthday, String email, String password, LocalDate renewalDate, LocalDate memberPaymentDue, MembershipStatus membershipStatus, JuniorTeam juniorTeam, SeniorTeam seniorTeam) {
        super(existingMemberID, name, birthday, email, password, renewalDate, memberPaymentDue, membershipStatus);
        this.juniorTeam = juniorTeam;
        this.seniorTeam=seniorTeam;
    }

    // Returnerer true, hvis tiden blev svømmerens nye bedste tid i disciplinen
    public boolean registerTrainingResult(TrainingResult result) {
        TrainingResult currentBest = getBestTrainingResult(result.getDiscipline());

        if (currentBest == null) {
            bestTrainingResults.add(result);
            return true;
        }
        if (result.getTimeInSeconds() < currentBest.getTimeInSeconds()) {
            bestTrainingResults.remove(currentBest);
            bestTrainingResults.add(result);
            return true;
        }
        return false;
    }

    public TrainingResult getBestTrainingResult(SwimmingDiscipline discipline) {
        for (TrainingResult result : bestTrainingResults) {
            if (result.getDiscipline() == discipline) {
                return result;
            }
        }
        return null;
    }

    public ArrayList<TrainingResult> getBestTrainingResults() {
        return bestTrainingResults;
    }

    public void addCompetitionResult(CompetitionResult result) {
        competitionResults.add(result);
    }

    public ArrayList<CompetitionResult> getCompetitionResults() {
        return competitionResults;
    }

    public Team getTeam() {
        if (getAge() < 18) {
            return juniorTeam;
        }
        return seniorTeam;
    }

    public void addDiscipline(SwimmingDiscipline discipline) {
        if (!disciplines.contains(discipline)) {
            disciplines.add(discipline);
        }
    }

    public ArrayList<SwimmingDiscipline> getDisciplines() {
        return disciplines;
    }

    @Override
    public String toString() {
        String teamName = (getTeam() instanceof JuniorTeam) ? "Junior" : "Senior";

        String baseInfo = super.toString().replace("Almindeligt medlem", "Konkurrencesvømmer");

        return String.format("""
                        %s
                        Tilknyttet hold: %s, Discipliner: %s""",
                baseInfo, teamName, disciplines);
    }
}
