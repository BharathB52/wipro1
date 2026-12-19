package com.staycheck.automation.stepdefinitions;

import com.staycheck.automation.context.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.*;

public class UiSteps {
    private final TestContext ctx;

    public UiSteps(TestContext ctx) { this.ctx = ctx; }

    @Given("I open the hotel home page")
    public void openHome() { ctx.home().open(); }

    @Given("I open the admin login page")
    public void openAdmin() { ctx.adminLogin().open(); }

    @When("I log in to the admin panel as {string} with password {string}")
    public void adminLogin(String user, String pass) { ctx.adminLogin().login(user, pass); }

    @Then("the page title should contain {string}")
    public void titleContains(String text) {
        assertTrue(ctx.home().title().contains(text), "Title was: " + ctx.home().title());
    }

    @Then("at least {int} room(s) should be listed")
    public void roomsListed(int min) {
        int count = ctx.home().roomCount();
        assertTrue(count >= min, "Rooms found: " + count);
    }

    @Then("the admin dashboard should be displayed")
    public void dashboardDisplayed() { assertTrue(ctx.adminLogin().isDashboardVisible(), "Dashboard not visible"); }

    @Then("a login error should be displayed")
    public void loginError() { assertTrue(ctx.adminLogin().isErrorVisible(), "Expected login error"); }
}
