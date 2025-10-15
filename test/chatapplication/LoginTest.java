package chatapplication;

import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTest {


    @Test
    public void testCheckUserNameCorrect() {
        Login login = new Login();
        login.setUsername("kyl_1");
        assertTrue(login.checkUserName());
    }

    @Test
    public void testCheckUserNameIncorrect() {
        Login login = new Login();
        login.setUsername("kyle!!!!!!!");
        assertFalse(login.checkUserName());
    }

    @Test
    public void testCheckPasswordComplexityCorrect() {
        Login login = new Login();
        login.setPassword("Ch&&sec@ke99!");
        assertTrue(login.checkPasswordComplexity());
    }

    @Test
    public void testCheckPasswordComplexityIncorrect() {
        Login login = new Login();
        login.setPassword("password");
        assertFalse(login.checkPasswordComplexity());
    }

    @Test
    public void testCheckCellPhoneNumberCorrect() {
        Login login = new Login();
        login.setCellPhoneNumber("+27838968976");
        assertTrue(login.checkCellPhoneNumber());
    }

    @Test
    public void testCheckCellPhoneNumberIncorrect() {
        Login login = new Login();
        login.setCellPhoneNumber("08966553");
        assertFalse(login.checkCellPhoneNumber());
    }

    @Test
    public void testLoginSuccessful() {
        Login login = new Login();
        //<editor-fold defaultstate="collapsed" desc="comment">
        assertTrue("Registration should be successful", login.isRegistered());
        boolean loginResult = login.loginUser("usr_1", "Pass123!");
        assertTrue("Login should be successful with correct credentials", loginResult);
    }

    @Test
    public void testLoginFailedWrongUsername() {
        Login login = new Login();
        login.registerUser("John", "Doe", "usr_1", "Pass123!", "+27831234567");
        boolean result = login.loginUser("wronguser", "Pass123!");
        assertFalse("Login should fail with wrong username", result);
    }

    @Test
    public void testLoginFailedWrongPassword() {
        Login login = new Login();
        login.registerUser("John", "Doe", "usr_1", "Pass123!", "+27831234567");
        boolean result = login.loginUser("usr_1", "wrongpass");
        assertFalse("Login should fail with wrong password", result);
    }

    @Test
    public void testLoginFailedNotRegistered() {
        Login login = new Login();
        boolean result = login.loginUser("usr_1", "Pass123!");
        assertFalse("Login should fail if user is not registered", result);
    }

    @Test
    public void testReturnLoginStatusSuccessful() {
        Login login = new Login();
        login.registerUser("John", "Doe", "usr_1", "Pass123!", "+27831234567");
        String result = login.returnLoginStatus("usr_1", "Pass123!");
        assertEquals("Welcome John Doe, it is great to see you again.", result);
    }

    @Test
    public void testReturnLoginStatusFailed() {
        Login login = new Login();
        login.registerUser("John", "Doe", "usr_1", "Pass123!", "+27831234567");
        String result = login.returnLoginStatus("wronguser", "wrongpass");
        assertEquals("Username or password incorrect, please try again.", result);
    }

    @Test
    public void testRegistrationSuccess() {
        Login login = new Login();
        String result = login.registerUser("Jane", "Smith", "jan_1", "Pass123!", "+27831234567");
        assertTrue("Registration should return success message", result.contains("User registered successfully!"));
        assertTrue("User should be registered", login.isRegistered());
    }

    @Test
    public void testRegistrationFailedBadUsername() {
        Login login = new Login();
        String result = login.registerUser("Jane", "Smith", "janetoolong", "Pass123!", "+27831234567");
        assertTrue("Registration should fail with bad username", result.contains("Username is not correctly formatted"));
        assertFalse("User should not be registered", login.isRegistered());
    }

    @Test
    public void testRegistrationFailedBadPassword() {
        Login login = new Login();
        String result = login.registerUser("Jane", "Smith", "jan_1", "weak", "+27831234567");
        assertTrue("Registration should fail with bad password", result.contains("Password is not correctly formatted"));
        assertFalse("User should not be registered", login.isRegistered());
    }

    @Test
    public void testRegistrationFailedBadPhone() {
        Login login = new Login();
        String result = login.registerUser("Jane", "Smith", "jan_1", "Pass123!", "123456");
        assertTrue("Registration should fail with bad phone number", result.contains("Cell phone number incorrectly formatted"));
        assertFalse("User should not be registered", login.isRegistered());
    }
}