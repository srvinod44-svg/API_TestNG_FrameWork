package org.example.auth;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import org.testng.annotations.BeforeClass;

public class FootballAPITests {

    @BeforeClass
    public void setUp(){
        RestAssured.baseURI = "https://www.football-data.org";
        RestAssured.basePath = "/v4";

        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setContentType("application/json")
                .addHeader("X-Auth-Token", "")
                .build();
    }


}
