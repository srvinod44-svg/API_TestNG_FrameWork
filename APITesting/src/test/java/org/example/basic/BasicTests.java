package org.example.basic;

import org.testng.Assert;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.equalTo;

import static io.restassured.RestAssured.given;

public class BasicTests {

    @Test
    public void verifyStatusCode(){

        given()
                .baseUri("https://api.zippopotam.us/")
                .when()
                .get("/us/90210")
                .then()
                .assertThat().statusCode(200);

    }

//    country is json Object
    @Test
    public void verifyCountryDetails(){

        given()
                .baseUri("https://api.zippopotam.us/")
                .when()
                .get("/us/90210")
                .then()
                .assertThat().statusCode(200)
                .body("country", equalTo("United States"))
                .body("'country abbreviation'", equalTo("US"))
                .body("'post code'", equalTo("90210"));
    }

//    Places is jsonArray
    @Test
    public void verifyPlaces(){

        given()
                .baseUri("https://api.zippopotam.us/")
                .when()
                .get("/us/90210")
                .then()
                .assertThat().statusCode(200)
                .body("places[0].state", equalTo("California"))
                .body("places[0].longitude", equalTo("-118.4065"))
                .body("places[0].latitude", equalTo("34.0901"))
                .body("places[0].'state abbreviation'", equalTo("CA"));
    }

    //    negative scenario
    @Test
    public void verifyNegative(){

        given()
                .baseUri("https://api.zippopotam.us/")
                .when()
                .get("/us/999999")
                .then()
                .assertThat().statusCode(404);
    }

//    content type from response header
    @Test
    public void verifyResponseContentType(){

        given()
                .baseUri("https://api.zippopotam.us/")
                .when()
                .get("/us/90210")
                .then()
                .assertThat().statusCode(200)
                .contentType(equalTo("application/json"));
    }

}
