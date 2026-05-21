package login;

// Handles user authentication and login verification

/**
 * Handles user login authentication with appropriate decision structure
 */
public class LoginAuthenticator {
    
    private String storedUsername;
    private String storedPassword;
    
    public LoginAuthenticator(String username, String password) {
        this.storedUsername = username;
        this.storedPassword = password;
    }
    
        /**
     * Authenticates user login attempt with decision structure.
     * Matches the exact IIE string requirements for login status checking.
     * 
     * @param enteredUsername username entered by user
     * @param enteredPassword password entered by user
     * @return official verification status message
     */
    public String authenticate(String enteredUsername, String enteredPassword) {
        
        // Decision Structure: Check for empty inputs or non-matching credentials
        if (enteredUsername == null || enteredPassword == null || 
            !enteredUsername.equals(storedUsername) || !enteredPassword.equals(storedPassword)) {
            
            return "Username or password incorrect, please check your credentials and try again.";
        }
        
        // Success confirmation message matching official specifications
        return "A successful login Status";
    }

    
        public boolean isValidLogin(String username, String password) {
        String result = authenticate(username, password);
        return result.equals("A successful login Status");
    }
}