package org.example.schemaValidation;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class SchemaValidationTests {



    @BeforeClass
    public void setUP(){
        RestAssured.baseURI = "https://petstore.swagger.io/";
        RestAssured.basePath = "/v2";

        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setContentType("/application/json")
                .build();

    }

    @Test
    public void testSchemaValidation(){
        Map<String, Object> requestBody = getPetData();

//        create new pet --- Post call
        String petID = given().contentType("application/json").body(requestBody).when().post("/pet").path("id").toString();
        System.out.println("petID is created: " +petID);

//        verify created new pet ---- Get call
        get("/pet/" +petID).then().statusCode(200)
                .and()
                .body("status", equalTo("available"));
        System.out.println("created pet verified successfully:");
    }


    public Map<String,Object> getPetData(){
        Map<String,Object> categoryData = new HashMap<String,Object>();
        categoryData.put("id", 1);
        categoryData.put("name", "dog");

        Map<String,Object> petData = new HashMap<String,Object>();
        petData.put("name", "doggie");
        petData.put("status", "pending");
        petData.put("category", categoryData);
        return petData;
    }
}
