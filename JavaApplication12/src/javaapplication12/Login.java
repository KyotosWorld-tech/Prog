/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication12;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class Login {
    Registration register;
    
    public Login(Registration register) {
        this.register = register;
    }
    
    public void Log() {
        Scanner scan = new Scanner(System.in);
        String loginUsername;
        String loginPassword;
        
        System.out.println("Enter Username");
        loginUsername = scan.nextLine();
        
        System.out.println("Enter Password");
        loginPassword = scan.nextLine();
        
        // Check if login credentials are correct
        checkUserDetails(loginUsername, loginPassword);
    }
    
    public boolean checkUserDetails(String loginUsername, String loginPassword) {
        if (loginUsername.equals(register.username) && loginPassword.equals(register.password)) {
            System.out.println("Welcome " + register.name + ", it's great to see you again");
            return true;
        } else {
            System.out.println("Username or password incorrect, please try again");
            return false;
        }
    }
}

