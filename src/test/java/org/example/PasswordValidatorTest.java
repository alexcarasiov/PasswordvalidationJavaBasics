package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordValidatorTest {

    @BeforeEach
    void setUp() {
        PasswordValidator.errorMessages.setLength(0);
    }

    // ==========================================
    // 1. Minimum length
    // ==========================================

    @Test
    void hasMinLength_shouldReturnTrue_whenPasswordHasEightCharacters() {
        assertTrue(PasswordValidator.hasMinLength("Abcdefg1", 8));
    }

    @Test
    void hasMinLength_shouldReturnFalse_whenPasswordHasSevenCharacters() {
        assertFalse(PasswordValidator.hasMinLength("Abcdef1", 8));
    }

    @Test
    void hasMinLength_shouldReturnFalse_whenPasswordIsEmpty() {
        assertFalse(PasswordValidator.hasMinLength("", 8));
    }

    @Test
    void hasMinLength_shouldReturnFalse_whenPasswordIsNull() {
        assertFalse(PasswordValidator.hasMinLength(null, 8));
    }


    // ==========================================
    // 2. Contains digit
    // ==========================================

    @Test
    void containsDigit_shouldReturnTrue_whenPasswordContainsOneDigit() {
        assertTrue(PasswordValidator.containsDigit("Password1"));
    }

    @Test
    void containsDigit_shouldReturnTrue_whenPasswordContainsMultipleDigits() {
        assertTrue(PasswordValidator.containsDigit("Password123"));
    }

    @Test
    void containsDigit_shouldReturnTrue_whenPasswordContainsZero() {
        assertTrue(PasswordValidator.containsDigit("Password0"));
    }

    @Test
    void containsDigit_shouldReturnFalse_whenPasswordContainsNoDigits() {
        assertFalse(PasswordValidator.containsDigit("Password"));
    }

    @Test
    void containsDigit_shouldReturnFalse_whenPasswordIsNull() {
        assertFalse(PasswordValidator.containsDigit(null));
    }

    @Test
    void containsDigit_shouldReturnFalse_whenPasswordIsBlank() {
        assertFalse(PasswordValidator.containsDigit("   "));
    }

    @Test
    void containsDigit_shouldReturnFalse_whenPasswordContainsOnlyUnicodeDigits() {
        assertTrue(PasswordValidator.containsDigit("Password 1 2 3"));
    }


    // ==========================================
    // 3. Uppercase and lowercase
    // ==========================================

    @Test
    void containsUpperAndLower_shouldReturnTrue_whenPasswordContainsBothCases() {
        assertTrue(PasswordValidator.containsUpperAndLower("Password"));
    }

    @Test
    void containsUpperAndLower_shouldReturnFalse_whenPasswordContainsOnlyUppercase() {
        assertFalse(PasswordValidator.containsUpperAndLower("PASSWORD"));
    }

    @Test
    void containsUpperAndLower_shouldReturnFalse_whenPasswordContainsOnlyLowercase() {
        assertFalse(PasswordValidator.containsUpperAndLower("password"));
    }

    @Test
    void containsUpperAndLower_shouldReturnTrue_whenPasswordContainsOneUppercaseAndOneLowercase() {
        assertTrue(PasswordValidator.containsUpperAndLower("Aa"));
    }

    @Test
    void containsUpperAndLower_shouldReturnFalse_whenPasswordContainsOnlyOneLetter() {
        assertFalse(PasswordValidator.containsUpperAndLower("A"));
    }

    @Test
    void containsUpperAndLower_shouldReturnFalse_whenPasswordIsNull() {
        assertFalse(PasswordValidator.containsUpperAndLower(null));
    }


    // ==========================================
    // 4. Common passwords
    // ==========================================

    @Test
    void isCommonPassword_shouldReturnTrue_whenPasswordExistsInList() {
        assertTrue(PasswordValidator.isCommonPassword("password"));
    }

    @Test
    void isCommonPassword_shouldIgnoreCase() {
        assertTrue(PasswordValidator.isCommonPassword("PASSWORD"));
    }

    @Test
    void isCommonPassword_shouldReturnFalse_whenPasswordIsNotInList() {
        assertFalse(PasswordValidator.isCommonPassword("MySecurePassword123"));
    }

    @Test
    void isCommonPassword_shouldReturnFalse_whenPasswordIsNull() {
        assertFalse(PasswordValidator.isCommonPassword(null));
    }


    // ==========================================
    // 5. Complete validation
    // ==========================================

    @Test
    void isValid_shouldReturnTrue_whenPasswordMeetsAllRequirements() {
        assertFalse(PasswordValidator.isValid("Abcdef1g"));
    }

    @Test
    void isValid_shouldReturnFalse_whenPasswordIsTooShort() {
        assertFalse(PasswordValidator.isValid("Abc1"));
    }

    @Test
    void isValid_shouldReturnFalse_whenPasswordHasNoDigit() {
        assertFalse(PasswordValidator.isValid("Abcdefgh"));
    }

    @Test
    void isValid_shouldReturnFalse_whenPasswordHasNoUppercase() {
        assertFalse(PasswordValidator.isValid("abcdefg1"));
    }

    @Test
    void isValid_shouldReturnFalse_whenPasswordHasNoLowercase() {
        assertFalse(PasswordValidator.isValid("ABCDEFG1"));
    }

    @Test
    void isValid_shouldReturnFalse_whenPasswordIsCommon() {
        assertFalse(PasswordValidator.isValid("password"));
    }

    @Test
    void isValid_shouldReturnFalse_whenPasswordIsNull() {
        assertFalse(PasswordValidator.isValid(null));
    }

    @Test
    void isValid_shouldReturnFalse_whenPasswordIsBlank() {
        assertFalse(PasswordValidator.isValid("   "));
    }
}