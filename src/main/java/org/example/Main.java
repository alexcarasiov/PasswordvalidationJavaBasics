package org.example;


import java.util.Locale;
import java.util.Scanner;

public class Main {
    static void main() {
        try (Scanner scanner = new Scanner(System.in)) {
            String exit = "Exit";
            System.out.println("\n**** STATUS *** " +
                    "\nDas Program ist gestartet. " +
                    "\nFür beenden \"" + exit + "\" eingeben. " +
                    "\n\nSTART: ");
            while (true) {
                System.out.println("Passwort eingeben: ");
                String password = scanner.nextLine().trim();
                if (password.toLowerCase(Locale.ROOT).equalsIgnoreCase(exit)) {
                    System.out.println("Programm beendet");
                    break;
                }
                PasswordValidator.errorMessages.setLength(0);
                boolean isValidPassword = PasswordValidator.isValid(password);
                System.out.println(PasswordValidator.errorMessages);
            }
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage()
                    + "\nProgram is closed");
        }
    }

}
