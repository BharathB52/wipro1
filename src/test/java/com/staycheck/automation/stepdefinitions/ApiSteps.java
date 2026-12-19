package com.staycheck.automation.stepdefinitions;

import com.staycheck.automation.api.AuthApi;
import com.staycheck.automation.api.BookingApi;
import com.staycheck.automation.config.ConfigReader;
import com.staycheck.automation.context.TestContext;
import com.staycheck.automation.utils.TestDataFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.testng.Assert.*;

public class ApiSteps {
    private final TestContext ctx;

    public ApiSteps(TestContext ctx) { this.ctx = ctx; }

    @Given("the booking service is reachable")
    public void serviceReachable() {
        assertEquals(BookingApi.rooms().statusCode(), 200, "Booking service is not reachable");
    }

    @Given("I am authenticated as admin via API")
    public void authenticateAsAdmin() {
        ctx.response = AuthApi.login(ConfigReader.get("admin.username"), ConfigReader.get("admin.password"));
        assertEquals(ctx.response.statusCode(), 200);
        ctx.token = ctx.response.getCookie("token");
        assertNotNull(ctx.token, "Admin token missing");
    }

    @When("I log in to the API as {string} with password {string}")
    public void apiLogin(String user, String pass) {
        ctx.response = AuthApi.login(user, pass);
        if (ctx.response.statusCode() == 200) ctx.token = ctx.response.getCookie("token");
    }

    @When("I request the list of rooms")
    public void requestRooms() { ctx.response = BookingApi.rooms(); }

    @When("I create a booking for room {int} with random guest details")
    public void createRandomBooking(int roomId) {
        ctx.booking = TestDataFactory.randomBooking(roomId);
        ctx.response = BookingApi.create(ctx.booking);
        trackIfCreated();
    }

    @When("I create a booking with firstname {string} lastname {string} email {string} phone {string}")
    public void createInvalidBooking(String first, String last, String email, String phone) {
        ctx.response = BookingApi.createRaw(1, first, last, email, phone, "2027-06-10", "2027-06-12");
        trackIfCreated();
    }

    @When("I delete the created booking")
    public void deleteBooking() {
        int id = ctx.createdBookingIds.get(0);
        ctx.response = BookingApi.delete(ctx.token, id);
    }

    @Then("the response status code should be {int}")
    public void statusCode(int expected) { assertEquals(ctx.response.statusCode(), expected); }

    @Then("the login should be rejected as unauthorized")
    public void loginRejected() {
        int code = ctx.response.statusCode();
        assertTrue(code == 401 || code == 403, "Expected 401 or 403 but got " + code);
    }

    @Then("an auth token should be issued")
    public void tokenIssued() {
        assertNotNull(ctx.response.getCookie("token"), "No token cookie in login response");
    }

    @Then("the booking response should match schema {string}")
    public void matchesSchema(String path) {
        ctx.response.then().assertThat().body(matchesJsonSchemaInClasspath(path));
    }

    @Then("the created booking should echo the guest details")
    public void echoesDetails() {
        assertEquals(ctx.response.jsonPath().getString("booking.firstname"), ctx.booking.firstname);
        assertEquals(ctx.response.jsonPath().getString("booking.lastname"), ctx.booking.lastname);
        assertEquals(ctx.response.jsonPath().getInt("booking.roomid"), ctx.booking.roomid);
    }

    @Then("the admin booking list for room {int} should contain the guest")
    public void adminListContainsGuest(int roomId) {
        List<Integer> ids = findBookingIds(roomId, ctx.booking.firstname);
        assertFalse(ids.isEmpty(), "Guest " + ctx.booking.firstname + " not found in admin list");
    }

    @Then("the booking should be removed")
    public void bookingRemoved() {
        assertTrue(List.of(200, 202, 204).contains(ctx.response.statusCode()),
                "Unexpected delete status " + ctx.response.statusCode());
        List<Integer> ids = findBookingIds(ctx.booking.roomid, ctx.booking.firstname);
        assertTrue(ids.isEmpty(), "Booking still present after delete");
    }

    // ----- helpers -----
    private void trackIfCreated() {
        if (ctx.response.statusCode() == 201) ctx.createdBookingIds.add(ctx.response.jsonPath().getInt("bookingid"));
    }

    private List<Integer> findBookingIds(int roomId, String firstname) {
        var r = BookingApi.listForRoom(ctx.token, roomId);
        assertEquals(r.statusCode(), 200);
        return r.jsonPath().getList("bookings.findAll { it.firstname == '" + firstname + "' }.bookingid", Integer.class);
    }
}
