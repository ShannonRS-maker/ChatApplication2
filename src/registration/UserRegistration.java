package registration;

// Stores and manages user registration data

//Intial setup
//Adding validation logic
//User registration storage
/**
 * Handles user registration storage and retrieval
 */
public class UserRegistration {
    
    private String username;
    private String password;
    private String phoneNumber;
    private RegistrationValidator validator;
    
    public UserRegistration() {
        this.validator = new RegistrationValidator();
    }
    
       /**
     * Registers a new user with strict specification validation.
     * Matches the exact IIE string requirements for success or failure messages.
     * 
     * @return Specification message if invalid, or success message if successful
     */
    public String registerUser(String username, String password, String phone) {
        // Validate username against strict specifications
        if (!validator.validateUsername(username)) {
            return "Username is not correctly formatted, please ensure that the username contains an underscore and is no more than 5 characters in length.";
        }
        
        // Validate password complexity rules
        if (!validator.validatePassword(password)) {
            return "Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number and a special character.";
        }
        
        // Validate phone number format rules
        if (!validator.validatePhoneRegex(phone)) {
            return "Phone number is not correctly formatted, please ensure that the phone number matches the required format.";
        }
        
        // Store user data upon successful validation
        this.username = username;
        this.password = password;
        this.phoneNumber = phone;
        
        return "The user has been registered successfully."; 
    }

    
    public String getUsername() {
        return username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
}