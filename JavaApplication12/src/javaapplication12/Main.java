/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication12;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Registration register = new Registration();
        Login login = new Login(register);
        int choice;
        
        do {
            // Display menu
            displayMenu();
            
            // Get user choice
            choice = getMenuChoice(scanner);
            
            // Process user choice
            switch (choice) {
                case 1:
                    handleRegistration(scanner, register);
                    break;
                    
                case 2:
                    handleLogin(scanner, login);
                    break;
                    
                case 3:
                    handleExit();
                    break;
                    
                default:
                    System.out.println("\nInvalid option. Please select a number between 1-3.");
                    break;
            }
            
            System.out.println();
            
        } while (choice != 3);
        
        scanner.close();
    }
    
    // Display the main menu
    private static void displayMenu() {
        System.out.println("====================================");
        System.out.println("          WELCOME User");
        System.out.println("====================================");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.println("====================================");
        System.out.print("Please select an option (1-3): ");
    }
    
    // Get and validate menu choice
    private static int getMenuChoice(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number between 1-3.");
            scanner.next(); // Clear invalid input
            System.out.print("Please select an option (1-3): ");
        }
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return choice;
    }
    
    // Handle registration process
    private static void handleRegistration(Scanner scanner, Registration register) {
        System.out.println("\n--- REGISTRATION ---");
        register.userInput(); // Call without passing scanner
        System.out.println("\nRegistration completed successfully!");
        System.out.println("You can now login with your credentials.");
    }
    
    // Handle login process
    private static void handleLogin(Scanner scanner, Login login) {
        System.out.println("\n--- LOGIN ---");
        login.Log(); // Call the Log() method (with capital L as in your original code)
        
        // Since your original Login.Log() method doesn't return a boolean,
        // we'll just show a message and wait for user input
        System.out.println("\nPress Enter to return to the main menu...");
        scanner.nextLine();
    }
    
    // Handle exit process
    private static void handleExit() {
        System.out.println("\nThank you for using our system. Goodbye!");
    }
    
}