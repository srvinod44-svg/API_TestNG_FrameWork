package org.example.XML;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class XMLTests {

    @Test
    public void testJsonData(){
        given()
                .baseUri("https://petstore.swagger.io/v2")
                .when()
                .get("/pet/9223372036854775807")
                .then()
                .statusCode(200)
                .extract().response().getBody().prettyPrint().toString();

    }

//
    @Test
    public void testXMLData(){
        given()
                .headers("accept", "application/xml")
                .baseUri("https://petstore.swagger.io/v2")
                .when()
                .get("/pet/9223372036854775807")
                .then()
                .statusCode(200)
                .extract().response().getBody().prettyPrint();
    }
}
