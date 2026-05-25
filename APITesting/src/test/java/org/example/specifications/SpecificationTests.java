package org.example.specifications;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.*;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

public class SpecificationTests {

//    private RequestSpecification requestSpecification = new RequestSpecBuilder()
//            .setBaseUri("https://api.zippopotam.us/")
//            .setContentType("application/json")
//            .build();
//
//    private ResponseSpecification responseSpecification = new ResponseSpecBuilder()
//            .expectStatusCode(200)
//            .expectContentType("application/json")
//            .expectResponseTime(lessThan(2000l))
//            .build();
//
//    private ResponseSpecification responseSpecificationError = new ResponseSpecBuilder()
//            .expectStatusCode(404)
//            .expectContentType("application/json")
//            .expectResponseTime(lessThan(2000l))
//            .build();

    @BeforeClass
    private void setUp(){
        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setBaseUri("https://api.zippopotam.us/")
                .setContentType("application/json")
                .build();

        RestAssured.responseSpecification =  new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType("application/json")
                .expectResponseTime(lessThan(2000l))
                .build();
    }
    @Test
    public void verifyStatusCode(){
                get("/us/90210");
    }

    //    country is json Object
    @Test
    public void verifyCountryDetails(){

                get("/us/90210")
                .then()
                .body("country", equalTo("United States"))
                .body("'country abbreviation'", equalTo("US"))
                .body("'post code'", equalTo("90210"));
    }

    //    Places is jsonArray
    @Test
    public void verifyPlaces(){

                get("/us/90210")
                .then()
                .body("places[0].state", equalTo("California"))
                .body("places[0].longitude", equalTo("-118.4065"))
                .body("places[0].latitude", equalTo("34.0901"))
                .body("places[0].'state abbreviation'", equalTo("CA"));
    }


    //    content type from response header
    @Test
    public void verifyResponseContentType(){

        get("/us/90210");

    }


    //    negative scenario
//    @Test
//    public void verifyNegative(){
//
//                get("/us/999999")
//                .then()
//                .spec(responseSpecificationError);
//    }

}
