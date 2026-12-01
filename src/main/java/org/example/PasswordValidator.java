package org.example;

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

        if (password.contains(" ")) {
            errorMessages.append("Fehler: Leerzeichen sind nicht erlaubt\n");
            return false;
        }

        hasMinLength(password, MIN_LENGTH);
        containsDigit(password);
        containsUpperAndLower(password);
        isCommonPassword(password);
        containsSpecialChar(password, SPECIAL_SYMBOLS);

        if (errorMessages.isEmpty()) {
            errorMessages.append("Erfolg: Das Passwort ist gültig\n");
            return true;
        }

        return true;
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
    private static final String SPECIAL_SYMBOLS = "!@#$%^&*()-_+=[]{};:,.?/\\|~";

    public static boolean containsSpecialChar(String password, String allowed) {
        if (password != null && !password.isBlank()) {

            for (Character allowedSymbol : allowed.toCharArray()) {
                for (Character passwordLetter : password.toCharArray()) {
                    if (allowedSymbol.equals(passwordLetter)) {
                        return true;
                    }
                }
            }
        }
        errorMessages.append("Fehler: Das Passwort muss mindestens einen Sonderzeichen enthalten\n");
        return false;
    }


}
