/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication12;

import java.util.Scanner;

/**
 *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
 * @author RC_Student_lab
 */
public class Registration {
    
    String name;
    String surname;
    String username;
    String password;
    String cellnumber;
    
    public void userInput() {
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Hello please input your name ");
        name = scan.nextLine();
        
        System.out.println("Please input your surname ");
        surname = scan.nextLine();
        
        do {
            System.out.println("Please input your username, username must contain an underscore and must not be more than 5 characters. ");
            username = scan.nextLine();
        } while (!checkUsername(username));
        
        do {
            System.out.println("Please input your password. Password must contain 8 characters, a capital letter, a number and a special character. ");
            password = scan.nextLine();
        } while (!checkPasswordComplexity(password));
        
        do {
            System.out.println("Please input your Cellphone number, must contain South African country code and number which is no more than 10 characters long, (e.g. +27831234567) ");
            cellnumber = scan.nextLine();
        } while (!checkCellNumber(cellnumber));
        
        
    }
    
    public boolean checkUsername(String username) {
        if (username.contains("_") && username.length() <= 5) {
            System.out.println("Username is successfully captured");
            return true;
        } else {
            System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.");
            return false;
        }
    }
    
    public boolean checkPasswordComplexity(String password) {
        boolean hasMinimumLength = password.length() >= 8;
        boolean hasUppercase = !password.equals(password.toLowerCase());
        boolean hasDigits = password.matches(".*\\d.*");
        boolean hasSpecChar = password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*");
        
        if (hasMinimumLength && hasUppercase && hasDigits && hasSpecChar) {
            System.out.println("Password is successfully captured");
            return true;
        } else {
            System.out.println("Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
            return false;
        }
    }
    
    public boolean checkCellNumber(String cellnumber) {
        // Check if it starts with +27 and has exactly 9 digits after that (total 12 characters)
        if (cellnumber.startsWith("+27") && cellnumber.length() == 12) {
            try {
                // Check if the remaining part is all digits
                Long.parseLong(cellnumber.substring(3));
                System.out.println("Your cell number has been captured successfully");
                return true;
            } catch (NumberFormatException e) {
                System.out.println("Your cell number is incorrect - must contain only digits after country code");
                return false;
            }
        } else {
            System.out.println("Your cell number is incorrect - must start with +27 and be exactly 12 characters long");
            return false;
        }
    }
}
