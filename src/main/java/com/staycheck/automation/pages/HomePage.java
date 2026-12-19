package com.staycheck.automation.pages;

import com.staycheck.automation.config.ConfigReader;
import com.staycheck.automation.models.Booking;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private static final By ROOM_CARD = By.cssSelector(".room-card, .hotel-room-info");
    private static final By BOOK_THIS_ROOM = By.xpath("(//button[contains(.,'Book this room')])[1]");
    private static final By FIRSTNAME = By.name("firstname");
    private static final By LASTNAME = By.name("lastname");
    private static final By EMAIL = By.name("email");
    private static final By PHONE = By.name("phone");
    private static final By SUBMIT = By.xpath("//button[normalize-space()='Book']");
    private static final By CONFIRMATION = By.xpath("//*[contains(text(),'Booking Successful')]");

    public HomePage(WebDriver driver) { super(driver); }

    public HomePage open() {
        driver.get(ConfigReader.get("ui.base.url"));
        return this;
    }

    public int roomCount() {
        visible(ROOM_CARD);
        return driver.findElements(ROOM_CARD).size();
    }

    public HomePage openBookingForm() {
        click(BOOK_THIS_ROOM);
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
