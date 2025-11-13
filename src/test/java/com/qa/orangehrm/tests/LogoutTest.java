package com.qa.orangehrm.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.qa.orangehrm.base.BaseTest;
import com.qa.orangehrm.pages.LoginPage;

import java.time.Duration;

public class LogoutTest extends BaseTest {

    private WebDriverWait wait;

    @BeforeMethod
    public void setUpTest() {
        setup(); 
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void logoutAfterLoginTest() throws InterruptedException {
        System.out.println("\n--- Running Logout Test ---");

        
        LoginPage login = new LoginPage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();

        
        By userMenuSpan = By.xpath("//span[@class='oxd-userdropdown-tab']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(userMenuSpan));
        Thread.sleep(1000); 

        
        wait.until(ExpectedConditions.elementToBeClickable(userMenuSpan)).click();
        Thread.sleep(500); 

        
        By logoutLink = By.xpath("//a[contains(@href,'/auth/logout') and text()='Logout']");
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();

        
        boolean isLoginVisible = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("username"))
        ).isDisplayed();

        if(isLoginVisible) {
            System.out.println("✅ Logout successful, back to login page.");
        } else {
            System.out.println("❌ Logout failed.");
        }
    }

    @AfterMethod
    public void tearDownTest() {
        tearDown(); 
    }
}
