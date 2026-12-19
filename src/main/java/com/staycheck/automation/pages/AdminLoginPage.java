package com.staycheck.automation.pages;

import com.staycheck.automation.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminLoginPage extends BasePage {
    private static final By USERNAME = By.id("username");
    private static final By PASSWORD = By.id("password");
    private static final By LOGIN_BTN = By.id("doLogin");
    private static final By LOGOUT = By.xpath("//a[normalize-space()='Logout'] | //button[normalize-space()='Logout']");
    private static final By ERROR = By.cssSelector(".alert, .alert-danger");

    public AdminLoginPage(WebDriver driver) { super(driver); }

    public AdminLoginPage open() {
        driver.get(ConfigReader.get("ui.base.url") + "/#/admin");
        return this;
    }

    public AdminLoginPage login(String user, String pass) {
        type(USERNAME, user);
        type(PASSWORD, pass);
        click(LOGIN_BTN);
        return this;
    }

    public boolean isDashboardVisible() { return isDisplayed(LOGOUT); }

    public boolean isErrorVisible() { return isDisplayed(ERROR); }
}
