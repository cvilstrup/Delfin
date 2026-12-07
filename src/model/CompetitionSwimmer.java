package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class CompetitionSwimmer extends Member {
    private JuniorTeam juniorTeam;
    private SeniorTeam seniorTeam;
    private ArrayList<SwimmingDiscipline> disciplines = new ArrayList<>();
    private ArrayList<SwimResult> swimResults = new ArrayList<>();

    public CompetitionSwimmer(String name, LocalDate birthday, String email, String password, LocalDate renewalDate, LocalDate memberPaymentDue,
                              JuniorTeam juniorTeam, SeniorTeam seniorTeam) {
        super(name, birthday, email, password, renewalDate, memberPaymentDue);
        this.juniorTeam = juniorTeam;
        this.seniorTeam = seniorTeam;
    }

    public CompetitionSwimmer(int existingMemberID, String name, LocalDate birthday, String email, String password, LocalDate renewalDate, LocalDate memberPaymentDue, MembershipStatus membershipStatus, ArrayList<SwimResult> swimResults, JuniorTeam juniorTeam, SeniorTeam seniorTeam) {
        super(existingMemberID, name, birthday, email, password, renewalDate, memberPaymentDue, membershipStatus);
        this.juniorTeam = juniorTeam;
        this.seniorTeam=seniorTeam;
        this.swimResults = (swimResults != null) ? swimResults : new ArrayList<>();
    }

    public SwimResult getBestResultForDiscipline(SwimmingDiscipline discipline) {
        SwimResult bestResult = null;
        for (SwimResult result : swimResults) {
            if (result.getDiscipline() == discipline) {
                if (bestResult == null || result.getTimeInSeconds() < bestResult.getTimeInSeconds()) {
                    bestResult = result;
                }
            }
        }
        return bestResult;
    }

    public Team getTeam() {
        if (getAge() < 18) {
            return juniorTeam;
        }
        return seniorTeam;
    }

    public ArrayList<SwimResult> getSwimResults() {
        return swimResults;
    }

    public void addDiscipline(SwimmingDiscipline discipline) {
        if (!disciplines.contains(discipline)) {
            disciplines.add(discipline);
        }
    }

    public ArrayList<SwimmingDiscipline> getDisciplines() {
        return disciplines;
    }

    public void addSwimResult(SwimResult result) {
        swimResults.add(result);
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
