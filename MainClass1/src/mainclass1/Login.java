/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mainclass1;

/**
 *
 * @author RC_Student_lab
 */
public class Login {
    

 private String username;
    private String password;
    private String cellPhone;

    // Store user details
    public void setUserDetails(String username, String password, String cellPhone) {
        this.username = username;
        this.password = password;
        this.cellPhone = cellPhone;
    }

    // Username check
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    // Password complexity check
    public boolean checkPasswordComplexity() {
        boolean length = password.length() >= 8;
        boolean capital = password.matches(".[A-Z].");
        boolean number = password.matches(".[0-9].");
        boolean special = password.matches(".[!@#$%^&(),.?\":{}|<>].*");

        return length && capital && number && special;
    }

    // Cellphone regex: must start with + and be no more than 10 digits after country code
    public boolean checkCellPhoneNumber() {
        return cellPhone.matches("^\\+\\d{7,12}$");
    }

    // Registration message
    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber()) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.\nUser registered successfully!";
    }

    // Login check
    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }

    // Login status message
    public String returnLoginStatus(boolean success) {
        if (success) {
            return "Welcome " + username + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

}
