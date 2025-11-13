package com.qa.orangehrm.tests;

import org.openqa.selenium.By;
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

public class PostMessageTest extends BaseTest {

    private WebDriverWait wait;

    @BeforeMethod
    public void setUpTest() {
        setup(); 
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void createAndVerifyBuzzPost() throws InterruptedException {
        System.out.println("\n--- Running Buzz Post Test ---");

        
        LoginPage login = new LoginPage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();
        Thread.sleep(1500);

        
        By dashboardLocator = By.xpath("//div[contains(@class,'orangehrm-dashboard-widget')]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardLocator));
        Thread.sleep(1000);

        
        By buzzMenuLocator = By.xpath("//*[@id='app']/div[1]/div[1]/aside/nav/div[2]/ul/li[12]/a/span");
        WebElement buzzMenu = wait.until(ExpectedConditions.elementToBeClickable(buzzMenuLocator));
        buzzMenu.click();
        Thread.sleep(2000);

        
        By textAreaLocator = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div[1]/div/div[1]/div[1]/div[2]/form/div/textarea");
        WebElement textArea = wait.until(ExpectedConditions.elementToBeClickable(textAreaLocator));
        String dummyText = "This is a Selenium test post.";
        textArea.sendKeys(dummyText);
        Thread.sleep(1000);

        
        By postButtonLocator = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div[1]/div/div[1]/div[1]/div[2]/form/div/div/button");
        WebElement postButton = wait.until(ExpectedConditions.elementToBeClickable(postButtonLocator));
        postButton.click();
        Thread.sleep(2500);

        
        By postTextLocator = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div[1]/div/div[3]/div[1]/div/div[2]/div/p[1]");
        WebElement postedText = wait.until(ExpectedConditions.visibilityOfElementLocated(postTextLocator));

        Assert.assertEquals(postedText.getText(), dummyText, "❌ The posted text does not match expected content!");
        System.out.println("✅ Post successfully verified on the page: " + postedText.getText());
    }

    @AfterMethod
    public void tearDownTest() {
        tearDown(); 
    }
}
