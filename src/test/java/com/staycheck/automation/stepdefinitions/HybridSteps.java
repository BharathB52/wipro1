package com.staycheck.automation.stepdefinitions;

import com.staycheck.automation.api.BookingApi;
import com.staycheck.automation.context.TestContext;
import com.staycheck.automation.utils.TestDataFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.testng.Assert.*;

/** Steps that cross the UI/API boundary: act in the browser, verify in the backend. */
public class HybridSteps {
    private final TestContext ctx;

    public HybridSteps(TestContext ctx) { this.ctx = ctx; }

    @When("I book a room through the website with random guest details")
    public void bookViaUi() {
        ctx.booking = TestDataFactory.randomBooking(1);
        ctx.home().open().openBookingForm().fillGuestDetails(ctx.booking).submitBooking();
    }

    @Then("the website should confirm the booking")
    public void uiConfirms() { assertTrue(ctx.home().isBookingConfirmed(), "No confirmation shown"); }

    @Then("the booking should be retrievable through the admin API")
    public void backendHasBooking() throws InterruptedException {
        List<Integer> ids = List.of();
        for (int attempt = 0; attempt < 5 && ids.isEmpty(); attempt++) {   // tolerate eventual consistency
            var r = BookingApi.listForRoom(ctx.token, ctx.booking.roomid);
            assertEquals(r.statusCode(), 200);
            ids = r.jsonPath().getList(
                    "bookings.findAll { it.firstname == '" + ctx.booking.firstname + "' }.bookingid", Integer.class);
            if (ids.isEmpty()) Thread.sleep(1000);
        }
        assertFalse(ids.isEmpty(), "UI booking for " + ctx.booking.firstname + " not found via API");
        ctx.createdBookingIds.addAll(ids);
    }
}
