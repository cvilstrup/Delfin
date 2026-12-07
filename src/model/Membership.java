package model;

import java.time.LocalDate;

public class Membership {
    private MembershipStatus membershipStatus;
    private LocalDate renewalDate;
    private LocalDate memberPaymentDue;

    public Membership(LocalDate renewalDate, LocalDate memberPaymentDue) {
        this.renewalDate = renewalDate;
        this.memberPaymentDue = memberPaymentDue;
        this.membershipStatus = MembershipStatus.ACTIVE;
    }

    public int calculateMembershipFee(int age) {
        int passiveMembershipFee = 500;
        int over18MembershipFee = 1600;
        int under18MembershipFee = 1000;
        int seniorMembershipFee = 1200;

        if (membershipStatus == MembershipStatus.PASSIVE) {
            return passiveMembershipFee;
        }

        if (age < 18) {
            return under18MembershipFee;
        }

        if (age >= 60) {
            return seniorMembershipFee;
        }

        return over18MembershipFee;
    }

    public MembershipStatus getMembershipStatus() {
        return membershipStatus;
    }

    public void setMembershipStatus(MembershipStatus membershipStatus) {
        this.membershipStatus = membershipStatus;
    }

    public LocalDate getRenewalDate() {
        return renewalDate;
    }

    public LocalDate getMemberPaymentDue() {
        return memberPaymentDue;
    }

    public void payMembershipFee() {
        memberPaymentDue = memberPaymentDue.plusYears(1);
    }
}