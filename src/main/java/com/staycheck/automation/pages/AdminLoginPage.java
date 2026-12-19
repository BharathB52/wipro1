package com.staycheck.automation.pages;

import com.staycheck.automation.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminLoginPage extends BasePage {
    // CSS selector lists: first match wins, so one locator survives small front-end changes
    private static final By USERNAME = By.cssSelector("#username, input[name='username'], [data-testid='username']");
    private static final By PASSWORD = By.cssSelector("#password, input[name='password'], input[type='password']");
    private static final By LOGIN_BTN = By.cssSelector("#doLogin, button[type='submit'], [data-testid='submit']");
    private static final By LOGOUT = By.xpath(
            "//*[self::a or self::button][contains(translate(normalize-space(.),'LOGUT','logut'),'logout')]");
    private static final By ERROR = By.cssSelector(".alert, .alert-danger, [role='alert']");

    public AdminLoginPage(WebDriver driver) { super(driver); }

    /** Newer builds of the site use /admin, older ones /#/admin -> try both. */
    public AdminLoginPage open() {
        String base = ConfigReader.get("ui.base.url");
        driver.get(base + "/admin");
        if (!appears(USERNAME, 8)) {
            driver.get(base + "/#/admin");
        }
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
