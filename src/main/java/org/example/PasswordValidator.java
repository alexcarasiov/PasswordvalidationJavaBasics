package org.example;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public final class PasswordValidator {

    public static final int MIN_LENGTH = 8;
    public static StringBuilder errorMessages = new StringBuilder();

    public static boolean isValid(String password) {
        errorMessages.setLength(0);

        if (password == null || password.isBlank()) {
            errorMessages.append("Fehler: Ungültiges Passwort\n");
            return false;
        }
        errorMessages.setLength(0);
        boolean hasMinLength = hasMinLength(password, 8);
        boolean containsDigit = containsDigit(password);
        boolean containsUpperAndLower = containsUpperAndLower(password);
        boolean isCommonPassword = isCommonPassword(password);
        if (hasMinLength && containsDigit && containsUpperAndLower && !isCommonPassword) {
            errorMessages.append("Erfolg: Das Passwort ist gültig. \n");
            return true;
        }

        return false;
    }

    public static boolean hasMinLength(String password, int min) {
        if (password != null && password.length() >= min) {
            return true;
        }
        errorMessages.append("Fehler: Das Passwort muss mindestens "+min+" Zeichen lang sein\n");
        return false;
    }

    public static boolean containsDigit(String password) {
        if (password != null && !password.isBlank()) {
            for (char digit : password.toCharArray()){
                if (Character.isDigit(digit)) {
                    return true;
                }
            }
        }
        errorMessages.append("Fehler: Das Passwort muss mindestens eine Ziffer enthalten\n");
        return false;
    }

    public static boolean containsUpperAndLower(String password){
        if (password != null && password.length() >= 2) {
            boolean isUpper = false;
            boolean isLower = false;
            for (int i = 0; i < password.length(); i++) {
                char letter = password.charAt(i);
                if (Character.isUpperCase(letter)) {
                    isUpper = true;
                } else if (Character.isLowerCase(letter)) {
                    isLower = true;
                }
                if (isUpper && isLower) {
                    return true;
                }
            }
        }
        errorMessages.append("Fehler: Das Passwort muss mindestens einen Großbuchstaben und einen Kleinbuchstaben enthalten\n");
        return false;
    }

    private static final Set<String> COMMON_PASSWORDS = Set.of(
            "123456",
            "password",
            "12345678",
            "qwerty",
            "12345",
            "admin",
            "welcome"
    );

    public static boolean isCommonPassword(String password) {
        if (password != null) {
            if (COMMON_PASSWORDS.contains(password.toLowerCase(Locale.ROOT))) {
                errorMessages.append("Fehler: Ein häufig verwendetes Passwort\n");
                return true;
            }
        }
        return false;
    }

    // Bonus:
    public static boolean containsSpecialChar(String password, String allowed){
        return true;
    }


}
