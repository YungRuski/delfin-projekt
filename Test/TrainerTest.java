import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class TrainerTest {

  @Test
  public void TestTrainer(){
    // Arrange
    final Trainer trainer = new Trainer("Dingdong");
    // Act
    String name = trainer.getName();
    // Assert
    assertEquals("Dingdong", name);
  }
}
