package org.example;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class FirstAPITest {

    @Test
    public void testUserAPI(){

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
        .when()
                .get("/users/1")
        .then()
                .statusCode(200)
                .body("username", equalTo("Bret"));


    }

}
