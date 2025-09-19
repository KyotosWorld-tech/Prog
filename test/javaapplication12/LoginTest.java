/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package javaapplication12;

import org.testng.Assert;
import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author Tshiamo
 */
public class LoginTest {
    
    private Registration registration;
    private Login login;
    
    @BeforeClass
    public void setUp() {
        // Create a Registration object with test data
        registration = new Registration();
        registration.name = "Kyle";
        registration.surname = "Smith";
        registration.username = "kyl_1";
        registration.password = "Ch&&sec@ke99!";
        registration.cellnumber = "+27838968976";
        
        // Create Login object with the registration
        login = new Login(registration);
    }
    
    // Test: Login Successful
    @Test
    public void testLoginSuccessful() {
        boolean result = login.checkUserDetails("kyl_1", "Ch&&sec@ke99!");
        Assert.assertTrue(result, "Login should be successful with correct credentials");
    }
    
    // Test: Login Failed - Wrong username
    @Test
    public void testLoginFailedWrongUsername() {
        boolean result = login.checkUserDetails("wrong_user", "Ch&&sec@ke99!");
        Assert.assertFalse(result, "Login should fail with incorrect username");
    }
    
    // Test: Login Failed - Wrong password
    @Test
    public void testLoginFailedWrongPassword() {
        boolean result = login.checkUserDetails("kyl_1", "wrongpassword");
        Assert.assertFalse(result, "Login should fail with incorrect password");
    }
    
    // Test: Login Failed - Both username and password wrong
    @Test
    public void testLoginFailedBothWrong() {
        boolean result = login.checkUserDetails("wrong_user", "wrongpassword");
        Assert.assertFalse(result, "Login should fail with both credentials incorrect");
    }
    
    // Test: Login Failed - Case sensitivity (username)
    @Test
    public void testLoginFailedCaseSensitivityUsername() {
        boolean result = login.checkUserDetails("KYL_1", "Ch&&sec@ke99!");
        Assert.assertFalse(result, "Login should fail with different case in username");
    }
    
    // Test: Login Failed - Case sensitivity (password)
    @Test
    public void testLoginFailedCaseSensitivityPassword() {
        boolean result = login.checkUserDetails("kyl_1", "ch&&sec@ke99!");
        Assert.assertFalse(result, "Login should fail with different case in password");
    }
    
    // Test: Login Failed - Empty credentials
    @Test
    public void testLoginFailedEmptyCredentials() {
        boolean result = login.checkUserDetails("", "");
        Assert.assertFalse(result, "Login should fail with empty credentials");
    }
    
    // Test: Login Failed - Null credentials
    @Test
    public void testLoginFailedNullCredentials() {
        boolean result = login.checkUserDetails(null, null);
        Assert.assertFalse(result, "Login should fail with null credentials");
    }
}

