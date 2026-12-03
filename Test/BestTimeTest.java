import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class BestTimeTest {

  @Test
  public void testGetPerson(){
    // Arrange
    MemberCompetitive member = new MemberCompetitive(4321, "Niller", LocalDate.of(1998, 8, 29));
    BestTime bestTime = new BestTime(member, 30.3);
    // Act
    MemberCompetitive result = bestTime.getPerson();

    // Assert
    assertEquals("Niller",result.getName());
  }

  @Test
  public void testGetTime(){
    // Arrange
    MemberCompetitive member = new MemberCompetitive(4321,"Niller", LocalDate.of(1998, 8, 29));
    BestTime bestTime = new BestTime(member, 30.3);
    // Act
    double result = bestTime.getTime();
    // Assert
    assertEquals(30.3, result);
  }
}
