package org.example;


import java.util.Scanner;

public class Main {
    static void main() {

        try (Scanner scanner = new Scanner(System.in)) {
            String exit = "Exit";
            System.out.println("\n**** STATUS *** \nDas Program ist gestartet. \nFür beenden \"" + exit + "\" eingeben. \n\nSTART: ");
            while (true) {
                System.out.println("Überlegen Sie sich ein Passwort: ");
                String password = scanner.nextLine().trim();
                if (password.equalsIgnoreCase(exit)) {
                    boolean test = !scanner.hasNextLine();
                    System.out.println("Programm beendet.");
                    break;
                }
                boolean isValidPassword = PasswordValidator.isValid(password);
                System.out.println(PasswordValidator.errorMessages);
            }
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage() + "\nProgram is closed.");
        }


    }
}
