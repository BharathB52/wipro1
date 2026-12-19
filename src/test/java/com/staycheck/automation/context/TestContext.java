package com.staycheck.automation.context;

import com.staycheck.automation.driver.DriverFactory;
import com.staycheck.automation.models.Booking;
import com.staycheck.automation.pages.AdminLoginPage;
import com.staycheck.automation.pages.HomePage;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.List;

/** Scenario-scoped state shared between step classes (injected by PicoContainer). */
public class TestContext {
    public Response response;
    public String token;
    public Booking booking;
    public final List<Integer> createdBookingIds = new ArrayList<>();

    // Page objects are created lazily because the driver starts in a @Before hook.
    public HomePage home() { return new HomePage(DriverFactory.getDriver()); }

    public AdminLoginPage adminLogin() { return new AdminLoginPage(DriverFactory.getDriver()); }
}
