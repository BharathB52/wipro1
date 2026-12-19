package com.staycheck.automation.pages;

import com.staycheck.automation.config.ConfigReader;
import com.staycheck.automation.models.Booking;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private static final By ROOM_CARD = By.cssSelector(".room-card, .hotel-room-info");
    // Matches "Book now" / "Book this room" whether it is a link or a button
    private static final By BOOK_ROOM = By.xpath(
            "(//*[self::a or self::button][contains(translate(normalize-space(.),'BOK','bok'),'book')])[1]");
    private static final By RESERVE_NOW = By.xpath(
            "//button[contains(translate(normalize-space(.),'RESEVNOW','resevnow'),'reserve now')]");
    private static final By FIRSTNAME = By.cssSelector("input[name='firstname'], #firstname");
    private static final By LASTNAME = By.cssSelector("input[name='lastname'], #lastname");
    private static final By EMAIL = By.cssSelector("input[name='email'], #email");
    private static final By PHONE = By.cssSelector("input[name='phone'], #phone");
    private static final By SUBMIT = By.xpath(
            "//button[normalize-space()='Book' or contains(translate(normalize-space(.),'RESEVNOW','resevnow'),'reserve now')]");
    private static final By CONFIRMATION = By.xpath(
            "//*[contains(text(),'Booking Successful') or contains(text(),'Booking Confirmed')]");

    public HomePage(WebDriver driver) { super(driver); }

    public HomePage open() {
        driver.get(ConfigReader.get("ui.base.url"));
        return this;
    }

    public int roomCount() {
        visible(ROOM_CARD);
        return driver.findElements(ROOM_CARD).size();
    }

    /** Clicks "Book now"; if the form is hidden behind a "Reserve Now" button, opens it too. */
    public HomePage openBookingForm() {
        click(BOOK_ROOM);
        if (!appears(FIRSTNAME, 5) && appears(RESERVE_NOW, 3)) {
            click(RESERVE_NOW);
        }
        visible(FIRSTNAME);
        return this;
    }

    public HomePage fillGuestDetails(Booking b) {
        type(FIRSTNAME, b.firstname);
        type(LASTNAME, b.lastname);
        type(EMAIL, b.email);
        type(PHONE, b.phone);
        return this;
    }

    public HomePage submitBooking() {
        click(SUBMIT);
        return this;
    }

    public boolean isBookingConfirmed() { return isDisplayed(CONFIRMATION); }
}
