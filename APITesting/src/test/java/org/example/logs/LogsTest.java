package org.example.logs;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class LogsTest {

    @Test
    public void verifyStatusCodeWithLogs(){

        given()
                .baseUri("https://api.zippopotam.us/")
                .log().all()
                .when()
                .get("/us/90210")
                .then()
                .log().all()
                .assertThat().statusCode(200);

    }

//    verify with specific logs
    @Test
    public void verifyStatusCodeWithSpecificLogs(){

        given()
                .baseUri("https://api.zippopotam.us/")
                .log().method().and()
                .log().uri().and()
                .log().headers()
                .when()
                .get("/us/90210")
                .then()
                .log().status().and()
                .log().body().and()
                .log().headers()
                .assertThat().statusCode(200);

    }
}
