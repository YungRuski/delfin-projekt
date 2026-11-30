import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LoginManagerTest {
    @Test
    public void testLoginChairman() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginChairman("formand1337", "delfin5544");

        //Assertion
        assertTrue(result);
    }
    @Test
    public void testLoginChairmanWrongPassword() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginChairman("formand1337", "forkertpassword");

        //Assertion
        assertFalse(result);
    }
    @Test
    public void testLoginTrainer() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginTrainer("sergeanthartman", "privatejoker");

        //Assertion
        assertTrue(result);
    }
    @Test
    public void testLoginTrainerWithWrongPassword() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginTrainer("sergeanthartman", "forkertpassword");

        //Assertion
        assertFalse(result);
    }
    @Test
    public void testLoginKasserer() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginKasserer("Banan", "Banan123");

        //Assertion
        assertTrue(result);
    }
    @Test
    public void testLoginKassererWithWrongPassword() {
        //Arrange
        LoginManager loginManager = new LoginManager();

        //Act
        boolean result = loginManager.loginKasserer("Banan", "forkertpassword");

        //Assertion
        assertFalse(result);
    }
}
