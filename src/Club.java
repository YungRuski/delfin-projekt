import java.util.ArrayList;
import java.util.List;
import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;

public class Club {
    private static final Collator DANISH = Collator.getInstance(Locale.of("dk", "DK"));
    private static final Comparator<Member> BY_NAME = Comparator.comparing(Member::getName, DANISH);
    private final List<Member> members;

    public Club() {
        this.members = new ArrayList<>();
    }


    public List<Member> getMembers() {
        return members;
    }

    public boolean addMember(Member member) {
        if (memberIdExists(member.getMemberID())) {
            return false;
        }
        members.add(member);
        return true;
    }

    //Eventuelt refactor med en metode som finder et member objekt.
    public boolean removeMember(int memberID) {
        for (Member member : members) {
            if (member.getMemberID() == memberID) {
                members.remove(member);
                return true;
            }
        }
        return false;
    }

    public boolean memberIdExists(int memberID) {
        for (Member member : members) {
            if (member.getMemberID() == memberID) {
                return true;
            }
        }
        return false;
    }

    public double calculateExpectedFee() {
        double sum = 0;
        for (var member : members) {
            sum += member.calculateFee();
        }
        return sum;
    }

    public List<MemberCompetitive> getMemberCompetitive() {
        List<MemberCompetitive> result = new ArrayList<>();
        for (var member : members) {
            if (member instanceof MemberCompetitive competitive) {
                result.add(competitive);
            }
        }
        return sortByName(result);
    }

    public List<MemberCompetitive> getJuniorTeam() {
        List<MemberCompetitive> result = new ArrayList<>();
        for (var swimmer : getMemberCompetitive()) {
            if (swimmer.isJunior()) {
                result.add(swimmer);
            }
        }
        return sortByName(result);
    }

    public List<Member> getAllJuniors() {
        List<Member> result = new ArrayList<>();
        for (Member member : members) {
            if (member.isJunior()) {
                result.add(member);
            }
        }
        return sortByName(result);
    }

    public List<MemberCompetitive> getSeniorTeam() {
        List<MemberCompetitive> result = new ArrayList<>();
        for (var swimmer : getMemberCompetitive()) {
            if (swimmer.isSenior()) {
                result.add(swimmer);
            }
        }
        return sortByName(result);
    }

    public List<Member> getAllSeniors() {
        List<Member> result = new ArrayList<>();
        for (Member member : members) {
            if (member.isSenior()) {
                result.add(member);
            }
        }
        return sortByName(result);
    }


    public MemberCompetitive findCompetitiveMember(int memberID) {
        for (MemberCompetitive competitive : getMemberCompetitive()) {
            if (competitive.getMemberID() == memberID) {
                return competitive;
            }
        }
        return null;
    }

    public Member findMember(int memberID) {
        for (Member member : getMembers()) {
            if (member.getMemberID() == memberID) {
                return member;
            }
        }
        return null;
    }

    public List<Member> getPaidMembers() {
        List<Member> result = new ArrayList<>();
        for (var member : members) {
            if (member.hasPaid()) {
                result.add(member);
            }
        }
        return sortByName(result);
    }

    public List<Member> getUnpaidMembers() {
        List<Member> result = new ArrayList<>();
        for (var member : members) {
            if (!member.hasPaid()) {
                result.add(member);
            }
        }
        return sortByName(result);
    }

    private <N extends Member> List<N> sortByName(List<N> list) {
        list.sort(BY_NAME);
        return list;
    }

    public List<Member> getMemberSortedByName() {
        return sortByName(new ArrayList<>(members));
    }
}