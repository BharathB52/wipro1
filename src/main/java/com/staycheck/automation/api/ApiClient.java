package com.staycheck.automation.api;

import com.staycheck.automation.config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import io.restassured.specification.RequestSpecification;

public final class ApiClient {
    private static final int MAX_ATTEMPTS = 3;

    static {
        // Dump request/response only when an assertion fails -> readable CI logs
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    private ApiClient() { }

    /** Public demo servers hiccup: retry gateway errors (502/503/504) a few times before failing the test. */
    private static final Filter RETRY_ON_GATEWAY_ERRORS = new Filter() {
        @Override
        public Response filter(FilterableRequestSpecification req, FilterableResponseSpecification res, FilterContext ctx) {
            Response response = ctx.next(req, res);
            for (int attempt = 1; attempt < MAX_ATTEMPTS && isGatewayError(response.statusCode()); attempt++) {
                try { Thread.sleep(2000L * attempt); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                response = ctx.next(req, res);
            }
            return response;
        }

        private boolean isGatewayError(int code) { return code == 502 || code == 503 || code == 504; }
    };

    public static RequestSpecification spec() {
        return new RequestSpecBuilder()
                .setBaseUri(ConfigReader.get("api.base.url"))
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addFilter(RETRY_ON_GATEWAY_ERRORS)
                .build();
    }
}
