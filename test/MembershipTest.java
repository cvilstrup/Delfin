import model.Membership;
import model.MembershipStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class MembershipTest {
    Membership membership;

    @BeforeEach
    void setUp() {
        membership = new Membership(
                LocalDate.now().plusYears(1),
                LocalDate.now().plusMonths(1)
        );
    }

    @Test
    void testNewMembershipIsActive() {
        assertEquals(MembershipStatus.ACTIVE, membership.getMembershipStatus());
    }

    @Test
    void testEdgeCasesForPaymentAmount() {
        assertEquals(1000, membership.calculateMembershipFee(17));
        assertEquals(1600, membership.calculateMembershipFee(18));
        assertEquals(1600, membership.calculateMembershipFee(59));
        assertEquals(1200, membership.calculateMembershipFee(60));
    }

    @Test
    void testPassiveMemberPaymentAmount() {
        membership.setMembershipStatus(MembershipStatus.PASSIVE);
        assertEquals(500, membership.calculateMembershipFee(30));
    }

    @Test
    void testWhenMembershipBecomesActiveAfterBeingPassivePaymentFeeChanges() {
        membership.setMembershipStatus(MembershipStatus.PASSIVE);
        assertEquals(500, membership.calculateMembershipFee(30));

        membership.setMembershipStatus(MembershipStatus.ACTIVE);
        assertEquals(1600, membership.calculateMembershipFee(30));
    }

    @Test
    void payingMovesNextPayment1YearAhead() {
        LocalDate before = membership.getMemberPaymentDue();
        membership.payMembershipFee();
        assertEquals(before.plusYears(1), membership.getMemberPaymentDue());
    }
}