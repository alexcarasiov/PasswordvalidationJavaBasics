package org.example;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public final class PasswordValidator {

    public static StringBuilder errorMessages = new  StringBuilder();

    public static boolean hasMinLength(String password, int min){
        if (password != null && password.length() >= min) {
            return true;
        }
        errorMessages.append("Fehler: Das Passwort muss mindestens "+min+" Zeichen lang sein \n");
        return false;
    }

    public static boolean containsDigit(String password) {
        if (password != null && !password.isBlank()) {
            Character[] digits = {'0','1','2','3','4','5','6','7','8','9'};
            for (Character digit : digits){
                if (password.contains(String.valueOf(digit))) {
                    return true;
                }
            }
        }
        errorMessages.append("Fehler: Das Passwort muss mindestens eine Ziffer enthalten. \n");
        return  false;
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
                    return  true;
                }
            }
        }
        errorMessages.append("Fehler: Das Passwort muss mindestens einen Großbuchstaben und einen Kleinbuchstaben enthalten. \n");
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
            boolean hasCommonPassword = false;

            for (String commonPassword : COMMON_PASSWORDS) {
                if (password.toLowerCase(Locale.ROOT).equals(commonPassword)) {
                    hasCommonPassword = true;
                }
            }
//            Set<String> commonPasswords = Set.of("passwort", "admin", "administrator", "user", "qwert", "abcdefg", "xyz", "asdfg");
//            hasCommonPassword = commonPasswords.stream().anyMatch(password::contains);
            if (hasCommonPassword) {
                errorMessages.append("Fehler: Ein häufig verwendetes Passwort. \n");
                return hasCommonPassword;
            }
        }
        return false;
    }

    // Bonus:
    public static boolean containsSpecialChar(String password, String allowed){
        return true;
    }

    // Optionale Gesamtsicht:
    public static boolean isValid(String password){
        if (password == null || password.isBlank()) {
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

}
