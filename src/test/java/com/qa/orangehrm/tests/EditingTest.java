package com.qa.orangehrm.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.qa.orangehrm.base.BaseTest;
import com.qa.orangehrm.pages.LoginPage;

import java.time.Duration;

public class EditingTest extends BaseTest {

    private WebDriverWait wait;

    @BeforeMethod
    public void setUpTest() {
        setup();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void editUserRoleAndUsername() throws InterruptedException {
        System.out.println("\n--- Running Edit User Test (Change Role & Username) ---");

        
        LoginPage login = new LoginPage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();
        Thread.sleep(1500);

        
        By sidebarLocator = By.xpath("//span[normalize-space()='Admin']");
        WebElement sidebarElement = wait.until(ExpectedConditions.elementToBeClickable(sidebarLocator));
        sidebarElement.click();
        Thread.sleep(1000);

        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,300)");
        Thread.sleep(1000);

        
        By editButtonLocator = By.xpath(
                "//*[@id='app']/div[1]/div[2]/div[2]/div/div[2]/div[3]/div/div[2]/div[2]/div/div[6]/div/button[2]/i");
        WebElement editButton = wait.until(ExpectedConditions.elementToBeClickable(editButtonLocator));
        editButton.click();
        Thread.sleep(1500);

        
        By userRoleDropdownLocator = By.xpath(
                "//*[@id='app']/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[1]/div/div[2]/div/div/div[1]");
        WebElement userRoleDropdown = wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdownLocator));
        userRoleDropdown.click();
        Thread.sleep(1000);

        By adminOptionLocator = By.xpath("//div[@role='listbox']//span[contains(text(),'Admin')]");
        WebElement adminOption = wait.until(ExpectedConditions.elementToBeClickable(adminOptionLocator));
        adminOption.click();
        Thread.sleep(1000);

        
        By usernameFieldLocator = By.xpath(
                "//*[@id='app']/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[4]/div/div[2]/input");
        WebElement usernameField = wait.until(ExpectedConditions.elementToBeClickable(usernameFieldLocator));
        usernameField.clear();
        usernameField.sendKeys("AQA_User123");
        Thread.sleep(1000);

        
        By saveButtonLocator = By.xpath(
                "//*[@id='app']/div[1]/div[2]/div[2]/div/div/form/div[2]/button[2]");
        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(saveButtonLocator));
        saveButton.click();
        Thread.sleep(2000);

        System.out.println("✅ User edited successfully: Role → Admin, Username → AQA_User123");
    }

    @AfterMethod
    public void tearDownTest() {
        tearDown();
    }
}
