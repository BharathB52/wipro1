package com.staycheck.automation.driver;

import com.staycheck.automation.config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

/** Thread-safe driver holder for desktop browsers (Selenium) and Android Chrome (Appium). */
public final class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() { }

    public static void initWeb() {
        String browser = ConfigReader.get("browser").toLowerCase();
        boolean headless = ConfigReader.getBoolean("headless");
        WebDriver driver;
        switch (browser) {
            case "firefox" -> {
                FirefoxOptions o = new FirefoxOptions();
                if (headless) o.addArguments("-headless");
                driver = new FirefoxDriver(o);
            }
            case "edge" -> {
                EdgeOptions o = new EdgeOptions();
                if (headless) o.addArguments("--headless=new");
                driver = new EdgeDriver(o);
            }
            default -> {
                ChromeOptions o = new ChromeOptions();
                o.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--window-size=1920,1080");
                if (headless) o.addArguments("--headless=new");
                driver = new ChromeDriver(o);
            }
        }
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigReader.getInt("page.load.timeout")));
        DRIVER.set(driver);
    }

    /** Appium: drives Chrome on an Android emulator/device against the same site (mobile-web testing). */
    public static void initMobile() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName(ConfigReader.get("mobile.device.name"));
        options.setCapability("browserName", "Chrome");
        options.setCapability("appium:chromedriverAutodownload", true);
        try {
            DRIVER.set(new AndroidDriver(URI.create(ConfigReader.get("appium.server.url")).toURL(), options));
        } catch (MalformedURLException e) {
            throw new IllegalStateException("Invalid appium.server.url", e);
        }
    }

    public static WebDriver getDriver() { return DRIVER.get(); }

    public static void quit() {
        WebDriver d = DRIVER.get();
        if (d != null) {
            try { d.quit(); } finally { DRIVER.remove(); }
        }
    }
}
