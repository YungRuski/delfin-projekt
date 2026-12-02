import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginManagerTest {

    @Test
    public void testLoginChairman() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginChairman("formand", "formand123");

        //Assert
        assertTrue(result);
    }

    @Test
    public void testLoginChairmanWrongPassword() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginChairman("formand1337", "forkertpassword");

        //Assert
        assertFalse(result);
    }

    @Test
    public void testLoginChairmanWhenEverythingIsWrong() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginChairman("forkertbrugernavn", "forkertpassword");

        //Assert
        assertFalse(result);
    }

    @Test
    public void testLoginTrainer() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginTrainer("toast", "toast123");

        //Assert
        assertTrue(result);
    }

    @Test
    public void testLoginTrainerWithWrongPassword() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginTrainer("sergeanthartman", "forkertpassword");

        //Assert
        assertFalse(result);
    }

    @Test
    public void testLoginTrainerWhenEverythingIsWrong() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginTrainer("forkertbrugernavn", "forkertpassword");

        //Assert
        assertFalse(result);
    }

    @Test
    public void testLoginTeller() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginTeller("banan", "banan123");

        //Assert
        assertTrue(result);
    }

    @Test
    public void testLoginTellerWithWrongPassword() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginTeller("Banan", "forkertpassword");

        //Assert
        assertFalse(result);
    }

    @Test
    public void testLoginTellerWhenEverythingIsWrong() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginTeller("forkertbrugernavn", "forkertpassword");

        //Assert
        assertFalse(result);
    }

    @Test
    public void testLoginManagement(){
        // Arrange
        LoginManager loginManager = new LoginManager();
        // Act
        boolean result = loginManager.loginManagement("spa", "spa123");
        // Assert
        assertTrue(result);
    }

    @Test
    public void testLoginManagementWithWrongPassword(){
        // Arrange
        LoginManager loginManager = new LoginManager();
        // Act
        boolean result = loginManager.loginManagement("spa", "forkertPassword");
        // Assert
        assertFalse(result);
    }

    @Test
    public void testLoginManagementWithEverythingThingWrong(){
        // Arrange
        LoginManager loginManager = new LoginManager();
        // Act
        boolean result = loginManager.loginManagement("forkertBrugernavn", "forkertPassword");
        // Assert
        assertFalse(result);
    }
}
