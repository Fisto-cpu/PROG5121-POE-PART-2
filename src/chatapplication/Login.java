package chatapplication;

import java.util.regex.Pattern;

public class Login {
    private String username;
    private String password;
    private String cellPhoneNumber;
    private String firstName;
    private String lastName;
    private boolean isRegistered;

    // Constructor
    public Login() {
        this.isRegistered = false;
    }

    // Getters and setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCellPhoneNumber() {
        return cellPhoneNumber;
    }

    public void setCellPhoneNumber(String cellPhoneNumber) {
        this.cellPhoneNumber = cellPhoneNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public boolean isRegistered() {
        return isRegistered;
    }

    public void setRegistered(boolean registered) {
        isRegistered = registered;
    }

    // ✅ Check username format
    // Username must contain "_" and be no more than 7 characters
    public boolean checkUserName() {
        return username != null && username.length() <= 7 && username.contains("_");
    }

    // ✅ Check password complexity
    public boolean checkPasswordComplexity() {
        if (password == null || password.length() < 8) {
            return false;
        }

        boolean hasUppercase = !password.equals(password.toLowerCase());
        boolean hasDigit = password.matches(".\\d.");
        boolean hasSpecialChar = password.matches(".[!@#$%^&()_+\\-\\[\\]{};:'\"|,.<>/?].*");

        return hasUppercase && hasDigit && hasSpecialChar;
    }

    // ✅ Check cell phone number format
    public boolean checkCellPhoneNumber() {
        if (cellPhoneNumber == null) {
            return false;
        }
        // Regex pattern for South African numbers: +27 followed by 9 digits
        String regex = "^\\+27\\d{9}$";
        return Pattern.matches(regex, cellPhoneNumber);
    }

    // ✅ Register user
    public String registerUser(String firstName, String lastName, String username,
                              String password, String cellPhoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;

        if (!checkUserName()) {
            this.isRegistered = false;
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than seven characters in length.";
        }

        if (!checkPasswordComplexity()) {
            this.isRegistered = false;
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }

        if (!checkCellPhoneNumber()) {
            this.isRegistered = false;
            return "Cell phone number incorrectly formatted or does not contain international code, please correct the number and try again.";
        }

        this.isRegistered = true;
        return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.\nUser registered successfully!";
    }

    // ✅ Login user
    public boolean loginUser(String username, String password) {
        if (!this.isRegistered || this.username == null || this.password == null) {
            return false;
        }
        return this.username.equals(username) && this.password.equals(password);
    }

    // ✅ Return login status message
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + firstName + " " + lastName + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}