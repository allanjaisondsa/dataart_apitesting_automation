package com.example.tests;

import com.example.utils.TestBase;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class GetUserTest extends TestBase {

    @Test
    public void getUserDetails() {
        given()
        .when()
            .get("/user/john_doe")
        .then()
            .statusCode(200)
            .body("username", equalTo("john_doe"))
            .body("firstName", equalTo("John"));
    }
}
