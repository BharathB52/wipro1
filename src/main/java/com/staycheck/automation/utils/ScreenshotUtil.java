package com.staycheck.automation.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public final class ScreenshotUtil {
    private ScreenshotUtil() { }

    public static byte[] capture(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    public static void save(byte[] bytes, String scenarioName) {
        try {
            Path dir = Paths.get("target", "screenshots");
            Files.createDirectories(dir);
            Files.write(dir.resolve(scenarioName.replaceAll("[^a-zA-Z0-9]", "_") + ".png"), bytes);
        } catch (Exception ignored) { /* never fail a test because a screenshot could not be saved */ }
    }
}
