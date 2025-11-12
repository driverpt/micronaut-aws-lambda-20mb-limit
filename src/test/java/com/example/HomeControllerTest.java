package com.example;

import io.micronaut.http.HttpStatus;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

@MicronautTest
class HomeControllerTest {
    private static final int TWENTY_MB = 20 * 1024 * 1024;


    @Test
    void testHandler(final RequestSpecification spec) {
        ExtractableResponse<Response> response = given(spec)
                .when()
                .get("/")
                .then()
                .statusCode(HttpStatus.OK.getCode())
                .extract();

        String responseBody = response.body().asString();

        assertThat(responseBody.getBytes(StandardCharsets.UTF_8)).hasSizeGreaterThan(TWENTY_MB);
    }
}
