import login.LoginAuthenticator;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Robust Unit tests for Login Authenticator.
 * Tests strict IIE string outputs and handles critical edge cases.
 */
public class LoginAuthenticatorTest {
    
    private LoginAuthenticator authenticator;
    private final String expectedSuccess = "A successful login Status";
    private final String expectedFailure = "Username or password incorrect, please check your credentials and try again.";
    
    @Before
    public void setUp() {
        // Setting up standard valid test credentials
        authenticator = new LoginAuthenticator("user1", "Pass123!");
    }
    
    @Test
    public void testSuccessfulLoginOutput() {
        String result = authenticator.authenticate("user1", "Pass123!");
        assertEquals("Should match strict IIE success string exactly", 
                     expectedSuccess, result);
    }
    
    @Test
    public void testInvalidUsernameOutput() {
        String result = authenticator.authenticate("wrong_u", "Pass123!");
        assertEquals("Should match strict IIE failure string exactly", 
                     expectedFailure, result);
    }
    
    @Test
    public void testInvalidPasswordOutput() {
        String result = authenticator.authenticate("user1", "WrongPass1!");
        assertEquals("Should match strict IIE failure string exactly", 
                     expectedFailure, result);
    }
    
    @Test
    public void testEmptyAndNullUsernameEdgeCases() {
        assertEquals(expectedFailure, authenticator.authenticate("", "Pass123!"));
        assertEquals(expectedFailure, authenticator.authenticate(null, "Pass123!"));
    }
    
    @Test
    public void testEmptyAndNullPasswordEdgeCases() {
        assertEquals(expectedFailure, authenticator.authenticate("user1", ""));
        assertEquals(expectedFailure, authenticator.authenticate("user1", null));
    }
    
    @Test
    public void testCaseSensitivityEdgeCases() {
        // Passwords and usernames are case-sensitive in secure applications
        assertEquals(expectedFailure, authenticator.authenticate("USER1", "Pass123!"));
        assertEquals(expectedFailure, authenticator.authenticate("user1", "pass123!"));
    }
    
    @Test
    public void testIsValidLoginBooleanOutputs() {
        assertTrue("Valid credentials must return true", 
                   authenticator.isValidLogin("user1", "Pass123!"));
        assertFalse("Invalid credentials must return false", 
                    authenticator.isValidLogin("user1", "WrongPass"));
    }
}
