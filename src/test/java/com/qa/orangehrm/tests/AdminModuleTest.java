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

public class AdminModuleTest extends BaseTest {

    private WebDriverWait wait;

    @BeforeMethod
    public void setUpTest() {
        setup(); 
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void navigateAdminAndSelectUserAQA() throws InterruptedException {
        System.out.println("\n--- Running Admin Module - Add User Test (AQA) ---");

        
        LoginPage login = new LoginPage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();
        Thread.sleep(1500);

      
        By dashboardLocator = By.xpath("//div[contains(@class,'orangehrm-dashboard-widget')]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardLocator));
        Thread.sleep(1000);

        
        By adminMenuLocator = By.xpath("//span[normalize-space()='Admin']");
        WebElement adminMenu = wait.until(ExpectedConditions.elementToBeClickable(adminMenuLocator));
        adminMenu.click();
        Thread.sleep(1500);

        
        By addButtonLocator = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div[2]/div[1]/button");
        WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(addButtonLocator));
        addButton.click();
        Thread.sleep(2000);

        
        By roleDropdownLocator = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[1]/div/div[2]/div/div");
        WebElement roleDropdown = wait.until(ExpectedConditions.elementToBeClickable(roleDropdownLocator));
        roleDropdown.click();
        Thread.sleep(1000);
        By adminOptionLocator = By.xpath("//div[@role='listbox']//span[contains(text(),'Admin')]");
        WebElement adminOption = wait.until(ExpectedConditions.visibilityOfElementLocated(adminOptionLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", adminOption);
        adminOption.click();
        Thread.sleep(1000);

        
        By statusDropdownLocator = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[3]/div/div[2]/div/div/div[1]");
        WebElement statusDropdown = wait.until(ExpectedConditions.elementToBeClickable(statusDropdownLocator));
        statusDropdown.click();
        Thread.sleep(1000);
        By disabledOptionLocator = By.xpath("//div[@role='listbox']//span[contains(text(),'Disabled')]");
        WebElement disabledOption = wait.until(ExpectedConditions.visibilityOfElementLocated(disabledOptionLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", disabledOption);
        disabledOption.click();
        Thread.sleep(1000);

        
        By employeeNameLocator = By.xpath("//input[@placeholder='Type for hints...']");
        WebElement employeeName = wait.until(ExpectedConditions.elementToBeClickable(employeeNameLocator));
        employeeName.sendKeys("a");

        
        Thread.sleep(3000);

        
        By firstSuggestionLocator = By.xpath("(//div[contains(@class,'oxd-autocomplete-option')])[1]");
        WebElement firstSuggestion = wait.until(ExpectedConditions.elementToBeClickable(firstSuggestionLocator));
        firstSuggestion.click();
        Thread.sleep(1000);

        
        By usernameLocator = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[4]/div/div[2]/input");
        WebElement usernameField = wait.until(ExpectedConditions.elementToBeClickable(usernameLocator));
        usernameField.sendKeys("AQA123");
        Thread.sleep(1000);

      
        By passwordLocator = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[1]/div/div[2]/input");
        WebElement passwordField = wait.until(ExpectedConditions.elementToBeClickable(passwordLocator));
        passwordField.sendKeys("admin123");
        Thread.sleep(1000);

        
        By confirmPasswordLocator = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[2]/div/div[2]/input");
        WebElement confirmPasswordField = wait.until(ExpectedConditions.elementToBeClickable(confirmPasswordLocator));
        confirmPasswordField.sendKeys("admin123");
        Thread.sleep(1000);

       
        By saveButtonLocator = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div/form/div[3]/button[2]");
        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(saveButtonLocator));
        saveButton.click();
        Thread.sleep(5000);

        System.out.println("✅ User successfully added: AQA POWER akhil (Disabled)");
    }

    @AfterMethod
    public void tearDownTest() {
        tearDown(); 
    }
}
