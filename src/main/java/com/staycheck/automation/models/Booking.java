package com.staycheck.automation.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Booking {
    public int roomid;
    public String firstname;
    public String lastname;
    public boolean depositpaid;
    public String email;
    public String phone;
    public BookingDates bookingdates;

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class BookingDates {
        public String checkin;
        public String checkout;
        public BookingDates() { }
        public BookingDates(String checkin, String checkout) { this.checkin = checkin; this.checkout = checkout; }
    }
}
