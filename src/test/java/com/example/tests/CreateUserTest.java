package com.example.tests;

import com.example.utils.TestBase;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateUserTest extends TestBase {

    @Test
    public void createUser() {
        String requestBody = "{\n" +
                "  \"id\": 1001,\n" +
                "  \"username\": \"john_doe\",\n" +
                "  \"firstName\": \"John\",\n" +
                "  \"lastName\": \"Doe\",\n" +
                "  \"email\": \"john@example.com\",\n" +
                "  \"password\": \"password123\",\n" +
                "  \"phone\": \"1234567890\",\n" +
                "  \"userStatus\": 1\n" +
                "}";

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/user")
        .then()
            .statusCode(200)
            .body("message", equalTo("1001"));
    }
}
