import model.CompetitionSwimmer;
import model.Member;
import model.MembershipStatus;
import model.SwimmingClub;
import model.SwimmingDiscipline;
import model.Trainer;
import model.TrainingResult;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

class SwimmingClubTest {

    private SwimmingClub swimmingClub;
    private Trainer juniorTrainer;
    private Trainer seniorTrainer;

    @BeforeEach
    void setUp() {
        juniorTrainer = new Trainer("junior@email.dk", "1234");
        seniorTrainer = new Trainer("senior@email.dk", "5678");

        swimmingClub = new SwimmingClub(juniorTrainer, seniorTrainer);
    }

    @Test
    void addMemberAddsMemberToList() {
        // Arrange
        Member member = new Member(
                "Peter Hansen",
                LocalDate.of(2005, 5, 15),
                "peter@email.dk",
                "1234",
                LocalDate.now(),
                LocalDate.now()
        );

        // Act
        swimmingClub.addMember(member);

        // Assert
        assertEquals(1, swimmingClub.getMembers().size());
    }

    @Test
    void getMemberReturnsCorrectMember() {
        // Arrange
        Member member1 = new Member(
                "Peter Hansen",
                LocalDate.of(2005, 5, 15),
                "peter@email.dk",
                "1234",
                LocalDate.now(),
                LocalDate.now()
        );

        Member member2 = new Member(
                "Anna Jensen",
                LocalDate.of(2000, 8, 20),
                "anna@email.dk",
                "5678",
                LocalDate.now(),
                LocalDate.now()
        );

        swimmingClub.addMember(member1);
        swimmingClub.addMember(member2);

        // Act
        Member result = swimmingClub.getMember(member2.getMemberID());

        // Assert
        assertEquals(member2, result);
    }


    @Test
    void getMemberReturnsNullWhenMemberDoesNotExist() {
        // Arrange
        Member member = new Member(
                "Peter Hansen",
                LocalDate.of(2005, 5, 15),
                "peter@email.dk",
                "1234",
                LocalDate.now(),
                LocalDate.now()
        );

        swimmingClub.addMember(member);

        // Act
        Member result = swimmingClub.getMember(999);

        // Assert
        assertNull(result);
    }


    @Test
    void calculateRevenueReturnsZeroWhenNoMembers() {
        // Act
        int result = swimmingClub.calculateRevenue();

        // Assert
        assertEquals(0, result);
    }


    @Test
    void calculateRevenueAddsFeesForDifferentAgeGroups() {
        // Arrange
        Member junior = new Member(
                "Peter Hansen",
                LocalDate.now().minusYears(15),
                "peter@email.dk",
                "1234",
                LocalDate.now(),
                LocalDate.now()
        );

        Member senior = new Member(
                "Anna Jensen",
                LocalDate.now().minusYears(25),
                "anna@email.dk",
                "5678",
                LocalDate.now(),
                LocalDate.now()
        );

        Member seniorOver60 = new Member(
                "Lars Nielsen",
                LocalDate.now().minusYears(65),
                "lars@email.dk",
                "9012",
                LocalDate.now(),
                LocalDate.now()
        );

        swimmingClub.addMember(junior);
        swimmingClub.addMember(senior);
        swimmingClub.addMember(seniorOver60);

        // Act
        int result = swimmingClub.calculateRevenue();

        // Assert
        assertEquals(3800, result);
    }


    @Test
    void calculateRevenueCountsPassiveMembersAs500() {
        // Arrange
        Member activeMember = new Member(
                "Peter Hansen",
                LocalDate.now().minusYears(25),
                "peter@email.dk",
                "1234",
                LocalDate.now(),
                LocalDate.now()
        );

        Member passiveMember = new Member(
                "Anna Jensen",
                LocalDate.now().minusYears(25),
                "anna@email.dk",
                "5678",
                LocalDate.now(),
                LocalDate.now()
        );

        passiveMember.getMembership().setMembershipStatus(
                MembershipStatus.PASSIVE
        );

        swimmingClub.addMember(activeMember);
        swimmingClub.addMember(passiveMember);

        // Act
        int result = swimmingClub.calculateRevenue();

        // Assert
        assertEquals(2100, result);
    }

    @Test
    void juniorTeamHasJuniorTrainer() {
        // Arrange og Act
        Trainer result = swimmingClub.getJuniorTeam().getTrainer();

        // Assert
        assertSame(juniorTrainer, result);
    }

