package datasource;

import model.CompetitionSwimmer;
import model.Member;
import model.MembershipStatus;
import model.CompetitionResult;
import model.TrainingResult;
import model.SwimmingClub;
import model.SwimmingDiscipline;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class FileHandler {
    private final String membersFile;
    private final String trainingResultsFile;
    private final String competitionResultsFile;
    private static final String SEPARATOR = ";";

    // Bruger de rigtige datafiler i projektmappen
    public FileHandler() {
        this("members.csv", "trainingresults.csv", "competitionresults.csv");
    }

    // Bruges af tests, så de kan gemme i midlertidige filer
    public FileHandler(String membersFile, String trainingResultsFile, String competitionResultsFile) {
        this.membersFile = membersFile;
        this.trainingResultsFile = trainingResultsFile;
        this.competitionResultsFile = competitionResultsFile;
    }


    // Gemmer medlemmer, træningstider og stævneresultater i hver sin fil
    public void saveAll(SwimmingClub swimmingClub) throws IOException {
        saveMembers(swimmingClub.getMembers());
        saveTrainingResults(swimmingClub.getMembers());
        saveCompetitionResults(swimmingClub.getMembers());
    }

    // Indlæser medlemmer først, fordi resultaterne skal kobles på de svømmere der allerede findes
    public void loadAll(SwimmingClub swimmingClub) throws IOException {
        loadMembers(swimmingClub);
        loadTrainingResults(swimmingClub);
        loadCompetitionResults(swimmingClub);
    }

    // Format: TYPE;ID;navn;fødselsdag;email;kodeord;status;fornyelsesdato;betalingsfrist;discipliner
    private void saveMembers(List<Member> members) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(membersFile))) {
            for (Member member : members) {
                String type = "MEMBER";
                String disciplines = "";

                if (member instanceof CompetitionSwimmer swimmer) {
                    type = "COMPETITION_SWIMMER";
                    disciplines = disciplinesToText(swimmer);
                }

                writer.write(String.join(SEPARATOR,
                        type,
                        String.valueOf(member.getMemberID()),
                        member.getName(),
                        member.getBirthday().toString(),
                        member.getEmail(),
                        member.getPassword(),
                        member.getMembership().getMembershipStatus().name(),
                        member.getMembership().getRenewalDate().toString(),
                        member.getMembership().getMemberPaymentDue().toString(),
                        disciplines));
                writer.newLine();
            }
        }
    }

    // Format: medlems-ID;disciplin;tid i sekunder;dato
    private void saveTrainingResults(List<Member> members) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(trainingResultsFile))) {
            for (Member member : members) {
                if (member instanceof CompetitionSwimmer swimmer) {
                    for (TrainingResult result : swimmer.getBestTrainingResults()) {
                        writer.write(String.join(SEPARATOR,
                                String.valueOf(swimmer.getMemberID()),
                                result.getDiscipline().name(),
                                String.valueOf(result.getTimeInSeconds()),
                                result.getDate().toString()));
                        writer.newLine();
                    }
                }
            }
        }
    }

    // Format: medlems-ID;disciplin;tid i sekunder;dato;stævne;placering
    private void saveCompetitionResults(List<Member> members) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(competitionResultsFile))) {
            for (Member member : members) {
                if (member instanceof CompetitionSwimmer swimmer) {
                    for (CompetitionResult result : swimmer.getCompetitionResults()) {
                        // Et ";" i stævnets navn ville ødelægge kolonnerne, så det byttes ud med ","
                        String competitionName = result.getCompetitionName().replace(SEPARATOR, ",");
                        writer.write(String.join(SEPARATOR,
                                String.valueOf(swimmer.getMemberID()),
                                result.getDiscipline().name(),
                                String.valueOf(result.getTimeInSeconds()),
                                result.getDate().toString(),
                                competitionName,
                                String.valueOf(result.getPlacement())));
                        writer.newLine();
                    }
                }
            }
        }
    }

    private void loadMembers(SwimmingClub swimmingClub) throws IOException {
        if (!new File(membersFile).exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(membersFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Springer tomme linjer over og fortsætter med næste linje i filen
                if (line.isBlank()) {
                    continue;
                }
                try {
                    swimmingClub.addMember(memberFromLine(line, swimmingClub));
                } catch (RuntimeException e) {
                    // Springer ugyldige linjer over, så resten af filen stadig indlæses
                }
            }
        }
    }

    private Member memberFromLine(String line, SwimmingClub swimmingClub) {
        // -1 gør at en tom disciplin-kolonne til sidst stadig kommer med
        String[] parts = line.split(SEPARATOR, -1);

        String type = parts[0];
        int memberID = Integer.parseInt(parts[1]);
        String name = parts[2];
        LocalDate birthday = LocalDate.parse(parts[3]);
        String email = parts[4];
        String password = parts[5];
        MembershipStatus status = MembershipStatus.valueOf(parts[6]);
        LocalDate renewalDate = LocalDate.parse(parts[7]);
        LocalDate memberPaymentDue = LocalDate.parse(parts[8]);

        Member member;
        if (type.equals("COMPETITION_SWIMMER")) {
            CompetitionSwimmer swimmer = new CompetitionSwimmer(name, birthday, email, password, renewalDate,
                    memberPaymentDue, swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
            addDisciplinesFromText(swimmer, parts[9]);
            member = swimmer;
        } else {
            member = new Member(name, birthday, email, password, renewalDate, memberPaymentDue);
        }

        // Konstruktøren giver altid et nyt ID og status ACTIVE, så de gemte værdier sættes bagefter
        member.setMemberID(memberID);
        member.getMembership().setMembershipStatus(status);
        return member;
    }

    private void loadTrainingResults(SwimmingClub swimmingClub) throws IOException {
        if (!new File(trainingResultsFile).exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(trainingResultsFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Springer tomme linjer over og fortsætter med næste linje i filen
                if (line.isBlank()) {
                    continue;
                }
                try {
                    String[] parts = line.split(SEPARATOR);
                    int memberID = Integer.parseInt(parts[0]);
                    SwimmingDiscipline discipline = SwimmingDiscipline.valueOf(parts[1]);
                    double time = Double.parseDouble(parts[2]);
                    LocalDate date = LocalDate.parse(parts[3]);

                    // registerTrainingResult beholder kun den bedste tid, hvis filen har flere i samme disciplin
                    if (swimmingClub.getMember(memberID) instanceof CompetitionSwimmer swimmer) {
                        swimmer.registerTrainingResult(new TrainingResult(discipline, time, date));
                    }
                } catch (RuntimeException e) {
                    // Springer ugyldige linjer over, så resten af filen stadig indlæses
                }
            }
        }
    }

    private void loadCompetitionResults(SwimmingClub swimmingClub) throws IOException {
        if (!new File(competitionResultsFile).exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(competitionResultsFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Springer tomme linjer over og fortsætter med næste linje i filen
                if (line.isBlank()) {
                    continue;
                }
                try {
                    // -1 gør at et tomt stævnenavn stadig kommer med som kolonne
                    String[] parts = line.split(SEPARATOR, -1);
                    int memberID = Integer.parseInt(parts[0]);
                    SwimmingDiscipline discipline = SwimmingDiscipline.valueOf(parts[1]);
                    double time = Double.parseDouble(parts[2]);
                    LocalDate date = LocalDate.parse(parts[3]);
                    String competitionName = parts[4];
                    int placement = Integer.parseInt(parts[5]);

                    if (swimmingClub.getMember(memberID) instanceof CompetitionSwimmer swimmer) {
                        swimmer.addCompetitionResult(new CompetitionResult(competitionName, discipline, placement, time, date));
                    }
                } catch (RuntimeException e) {
                    // Springer ugyldige linjer over, så resten af filen stadig indlæses
                }
            }
        }
    }

    // Bruger name() i stedet for toString(), fordi toString() giver det danske navn som valueOf() ikke kan læse
    private String disciplinesToText(CompetitionSwimmer swimmer) {
        // Starter med en tom tekst, som disciplinerne bygges ind i én ad gangen
        StringBuilder text = new StringBuilder();
        for (SwimmingDiscipline discipline : swimmer.getDisciplines()) {

            // Sætter kun komma, hvis der allerede står en disciplin, så teksten ikke starter med ","
            if (!text.isEmpty()) {
                text.append(",");
            }

            // Tilføjer disciplinens enum-navn, f.eks. "CRAWL"
            text.append(discipline.name());
        }

        // Laver StringBuilder om til en almindelig String, f.eks. "CRAWL,BUTTERFLY"
        return text.toString();
    }

    private void addDisciplinesFromText(CompetitionSwimmer swimmer, String text) {
        if (text.isBlank()) {
            return;
        }
        for (String disciplineName : text.split(",")) {
            swimmer.addDiscipline(SwimmingDiscipline.valueOf(disciplineName));
        }
    }
}
