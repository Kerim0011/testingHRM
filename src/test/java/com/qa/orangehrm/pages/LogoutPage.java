package com.qa.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPage {
    private WebDriver driver;

   
    private By userMenu = By.xpath("//*[@id='app']/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/i");
    private By logoutBtn = By.xpath("//*[@id='app']/div[1]/div[1]/header/div[1]/div[3]/ul/li/ul/li[4]/a");

    public LogoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickUserMenu() {
        driver.findElement(userMenu).click();
    }

    public void clickLogout() {
        driver.findElement(logoutBtn).click();
    }
}
