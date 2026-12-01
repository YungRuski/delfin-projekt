import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginManagerTest {

    @Test
    public void testLoginChairman() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginChairman("formand1337", "delfin5544");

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
    public void testLoginKasserer() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginKasserer("Banan", "Banan123");

        //Assert
        assertTrue(result);
    }

    @Test
    public void testLoginKassererWithWrongPassword() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginKasserer("Banan", "forkertpassword");

        //Assert
        assertFalse(result);
    }

    @Test
    public void testLoginKassererWhenEverythingIsWrong() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginKasserer("forkertbrugernavn", "forkertpassword");

        //Assert
        assertFalse(result);
    }
}
