import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class SwimmingClub {

    private JuniorTeam juniorTeam;
    private SeniorTeam seniorTeam;

// Opretter ArrayLists til at holde styr på swømmeklubbens medlemmer ...
    private List<Member> members = new ArrayList<>();

    public SwimmingClub(Trainer juniorTrainer, Trainer seniorTrainer) {
        this.juniorTeam = new JuniorTeam(juniorTrainer, "Juniorhold");
        this.seniorTeam = new SeniorTeam(seniorTrainer, "Seniorhold");
    }

    // Tilføjer et medlem til svømmeklubbens liste over medlemmer
    public void addMember(Member member) {
        members.add(member);
    }


// Henter array listen med alle medlemmer i svømmeklubben
    public List<Member> getMembers() {
        return members;
    }

// Finder et bestemt medlem ud fra deres medlems ID
    public Member getMember(int memberID) {
        for (Member member : members) {
            if (memberID == member.getMemberID()) {
                return member;
            }
        }
    // Returnerer null hvis der ikke findes et medlem med det ID
        return null;
    }

    public JuniorTeam getJuniorTeam() {
        return juniorTeam;
    }

    public SeniorTeam getSeniorTeam() {
        return seniorTeam;
    }

    public boolean isEmailTaken(String email) {
        for (Member member : members) {
            if (email != null && member.getEmail() != null && member.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }

   public ArrayList<Member> membersInArrea(){
        ArrayList<Member> membersInArrea = new ArrayList<>();
       for(Member member: members){
           if (member.getMembership().getMemberPaymentDue().isBefore(LocalDate.now())){
               membersInArrea.add(member);
           }
       }
       return membersInArrea;
    }

    public Member findMemberByEmail(String email){
        for (Member member : members) {
            if (email.equalsIgnoreCase(member.getEmail())) {
                return member;
            }
        }
        return null;
    }

// Lægger alle medlemmers kontingent sammen og returnerer det samlede forventede beløb
    public int calculateRevenue(){
        int totalRevenue = 0;
        for (Member member : members){
            totalRevenue += member.getMembership().calculateMembershipFee(member.getAge());
        }
        return totalRevenue;
    }
    public void removeMember(Member member){
        members.remove(member);
    }

    // Top 5 udtages på baggrund af svømmernes bedste træningstid i disciplinen
    public List<Map.Entry<CompetitionSwimmer, TrainingResult>> getTop5ForDiscipline(Team team, SwimmingDiscipline discipline) {
        List<Map.Entry<CompetitionSwimmer, TrainingResult>> bestInDiscipline = new ArrayList<>();

        for (Member member : members) {
            if (member instanceof CompetitionSwimmer swimmer && swimmer.getTeam() == team) {
                TrainingResult bestResult = swimmer.getBestTrainingResult(discipline);
                if (bestResult != null) {
                    bestInDiscipline.add(Map.entry(swimmer, bestResult));
                }
            }
        }

        bestInDiscipline.sort(Comparator.comparingDouble(entry -> entry.getValue().getTimeInSeconds()));

        int limit = Math.min(5, bestInDiscipline.size());
        return bestInDiscipline.subList(0, limit);
    }

}