import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class TrainingResultTop5Test {

    @Test
    public void testGetTimesWithNoResultInDiscipline() {
        //Arrange
        MemberCompetitive member = new MemberCompetitive(1, "Tom", LocalDate.of(1999, 9, 17));
        TrainingResult trainingResult = new TrainingResult(SwimDisciplin.BACKSTROKE, 32.4, LocalDate.now());
        member.addTrainingResult(trainingResult);
        TrainingResultTop5 top5 = new TrainingResultTop5();

        //Act
        ArrayList<Double> times = top5.getTimes(member, SwimDisciplin.CRAWL);

        //Assert
        assertTrue(times.isEmpty());
    }

    @Test
    public void testGetTimeForSpecificDiscipline() {
        //Arrange
        MemberCompetitive member = new MemberCompetitive(1, "Tom", LocalDate.of(1999, 9, 17));
        TrainingResult result1 = new TrainingResult(SwimDisciplin.CRAWL, 32.5, LocalDate.now());
        TrainingResult result2 = new TrainingResult(SwimDisciplin.BACKSTROKE, 34.2, LocalDate.now());
        TrainingResult result3 = new TrainingResult(SwimDisciplin.BREASTSTROKE, 27.2, LocalDate.now());

        member.addTrainingResult(result1);
        member.addTrainingResult(result2);
        member.addTrainingResult(result3);

        TrainingResultTop5 top5 = new TrainingResultTop5();

        //Act
        ArrayList<Double> times = top5.getTimes(member, SwimDisciplin.CRAWL);

        //Assert
        assertEquals(1, times.size());
        assertTrue(times.contains(32.5));
        assertFalse(times.contains(34.2));
        assertFalse(times.contains(27.2));
    }

    @Test
    public void testGetTop5() {
        //Arrange
        TrainingResultTop5 top5 = new TrainingResultTop5();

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
    public void testGetTimesWithNoTrainingResults() {
        //Arrange
        MemberCompetitive member = new MemberCompetitive(1, "Tom", LocalDate.of(1999, 9, 17));
        TrainingResultTop5 top5 = new TrainingResultTop5();

        //Act
        ArrayList<Double> times = top5.getTimes(member, SwimDisciplin.CRAWL);

        //Assert
        assertTrue(times.isEmpty());
    }
}
