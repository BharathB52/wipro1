package com.staycheck.automation.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Map;

public final class AuthApi {
    private AuthApi() { }

    public static Response login(String username, String password) {
        return RestAssured.given().spec(ApiClient.spec())
                .body(Map.of("username", username, "password", password))
                .post("/api/auth/login");
    }
}