    @Test
    void seniorTeamHasSeniorTrainer() {
        // Arrange og Act
        Trainer result = swimmingClub.getSeniorTeam().getTrainer();

        // Assert
        assertSame(seniorTrainer, result);
    }

    @Test
    void juniorAndSeniorTeamsHaveDifferentTrainers() {
        // Arrange og Act
        Trainer juniorResult = swimmingClub.getJuniorTeam().getTrainer();
        Trainer seniorResult = swimmingClub.getSeniorTeam().getTrainer();

        // Assert
        assertNotSame(juniorResult, seniorResult);
    }

    @Test
    void aMemberWithPaymentDueYesterdayGetsOnTheList() {
        Member member1 = new Member(
                "Peter Hansen",
                LocalDate.of(2005, 5, 15),
                "peter@email.dk",
                "1234",
                LocalDate.now(),
                LocalDate.now().minusDays(1)
        );
        swimmingClub.addMember(member1);
        assertTrue(swimmingClub.membersInArrea().contains(member1));
    }

    @Test
    void aMemberWithPaymentTodayDosentGetOnTheList() {
        Member member1 = new Member(
                "Peter Hansen",
                LocalDate.of(2005, 5, 15),
                "peter@email.dk",
                "1234",
                LocalDate.now(),
                LocalDate.now()
        );
        swimmingClub.addMember(member1);
        assertFalse(swimmingClub.membersInArrea().contains(member1));
    }

    @Test
    void aMemberThatPayedGetsRemovedFromTheList() {
        Member member1 = new Member(
                "Peter Hansen",
                LocalDate.of(2005, 5, 15),
                "peter@email.dk",
                "1234",
                LocalDate.now(),
                LocalDate.now().minusDays(1)
        );
        swimmingClub.addMember(member1);
        assertTrue(swimmingClub.membersInArrea().contains(member1));
        member1.getMembership().payMembershipFee();
        assertFalse(swimmingClub.membersInArrea().contains(member1));
    }

