package com.qa.orangehrm.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.qa.orangehrm.base.BaseTest;
import com.qa.orangehrm.pages.LoginPage;

import java.time.Duration;

public class ScrollTest extends BaseTest {

    private WebDriverWait wait;
    private JavascriptExecutor js;

    @BeforeMethod
    public void setUpTest() {
        setup(); 
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        js = (JavascriptExecutor) driver;
    }

    @Test
    public void scrollBuzzWidgetTest() throws InterruptedException {
        System.out.println("\n--- Running Buzz Widget Scroll Test ---");

        
        LoginPage login = new LoginPage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();

       
        By dashboardWidget = By.xpath("//div[contains(@class,'orangehrm-dashboard-widget')]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardWidget));
        Thread.sleep(1000);

        
        js.executeScript("window.scrollBy(0,300)");
        Thread.sleep(500);

        WebElement buzzBox = driver.findElement(By.cssSelector("div.orangehrm-dashboard-widget-body.--scroll-visible"));
        By targetPostLocator = By.cssSelector("p.orangehrm-buzz-widget-body");

        WebElement postElement = null;
        boolean found = false;
        int scrollAttempts = 0;

        while (!found && scrollAttempts < 20) {
            try {
                postElement = buzzBox.findElement(targetPostLocator);
                
                js.executeScript("arguments[0].scrollTop = arguments[0].scrollHeight;", buzzBox);
                Thread.sleep(500);

                if (postElement.isDisplayed()) {
                    found = true;
                    break;
                }
            } catch (Exception e) {
                
                js.executeScript("arguments[0].scrollTop += 100;", buzzBox);
                Thread.sleep(300);
            }
            scrollAttempts++;
        }
        

        
    }

    @AfterMethod
    public void tearDownTest() {
        tearDown(); 
    }
}
