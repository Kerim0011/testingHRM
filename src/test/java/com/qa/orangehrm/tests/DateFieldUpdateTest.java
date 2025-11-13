package com.qa.orangehrm.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.qa.orangehrm.base.BaseTest;
import com.qa.orangehrm.pages.LoginPage;

import java.time.Duration;

public class DateFieldUpdateTest extends BaseTest {

    private WebDriverWait wait;

    @BeforeMethod
    public void setUpTest() {
        setup(); 
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void updateDateAndSave() throws InterruptedException {
        System.out.println("\n--- Running Date Field Update Test (with Save) ---");

        
        LoginPage login = new LoginPage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();
        Thread.sleep(1500);

        
        By dashboardLocator = By.xpath("//div[contains(@class,'orangehrm-dashboard-widget')]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardLocator));
        Thread.sleep(1000);

        
        By sidebarMenuLocator = By.xpath("//*[@id='app']/div[1]/div[1]/aside/nav/div[2]/ul/li[3]/a/span");
        WebElement sidebarMenu = wait.until(ExpectedConditions.elementToBeClickable(sidebarMenuLocator));
        sidebarMenu.click();
        Thread.sleep(1500);

        
        By headerLinkLocator = By.xpath("//*[@id='app']/div[1]/div[1]/header/div[2]/nav/ul/li[2]/a");
        WebElement headerLink = wait.until(ExpectedConditions.elementToBeClickable(headerLinkLocator));
        headerLink.click();
        Thread.sleep(1500);

        
        By dateInputLocator = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/div/div/input");
        WebElement dateInput = wait.until(ExpectedConditions.elementToBeClickable(dateInputLocator));

        
        dateInput.click();
        Thread.sleep(500);
        dateInput.sendKeys(Keys.CONTROL + "a");
        dateInput.sendKeys(Keys.DELETE);
        Thread.sleep(500);

        
        dateInput.sendKeys("2025-12-11");
        Thread.sleep(1000);

        
        By saveButtonLocator = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/button[2]");
        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(saveButtonLocator));
        saveButton.click();
        Thread.sleep(2000); 

        System.out.println("✅ Date updated to 2025-12-11 and saved successfully!");
    }

    @AfterMethod
    public void tearDownTest() {
        tearDown(); 
    }
}
