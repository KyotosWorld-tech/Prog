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
public class RegistrationTest {
    
    private Registration registration;
    
    @BeforeMethod
    public void setUp() {
        registration = new Registration();
    }
    
    // Test: Username is correctly formatted
    @Test
    public void testUsernameCorrectlyFormatted() {
        String testUsername = "kyl_1";
        boolean result = registration.checkUsername(testUsername);
        Assert.assertTrue(result, "Username should be correctly formatted");
    }
    
    // Test: Username incorrectly formatted
    @Test
    public void testUsernameIncorrectlyFormatted() {
        String testUsername = "kyle!!!!!!";
        boolean result = registration.checkUsername(testUsername);
        Assert.assertFalse(result, "Username should be incorrectly formatted");
    }
    
    // Test: Password meets complexity requirements
    @Test
    public void testPasswordMeetsComplexity() {
        String testPassword = "Ch&&sec@ke99!";
        boolean result = registration.checkPasswordComplexity(testPassword);
        Assert.assertTrue(result, "Password should meet complexity requirements");
    }
    
    // Test: Password does not meet complexity requirements
    @Test
    public void testPasswordDoesNotMeetComplexity() {
        String testPassword = "password";
        boolean result = registration.checkPasswordComplexity(testPassword);
        Assert.assertFalse(result, "Password should not meet complexity requirements");
    }
    
    // Test: Cell phone is correctly formatted
    @Test
    public void testCellPhoneCorrectlyFormatted() {
        String testCellNumber = "+27838968976";
        boolean result = registration.checkCellNumber(testCellNumber);
        Assert.assertTrue(result, "Cell phone should be correctly formatted");
    }
    
    // Test: Cell phone number is incorrectly formatted
    @Test
    public void testCellPhoneIncorrectlyFormatted() {
        String testCellNumber = "08966553";
        boolean result = registration.checkCellNumber(testCellNumber);
        Assert.assertFalse(result, "Cell phone should be incorrectly formatted");
    }
    
    // Additional edge case tests for better coverage
    
    @Test
    public void testUsernameWithUnderscoreButTooLong() {
        String testUsername = "very_long_username";
        boolean result = registration.checkUsername(testUsername);
        Assert.assertFalse(result, "Username should be invalid due to length");
    }
    
    @Test
    public void testUsernameWithoutUnderscoreButShort() {
        String testUsername = "kyle1";
        boolean result = registration.checkUsername(testUsername);
        Assert.assertFalse(result, "Username should be invalid due to missing underscore");
    }
    
    @Test
    public void testPasswordMissingUppercase() {
        String testPassword = "password123!";
        boolean result = registration.checkPasswordComplexity(testPassword);
        Assert.assertFalse(result, "Password should be invalid due to missing uppercase");
    }
    
    @Test
    public void testPasswordMissingNumber() {
        String testPassword = "Password!";
        boolean result = registration.checkPasswordComplexity(testPassword);
        Assert.assertFalse(result, "Password should be invalid due to missing number");
    }
    
    @Test
    public void testPasswordMissingSpecialChar() {
        String testPassword = "Password123";
        boolean result = registration.checkPasswordComplexity(testPassword);
        Assert.assertFalse(result, "Password should be invalid due to missing special character");
    }
    
    @Test
    public void testCellPhoneWithWrongCountryCode() {
        String testCellNumber = "+44838968976";
        boolean result = registration.checkCellNumber(testCellNumber);
        Assert.assertFalse(result, "Cell phone should be invalid due to wrong country code");
    }
    
    @Test
    public void testCellPhoneWithNonNumericCharacters() {
        String testCellNumber = "+27abc123456";
        boolean result = registration.checkCellNumber(testCellNumber);
        Assert.assertFalse(result, "Cell phone should be invalid due to non-numeric characters");
    }
}
