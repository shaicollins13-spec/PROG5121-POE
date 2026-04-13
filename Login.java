

public class Login {

    private String registeredUsername;
    private String registeredPassword;
    private String firstName;
    private String lastName;

    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity(String password) {
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        if (password.length() < 8) {
            return false;
        }

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasCapital = true;
            } else if (Character.isDigit(c)) {
                hasNumber = true;
            } else if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }

        return hasCapital && hasNumber && hasSpecial;
    }

    // Regex source: https://regexr.com/
    public boolean checkCellPhoneNumber(String phone) {
        return phone.matches("^\\+27\\d{9}$");
    }

    public String registerUser(String username, String password, String phone, String name, String surname) {

        if (!checkUserName(username)) {
            return "Username is not correctly formatted, please ensure it contains an underscore and is no more than 5 characters long.";
        }

        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted, please ensure it has at least 8 characters, a capital letter, a number and a special character.";
        }

        if (!checkCellPhoneNumber(phone)) {
            return "Cell phone number is incorrectly formatted.";
        }

        registeredUsername = username;
        registeredPassword = password;
        firstName = name;
        lastName = surname;

        return "User registered successfully.";
    }

    public boolean loginUser(String username, String password) {
        return username.equals(registeredUsername) && password.equals(registeredPassword);
    }

    public String returnLoginStatus(String username, String password) {

        if (loginUser(username, password)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}