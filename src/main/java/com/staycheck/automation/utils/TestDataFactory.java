package com.staycheck.automation.utils;

import com.staycheck.automation.models.Booking;

import java.time.LocalDate;
import java.util.Random;

/** Generates unique, valid guest data so parallel/repeated runs never collide. */
public final class TestDataFactory {
    private static final Random RND = new Random();
    private static final String[] FIRST = {"Aarav", "Meera", "Kabir", "Ishita", "Rohan", "Ananya", "Vihaan", "Diya"};
    private static final String[] LAST = {"Iyer", "Menon", "Reddy", "Kapoor", "Nair", "Sharma", "Pillai", "Gupta"};

    private TestDataFactory() { }

    public static Booking randomBooking(int roomId) {
        Booking b = new Booking();
        b.roomid = roomId;
        b.firstname = FIRST[RND.nextInt(FIRST.length)] + letters(4);
        b.lastname = LAST[RND.nextInt(LAST.length)] + letters(3);
        b.depositpaid = true;
        b.email = (b.firstname + "." + b.lastname).toLowerCase() + "@staycheck-qa.test";
        b.phone = "9" + (long) (1_000_000_000L + RND.nextInt(900_000_000));
        LocalDate in = LocalDate.now().plusDays(30 + RND.nextInt(300));
        b.bookingdates = new Booking.BookingDates(in.toString(), in.plusDays(2).toString());
        return b;
    }

    private static String letters(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append((char) ('a' + RND.nextInt(26)));
        return sb.toString();
    }
}