    @Test
    void top5Max5(){
        //svømmerer
        CompetitionSwimmer anna = new CompetitionSwimmer("Anna", LocalDate.of(2000, 1, 1), "anna@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer bo = new CompetitionSwimmer("Bo", LocalDate.of(1995, 5, 5), "bo@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer carl = new CompetitionSwimmer("Carl", LocalDate.of(1990, 9, 9), "carl@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer dorte = new CompetitionSwimmer("Dorte", LocalDate.of(1985, 3, 3), "dorte@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer erik = new CompetitionSwimmer("Erik", LocalDate.of(1998, 7, 7), "erik@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer freja = new CompetitionSwimmer("Freja", LocalDate.of(2002, 11, 11), "freja@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer junior = new CompetitionSwimmer("Junior", LocalDate.now().minusYears(12), "junior@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        //tider
        anna.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 70.0, LocalDate.now()));
        bo.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 60.0, LocalDate.now()));
        carl.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 80.0, LocalDate.now()));
        dorte.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 75.0, LocalDate.now()));
        erik.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 65.0, LocalDate.now()));
        freja.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 90.0, LocalDate.now()));
        junior.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 50.0, LocalDate.now()));
        //tests
        swimmingClub.addMember(anna);
        swimmingClub.addMember(bo);
        swimmingClub.addMember(carl);
        swimmingClub.addMember(dorte);
        swimmingClub.addMember(erik);
        swimmingClub.addMember(freja);
        swimmingClub.addMember(junior);
        assertTrue(swimmingClub.getTop5ForDiscipline(swimmingClub.getSeniorTeam(),SwimmingDiscipline.CRAWL).size()<=5);

    }

    @Test
    void top5Sorting(){
        //svømmerer
        CompetitionSwimmer anna = new CompetitionSwimmer("Anna", LocalDate.of(2000, 1, 1), "anna@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer bo = new CompetitionSwimmer("Bo", LocalDate.of(1995, 5, 5), "bo@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer carl = new CompetitionSwimmer("Carl", LocalDate.of(1990, 9, 9), "carl@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer dorte = new CompetitionSwimmer("Dorte", LocalDate.of(1985, 3, 3), "dorte@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer erik = new CompetitionSwimmer("Erik", LocalDate.of(1998, 7, 7), "erik@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer freja = new CompetitionSwimmer("Freja", LocalDate.of(2002, 11, 11), "freja@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer junior = new CompetitionSwimmer("Junior", LocalDate.now().minusYears(12), "junior@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        //tider
        anna.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 70.0, LocalDate.now()));
        bo.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 60.0, LocalDate.now()));
        carl.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 80.0, LocalDate.now()));
        dorte.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 75.0, LocalDate.now()));
        erik.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 65.0, LocalDate.now()));
        freja.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 90.0, LocalDate.now()));
        junior.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 50.0, LocalDate.now()));
        //tests
        swimmingClub.addMember(anna);
        swimmingClub.addMember(bo);
        swimmingClub.addMember(carl);
        swimmingClub.addMember(dorte);
        swimmingClub.addMember(erik);
        swimmingClub.addMember(freja);
        swimmingClub.addMember(junior);

        List<Map.Entry<CompetitionSwimmer, TrainingResult>> result = swimmingClub.getTop5ForDiscipline(
                swimmingClub.getSeniorTeam(), SwimmingDiscipline.CRAWL);

        // getKey() returnerer svømmeren.
        assertSame(bo, result.get(0).getKey());
        assertSame(erik, result.get(1).getKey());
        assertSame(anna, result.get(2).getKey());
        assertSame(dorte, result.get(3).getKey());
        assertSame(carl, result.get(4).getKey());
    }

    @Test
    void aSwimmerIsOnlyOnTheListWith1Time(){
        CompetitionSwimmer anna = new CompetitionSwimmer("Anna", LocalDate.of(2000, 1, 1), "anna@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer bo = new CompetitionSwimmer("Bo", LocalDate.of(1995, 5, 5), "bo@mail.dk", "",
                LocalDate.now(), LocalDate.now(), swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());

        anna.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 70.0, LocalDate.now().minusDays(1)));
        anna.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 60.0, LocalDate.now()));
        bo.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 65.0, LocalDate.now()));
        swimmingClub.addMember(anna);
        swimmingClub.addMember(bo);

        List<Map.Entry<CompetitionSwimmer, TrainingResult>> result = swimmingClub.getTop5ForDiscipline(
                swimmingClub.getSeniorTeam(), SwimmingDiscipline.CRAWL);

        assertEquals(2, result.size());
        assertSame(anna, result.get(0).getKey());
    }

    @Test
    void juniorsAndSeniorsDosentGetsMixed(){
        CompetitionSwimmer juniorAnna = new CompetitionSwimmer("Junior Anna", LocalDate.now().minusYears(12),
                "junior.anna@mail.dk", "", LocalDate.now(), LocalDate.now(),
                swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer juniorBo = new CompetitionSwimmer("Junior Bo", LocalDate.now().minusYears(15),
                "junior.bo@mail.dk", "", LocalDate.now(), LocalDate.now(),
                swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer seniorAnna = new CompetitionSwimmer("Senior Anna", LocalDate.now().minusYears(25),
                "senior.anna@mail.dk", "", LocalDate.now(), LocalDate.now(),
                swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());
        CompetitionSwimmer seniorBo = new CompetitionSwimmer("Senior Bo", LocalDate.now().minusYears(30),
                "senior.bo@mail.dk", "", LocalDate.now(), LocalDate.now(),
                swimmingClub.getJuniorTeam(), swimmingClub.getSeniorTeam());

        juniorAnna.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 50.0, LocalDate.now()));
        juniorBo.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 55.0, LocalDate.now()));
        seniorAnna.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 60.0, LocalDate.now()));
        seniorBo.registerTrainingResult(new TrainingResult(SwimmingDiscipline.CRAWL, 65.0, LocalDate.now()));

        swimmingClub.addMember(juniorAnna);
        swimmingClub.addMember(juniorBo);
        swimmingClub.addMember(seniorAnna);
        swimmingClub.addMember(seniorBo);

        List<Map.Entry<CompetitionSwimmer, TrainingResult>> juniorResults = swimmingClub.getTop5ForDiscipline(
                swimmingClub.getJuniorTeam(), SwimmingDiscipline.CRAWL);
        List<Map.Entry<CompetitionSwimmer, TrainingResult>> seniorResults = swimmingClub.getTop5ForDiscipline(
                swimmingClub.getSeniorTeam(), SwimmingDiscipline.CRAWL);

        assertFalse(juniorResults.stream().anyMatch(entry -> entry.getKey() == seniorAnna));
        assertFalse(juniorResults.stream().anyMatch(entry -> entry.getKey() == seniorBo));

        assertFalse(seniorResults.stream().anyMatch(entry -> entry.getKey() == juniorAnna));
        assertFalse(seniorResults.stream().anyMatch(entry -> entry.getKey() == juniorBo));
    }
}
