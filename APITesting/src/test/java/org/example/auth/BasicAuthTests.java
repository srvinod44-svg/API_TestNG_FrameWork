package org.example.auth;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class BasicAuthTests {

//    basic-Auth test
    @Test
    public void testBasicAuth(){
        given()
                .auth()
                .basic("postman", "password")
                .baseUri("https://postman-echo.com")
                .when()
                .get("/basic-auth")
                .then()
                .statusCode(200);
    }

    @Test
    public void testNegativeBasicAuth(){
        given()
                .baseUri("https://postman-echo.com")
                .when()
                .get("/basic-auth")
                .then()
                .statusCode(401);
    }
}
