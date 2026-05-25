package org.example.auth;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GitHubAPITests {

     RequestSpecification requestSpecification = new RequestSpecBuilder()
             .setBaseUri("https://api.github.com")
             .setContentType("application/json")
             .build();

     @Test
    public void testCase1(){
         given()
                 .spec(requestSpecification)
                 .when()
                 .get("/users/rakesh-vardan/repos")
                 .then()
                 .statusCode(200);
     }

    @Test
    public void testCompleteFlow(){

//         create new repo

//        verify created repo

//        delete repo


    }
}
