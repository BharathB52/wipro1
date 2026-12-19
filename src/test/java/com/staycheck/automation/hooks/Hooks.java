package com.staycheck.automation.hooks;

import com.staycheck.automation.api.AuthApi;
import com.staycheck.automation.api.BookingApi;
import com.staycheck.automation.config.ConfigReader;
import com.staycheck.automation.context.TestContext;
import com.staycheck.automation.driver.DriverFactory;
import com.staycheck.automation.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
    private final TestContext ctx;

    public Hooks(TestContext ctx) { this.ctx = ctx; }

    @Before(value = "@ui or @hybrid", order = 1)
    public void startBrowser() { DriverFactory.initWeb(); }

    @Before(value = "@mobile", order = 1)
    public void startMobile() { DriverFactory.initMobile(); }

    /** Failure handling: attach screenshot to Extent/Cucumber reports and save it to target/screenshots. */
    @After(order = 20)
    public void captureOnFailure(Scenario scenario) {
        if (scenario.isFailed() && DriverFactory.getDriver() != null) {
            byte[] png = ScreenshotUtil.capture(DriverFactory.getDriver());
            scenario.attach(png, "image/png", "Failure - " + scenario.getName());
            ScreenshotUtil.save(png, scenario.getName());
        }
    }

    /** Test-data hygiene: remove every booking the scenario created (API-level cleanup). */
    @After(value = "@cleanup", order = 10)
    public void cleanupBookings() {
        if (ctx.createdBookingIds.isEmpty()) return;
        if (ctx.token == null) {
            ctx.token = AuthApi.login(ConfigReader.get("admin.username"), ConfigReader.get("admin.password"))
                    .getCookie("token");
        }
        for (int id : ctx.createdBookingIds) {
            try { BookingApi.delete(ctx.token, id); } catch (Exception ignored) { /* already removed */ }
        }
    }

    @After(order = 0)
    public void stopDriver() { DriverFactory.quit(); }
}
