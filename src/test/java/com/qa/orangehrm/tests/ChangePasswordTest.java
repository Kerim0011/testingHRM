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

public class ChangePasswordTest extends BaseTest {

    private WebDriverWait wait;

    @BeforeMethod
    public void setUpTest() {
        setup(); 
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void changePassword() throws InterruptedException {
        
        LoginPage login = new LoginPage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();
        Thread.sleep(1500); 

       
        By userMenuSpan = By.xpath("//span[@class='oxd-userdropdown-tab']");
        WebElement userMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(userMenuSpan));
        Thread.sleep(1000); 
        userMenu.click();
        Thread.sleep(1000); 

      
        By changePasswordLink = By.xpath("//a[@href='/web/index.php/pim/updatePassword' and @role='menuitem']");
        WebElement changePassword = wait.until(ExpectedConditions.elementToBeClickable(changePasswordLink));
        changePassword.click();
        Thread.sleep(1500); 

        
        By currentPasswordLocator = By.xpath("(//input[@type='password'])[1]");
        WebElement currentPassword = wait.until(ExpectedConditions.visibilityOfElementLocated(currentPasswordLocator));
        currentPassword.sendKeys("admin123");
        Thread.sleep(1000); 

        
        By newPasswordLocator = By.xpath("(//input[@type='password'])[2]");
        WebElement newPassword = driver.findElement(newPasswordLocator);
        newPassword.sendKeys("admin321");
        Thread.sleep(1000); 
        
        By confirmPasswordLocator = By.xpath("(//input[@type='password'])[3]");
        WebElement confirmPassword = driver.findElement(confirmPasswordLocator);
        confirmPassword.sendKeys("admin321");
        Thread.sleep(1000); 

        
        By saveButtonLocator = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div/form/div[3]/button[2]");
        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(saveButtonLocator));
        Thread.sleep(500); 
        saveButton.click();
        Thread.sleep(1500); 

     
        By toastLocator = By.cssSelector("div.oxd-toast-container");
        WebElement toastMessage = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(toastLocator));

        String expectedToast = "Successfully Saved";
        String actualToast = toastMessage.getText().trim();

        Assert.assertTrue(actualToast.contains(expectedToast),
                "Toast message does not match! Actual: " + actualToast);

        System.out.println("✅ Toast confirmed: " + actualToast);
        Thread.sleep(1000); 
    }
    
    @Test
    public void changePasswordInvalidCurrent() throws InterruptedException {
        System.out.println("\n--- Running Change Password Negative Test ---");

        
        LoginPage login = new LoginPage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123"); 
        login.clickLogin();
        Thread.sleep(1500); 

        
        By userMenuSpan = By.xpath("//span[@class='oxd-userdropdown-tab']");
        WebElement userMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(userMenuSpan));
        Thread.sleep(1000); 
        userMenu.click();
        Thread.sleep(1000); 

        
        By changePasswordLink = By.xpath("//a[@href='/web/index.php/pim/updatePassword' and @role='menuitem']");
        WebElement changePassword = wait.until(ExpectedConditions.elementToBeClickable(changePasswordLink));
        changePassword.click();
        Thread.sleep(1500);

        
        By currentPasswordLocator = By.xpath("(//input[@type='password'])[1]");
        WebElement currentPassword = wait.until(ExpectedConditions.visibilityOfElementLocated(currentPasswordLocator));
        currentPassword.sendKeys("admin000"); 
        Thread.sleep(1000);

        
        By newPasswordLocator = By.xpath("(//input[@type='password'])[2]");
        WebElement newPassword = driver.findElement(newPasswordLocator);
        newPassword.sendKeys("admin123");
        Thread.sleep(1000);

        
        By confirmPasswordLocator = By.xpath("(//input[@type='password'])[3]");
        WebElement confirmPassword = driver.findElement(confirmPasswordLocator);
        confirmPassword.sendKeys("admin123");
        Thread.sleep(1000);

        
        By saveButtonLocator = By.xpath("//*[@id='app']/div[1]/div[2]/div[2]/div/div/form/div[3]/button[2]");
        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(saveButtonLocator));
        Thread.sleep(500);
        saveButton.click();
        Thread.sleep(1500); 

        
        By toastLocator = By.cssSelector("div.oxd-toast-container");
        WebElement toastMessage = new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(toastLocator));

        String expectedToast = "Current Password is Incorrect";
        String actualToast = toastMessage.getText().trim();

        Assert.assertTrue(actualToast.contains(expectedToast),
                "Error toast message does not match! Actual: " + actualToast);

        System.out.println("❌ Error Toast confirmed: " + actualToast);
        Thread.sleep(1000); 
    }
    
    @Test
    public void changePasswordMismatchInlineValidation() throws InterruptedException {
        System.out.println("\n--- Running Change Password Inline Mismatch Test ---");

        
        LoginPage login = new LoginPage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();
        Thread.sleep(1500); 

        
        By userMenuSpan = By.xpath("//span[@class='oxd-userdropdown-tab']");
        WebElement userMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(userMenuSpan));
        Thread.sleep(1000);
        userMenu.click();
        Thread.sleep(1000);

        
        By changePasswordLink = By.xpath("//a[@href='/web/index.php/pim/updatePassword' and @role='menuitem']");
        WebElement changePassword = wait.until(ExpectedConditions.elementToBeClickable(changePasswordLink));
        changePassword.click();
        Thread.sleep(1500);

        
        By currentPasswordLocator = By.xpath("(//input[@type='password'])[1]");
        WebElement currentPassword = wait.until(ExpectedConditions.visibilityOfElementLocated(currentPasswordLocator));
        currentPassword.sendKeys("admin123");
        Thread.sleep(500);

        
        By newPasswordLocator = By.xpath("(//input[@type='password'])[2]");
        WebElement newPassword = driver.findElement(newPasswordLocator);
        newPassword.sendKeys("admin999");
        Thread.sleep(500);

        
        By confirmPasswordLocator = By.xpath("(//input[@type='password'])[3]");
        WebElement confirmPassword = driver.findElement(confirmPasswordLocator);
        confirmPassword.sendKeys("admin888"); 
        Thread.sleep(500);

       
        By inlineErrorLocator = By.cssSelector("span.oxd-input-field-error-message");

        WebElement inlineError = wait.until(ExpectedConditions.visibilityOfElementLocated(inlineErrorLocator));

        String expectedText = "Passwords do not match";
        String actualText = inlineError.getText().trim();

        Assert.assertEquals(actualText, expectedText, "Inline validation text does not match!");
        System.out.println("❌ Inline validation confirmed: " + actualText);

        Thread.sleep(1000); 
    }


    @AfterMethod
    public void tearDownTest() {
        tearDown(); 
    }
}
