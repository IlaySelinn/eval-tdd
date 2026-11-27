package password;

import java.util.ArrayList;
import java.util.List;
import

public class PasswordValidator {

    private static final String SPECIAL_CHARS = "*#@$%&";


    public List<PasswordError> validate(String password) {
        String text = (password == null) ? "" : password;
        List<PasswordError> errors = new ArrayList<>();

        if (text.length() < 8) {
            errors.add(PasswordError.TOO_SHORT);
            return errors ;
        }
        if (!hasUppercase(text)) {
            errors.add(PasswordError.NO_UPPERCASE);
            return errors;
        }
        if (!hasLowercase(text)) {
            errors.add(PasswordError.NO_LOWERCASE);
            return errors;
        }
        if (!hasDigit(text)) {
            errors.add(PasswordError.NO_DIGIT);
            return errors;
        }
        if (!hasSpecialChar(text)) {
            errors.add(PasswordError.NO_SPECIAL_CHAR);
            return errors;
        }
    }

    public boolean isValid(String password) {
        return validate(password).isEmpty();
    }

    private boolean hasUppercase(String text) {
        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                return true;
            }
        }
        return false;
    }

    private boolean hasLowercase(String text) {
        for (char c : text.toCharArray()) {
            if (Character.isLowerCase(c)) {
                return true;
            }
        }
        return false;
    }

    private boolean hasDigit(String text)
    {
        for (char c : text.toCharArray()) {
            if (Character.isDigit(c)) {
                return true;
            }
        }
        return false;
    }

    private boolean hasSpecialChar(String text)
    {
        for (char c : text.toCharArray()) {
            if (SPECIAL_CHARS.indexOf(c) != -1) {
                return true;
            }
        }
        return false;
    }
}
