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

public class SearchModuleTest extends BaseTest {

    private WebDriverWait wait;

    @BeforeMethod
    public void setUpTest() {
        setup(); 
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void searchTimeAndSelectUser() throws InterruptedException {
        System.out.println("\n--- Running Search Time Module and Select User Test ---");

        
        LoginPage login = new LoginPage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();
        Thread.sleep(1500);

        
        By dashboardLocator = By.xpath("//div[contains(@class,'orangehrm-dashboard-widget')]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardLocator));
        Thread.sleep(1000);

        
        By searchInputLocator = By.cssSelector("input.oxd-input.oxd-input--active[placeholder='Search']");
        WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(searchInputLocator));
        searchInput.click();
        Thread.sleep(500);
        searchInput.sendKeys("Time");
        Thread.sleep(1000);

        
        By timeModuleLocator = By.xpath("//span[text()='Time']");
        WebElement timeModule = wait.until(ExpectedConditions.elementToBeClickable(timeModuleLocator));
        timeModule.click();
        Thread.sleep(1500); 

        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,300);");
        Thread.sleep(1000);

        By viewButtonLocator = By.xpath("//button[contains(@class,'oxd-button--text') and normalize-space()='View']");
        WebElement viewButton = wait.until(ExpectedConditions.elementToBeClickable(viewButtonLocator));
        viewButton.click();
        Thread.sleep(1500);

        
        By firstButtonLocator = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[3]/div[2]/button");
        WebElement firstButton = wait.until(ExpectedConditions.elementToBeClickable(firstButtonLocator));
        firstButton.click();
        Thread.sleep(1000);

        
        By secondButtonLocator = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[2]/table/tbody/tr[2]/td/button");
        WebElement secondButton = wait.until(ExpectedConditions.elementToBeClickable(secondButtonLocator));
        secondButton.click();
        Thread.sleep(1000);

        
        By thirdButtonLocator = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/form/div[2]/table/tbody/tr[2]/td[10]/button");
        WebElement thirdButton = wait.until(ExpectedConditions.elementToBeClickable(thirdButtonLocator));
        thirdButton.click();
        Thread.sleep(1500);
    }

    @AfterMethod
    public void tearDownTest() {
        tearDown(); 
    }
}
