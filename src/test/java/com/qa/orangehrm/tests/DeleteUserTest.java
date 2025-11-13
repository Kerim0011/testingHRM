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

public class DeleteUserTest extends BaseTest {

    private WebDriverWait wait;

    @BeforeMethod
    public void setUpTest() {
        setup(); 
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void deleteUser() throws InterruptedException {
        System.out.println("\n--- Running Delete User Test ---");

        
        LoginPage login = new LoginPage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();
        Thread.sleep(1500);

       
        By sidebarLocator = By.xpath("//*[@id='app']/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a/span");
        WebElement sidebarElement = wait.until(ExpectedConditions.elementToBeClickable(sidebarLocator));
        sidebarElement.click();
        Thread.sleep(1000);

       
        By headerDropdownLocator = By.xpath("//*[@id='app']/div[1]/div[1]/header/div[2]/nav/ul/li[4]/span/i");
        WebElement headerDropdown = wait.until(ExpectedConditions.elementToBeClickable(headerDropdownLocator));
        headerDropdown.click();
        Thread.sleep(1000);

        
        By usersMenuLocator = By.xpath("//*[@id='app']/div[1]/div[1]/header/div[2]/nav/ul/li[4]/ul/li[2]/a");
        WebElement usersMenu = wait.until(ExpectedConditions.elementToBeClickable(usersMenuLocator));
        usersMenu.click();
        Thread.sleep(1500);

        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,300)"); 
        Thread.sleep(500);

        By deleteButtonLocator = By.xpath(
                "//*[@id='app']/div[1]/div[2]/div[2]/div/div/div[3]/div/div[2]/div[4]/div/div[3]/div/button[1]/i");
        WebElement deleteButton = wait.until(ExpectedConditions.elementToBeClickable(deleteButtonLocator));
        deleteButton.click();
        Thread.sleep(1000);

        
        By confirmDeleteButtonLocator = By.xpath("//*[@id='app']/div[3]/div/div/div/div[3]/button[2]");
        WebElement confirmDeleteButton = wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteButtonLocator));
        confirmDeleteButton.click();
        Thread.sleep(1500);

        System.out.println("✅ User successfully deleted!");
    }

    @AfterMethod
    public void tearDownTest() {
        tearDown(); 
    }
}
