package com.qa.orangehrm.tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.qa.orangehrm.base.BaseTest;
import com.qa.orangehrm.pages.LoginPage;

public class LoginTest extends BaseTest {

    @BeforeMethod
    public void setUpTest() {
        setup(); 
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {"Admin", "admin123", "Valid login"},         
            {"Admin", "wrongpass", "Invalid password"},   
            {"", "", "Empty credentials"}                 
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password, String testType) throws InterruptedException {
        System.out.println("\n--- Running test: " + testType + " ---");
        
        LoginPage login = new LoginPage(driver);
        login.enterUsername(username);
        Thread.sleep(2000);
        login.enterPassword(password);
        Thread.sleep(2000);
        login.clickLogin();
        Thread.sleep(2000);
        
        Thread.sleep(2000); 
        
        if (testType.equals("Valid login")) {
            System.out.println("✅ Successful login - dashboard should be visible.");
        } else {
            String errorMsg = login.getErrorMessage();
            System.out.println("❌ Error message displayed: " + errorMsg);
        }
    }

    @AfterMethod
    public void tearDownTest() {
        tearDown(); 
    }
}
