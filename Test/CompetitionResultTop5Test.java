import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class CompetitionResultTop5Test {

    @Test
    public void testGetTimesWithNoResultsInDiscipline() {
        //Arrange
        MemberCompetitive member = new MemberCompetitive(1, "Tom", LocalDate.of(1999, 9, 17));
        CompetitionResult result = new CompetitionResult(SwimDisciplin.BUTTERFLY, "DM", 1, 31.2, LocalDate.now());
        member.addCompetitionResult(result);
        CompetitionResultTop5 top5 = new CompetitionResultTop5();

        //Act
        ArrayList<Double> times = top5.getTimes(member, SwimDisciplin.CRAWL);

        //Assert
        assertTrue(times.isEmpty());
    }

    @Test
    public void testGetTimeForSpecificDiscipline() {
        //Arrange
        MemberCompetitive member = new MemberCompetitive(1, "Tom", LocalDate.of(1999, 9, 17));
        CompetitionResult result1 = new CompetitionResult(SwimDisciplin.CRAWL, "DM", 1, 31.2, LocalDate.now());
        CompetitionResult result2 = new CompetitionResult(SwimDisciplin.BUTTERFLY, "DM", 2, 28.3, LocalDate.now());
        CompetitionResult result3 = new CompetitionResult(SwimDisciplin.BACKSTROKE, "Klubmesterskab", 3, 29.6, LocalDate.now());

        member.addCompetitionResult(result1);
        member.addCompetitionResult(result2);
        member.addCompetitionResult(result3);

        CompetitionResultTop5 top5 = new CompetitionResultTop5();

        //Act
        ArrayList<Double> times = top5.getTimes(member, SwimDisciplin.CRAWL);

        //Assert
        assertEquals(1, times.size());
        assertTrue(times.contains(31.2));
        assertFalse(times.contains(28.3));
        assertFalse(times.contains(29.6));
    }

    @Test
    public void testGetTop5() {
        //Arrange
        CompetitionResultTop5 top5 = new CompetitionResultTop5();

        ArrayList<Double> allTimes = new ArrayList<>();
        allTimes.add(30.5);
        allTimes.add(29.3);
        allTimes.add(28.4);//4
        allTimes.add(29.1);//5
        allTimes.add(26.4);//2
        allTimes.add(27.6);//3
        allTimes.add(24.7);//1

        //Act
        ArrayList<Double> result = top5.getTop5(allTimes);

        //Assert
        assertEquals(5, result.size());
        assertEquals(24.7, result.get(0));
        assertEquals(26.4, result.get(1));
        assertEquals(27.6, result.get(2));
        assertEquals(28.4, result.get(3));
        assertEquals(29.1, result.get(4));
    }

    @Test
    public void testGetTimesWithNoCompetitionResults() {
        //Arrange
        MemberCompetitive member = new MemberCompetitive(1, "Tom", LocalDate.of(1999, 9, 17));
        CompetitionResultTop5 top5 = new CompetitionResultTop5();

        //Act
        ArrayList<Double> times = top5.getTimes(member, SwimDisciplin.CRAWL);

        //Assert
        assertTrue(times.isEmpty());
    }
}
