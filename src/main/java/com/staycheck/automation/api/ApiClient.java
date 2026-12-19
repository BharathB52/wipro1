package com.staycheck.automation.api;

import com.staycheck.automation.config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public final class ApiClient {
    static {
        // Dump request/response only when an assertion fails -> readable CI logs
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    private ApiClient() { }

    public static RequestSpecification spec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigReader.get("api.base.url"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();
    }
}
