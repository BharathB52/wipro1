package com.staycheck.automation.api;

import com.staycheck.automation.models.Booking;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.LinkedHashMap;
import java.util.Map;

public final class BookingApi {
    private BookingApi() { }

    public static Response rooms() {
        return RestAssured.given().spec(ApiClient.spec()).get("/api/room/");
    }

    public static Response create(Booking booking) {
        return RestAssured.given().spec(ApiClient.spec()).body(booking).post("/api/booking/");
    }

    /** Used for negative tests where the payload is deliberately invalid. */
    public static Response createRaw(int roomId, String first, String last, String email, String phone,
                                     String checkin, String checkout) {
        Map<String, Object> dates = new LinkedHashMap<>();
        dates.put("checkin", checkin);
        dates.put("checkout", checkout);
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("roomid", roomId);
        body.put("firstname", first);
        body.put("lastname", last);
        body.put("depositpaid", true);
        body.put("email", email);
        body.put("phone", phone);
        body.put("bookingdates", dates);
        return RestAssured.given().spec(ApiClient.spec()).body(body).post("/api/booking/");
    }

    public static Response listForRoom(String token, int roomId) {
        return RestAssured.given().spec(ApiClient.spec()).cookie("token", token)
                .queryParam("roomid", roomId).get("/api/booking/");
    }

    public static Response delete(String token, int bookingId) {
        return RestAssured.given().spec(ApiClient.spec()).cookie("token", token)
                .delete("/api/booking/{id}", bookingId);
    }
}
