package org.example.DataDriven;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.zip.ZipEntry;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

public class DataDrivenTest {

    private RequestSpecification requestSpecification = new RequestSpecBuilder()
            .setBaseUri("https://api.zippopotam.us/")
            .setContentType("application/json")
            .build();

    private ResponseSpecification responseSpecification = new ResponseSpecBuilder()
            .expectStatusCode(200)
            .expectContentType("application/json")
            .expectResponseTime(lessThan(2000l))
            .build();

    @Test(dataProvider = "ZipCodeDetails")
    public void verifyState(String countryCode, String zipCode, String country){
        given()
                .spec(requestSpecification)
                .pathParams("countryCode", countryCode)
                .pathParams("zipCode", zipCode)
        .when()
                .get("/{countryCode}/{zipCode}")
        .then()
                .spec(responseSpecification)
                .body("places[0].state", equalTo(country));
    }

    @DataProvider(name = "ZipCodeDetails")
    public Object[] ZipCodeDetails(){
        return new Object[][] {
                {"us", "90210", "California"},
                {"us", "12345", "New York"},
                {"us", "24848", "West Virginia"},
                {"IN", "500049", "Andhra Pradesh"},
        };
    }

    @Test
    public void verifyState1(){
        given()
                .spec(requestSpecification)
                .when()
                .get("/us/90210")
                .then()
                .statusCode(200)
                .body("places[0].state", equalTo("California"));
    }

    @Test
    public void verifyState2(){
        given()
                .spec(requestSpecification)
                .when()
                .get("/us/12345")
                .then()
                .statusCode(200)
                .body("places[0].state", equalTo("New York"));
    }

    @Test
    public void verifyState3(){
        given()
                .spec(requestSpecification)
                .when()
                .get("/us/24848")
                .then()
                .statusCode(200)
                .body("places[0].state", equalTo("West Virginia"));
    }

    @Test
    public void verifyState4(){
        given()
                .spec(requestSpecification)
                .when()
                .get("/IN/500049")
                .then()
                .statusCode(200)
                .body("places[0].state", equalTo("Andhra Pradesh"));
    }

}
