package com.example.tests;

import com.example.utils.TestBase;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UpdateUserTest extends TestBase {

    @Test
    public void updateUser() {
        String updatedBody = "{\n" +
                "  \"id\": 1001,\n" +
                "  \"username\": \"john_doe\",\n" +
                "  \"firstName\": \"Johnny\",\n" +
                "  \"lastName\": \"Doe\",\n" +
                "  \"email\": \"johnny@example.com\",\n" +
                "  \"password\": \"newpassword123\",\n" +
                "  \"phone\": \"9876543210\",\n" +
                "  \"userStatus\": 1\n" +
                "}";

        given()
            .contentType(ContentType.JSON)
            .body(updatedBody)
        .when()
            .put("/user/john_doe")
        .then()
            .statusCode(200)
            .body("message", equalTo("1001"));
    }
}
