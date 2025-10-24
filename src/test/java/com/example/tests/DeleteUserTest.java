package com.example.tests;

import com.example.utils.TestBase;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DeleteUserTest extends TestBase {

    @Test
    public void deleteUser() {
        given()
        .when()
            .delete("/user/john_doe")
        .then()
            .statusCode(200)
            .body("message", equalTo("john_doe"));
    }
}
