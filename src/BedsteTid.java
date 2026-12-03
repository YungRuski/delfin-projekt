public class BedsteTid {
    private MemberCompetitive person;
    private double time;

    public BedsteTid(MemberCompetitive person, double time) {
        this.person = person;
        this.time = time;
    }

    public MemberCompetitive getPerson() {
        return person;
    }

    public double getTime() {
        return time;
    }
}

