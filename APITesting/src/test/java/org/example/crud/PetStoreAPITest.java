package org.example.crud;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;
import com.fasterxml.jackson.annotation.JsonIgnore;
public class PetStoreAPITest {

    public String id;

    @BeforeClass
    public void setUP(){
        RestAssured.baseURI = "https://petstore.swagger.io/";
        RestAssured.basePath = "/v2";

        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setContentType("/application/json")
                .build();

    }

    @Test
    public void getPetTest(){
        given()
                .baseUri("https://petstore.swagger.io/")
                .basePath("/v2")
                .log().all()
                .when()
                .get("/pet/6789")
                .then()
                .log().all()
                .statusCode(200)
                .body("status", equalTo("available"));
    }


    @Test
    public void postPetTest(){
    String requestBody = "{\n" +
            "    \"category\": {\n" +
            "        \"name\": \"string\"\n" +
            "    },\n" +
            "    \"name\": \"doggie-ABC\",\n" +
            "    \"photoUrls\": [\n" +
            "        \"string\"\n" +
            "    ],\n" +
            "    \"tags\": [\n" +
            "        {\n" +
            "            \"id\": 0,\n" +
            "            \"name\": \"string\"\n" +
            "        }\n" +
            "    ],\n" +
            "    \"status\": \"available\"\n" +
            "}";
       Response response =  given()
               .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/pet");

        id = response.path("id").toString();
        System.out.println("response :" +response.getBody().prettyPrint());
        System.out.println("new pet is created with id :" +id);
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void getNewlyPettest(){
                get("/pet/9223372036854774051")
                .then()
                .log().all()
                .statusCode(200)
                .body("status", equalTo("available"))
                        .extract().response().getBody().prettyPrint();


    }

    @Test
    public void putPetTest(){
        String requestBody = "{\n    \"id\": 9223372036854775807,\n    \"category\": {\n        \"id\": 0,\n        \"name\": \"string\"\n    },\n    \"name\": \"doggie-ABC\",\n    \"photoUrls\": [\n        \"string\"\n    ],\n    \"tags\": [\n        {\n            \"id\": 0,\n            \"name\": \"string\"\n        }\n    ],\n    \"status\": \"available\"\n}";
        Response response =  given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/pet");

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void getUpdatedPetTest(){
                get("/pet/9223372036854775807")
                .then()
                .log().all()
                .statusCode(200)
                .body("status", equalTo("available"));

    }

    @Test
    public void deleteUpdatedPetTest(String id){
                delete("/pet/9223372036854775807")
                .then()
                .log().all()
                .statusCode(200)
                .body("status", equalTo("available"));

    }

    @Test
    public void testAllMethod(){
        Map<String, Object> requestBody = getPetData();

//        create new pet --- Post call
        String petID = given().contentType("application/json").body(requestBody).when().post("/pet").path("id").toString();
        System.out.println("petID is created: " +petID);

//        verify created new pet ---- Get call
        get("/pet/" +petID).then().statusCode(200)
                .and()
                .body("status", equalTo("string"));
        System.out.println("created pet verified successfully:");

//        update newly created pet
        requestBody.put("status", "available");
        requestBody.put("id", petID);
        given().contentType("application/json").body(requestBody).when().put("/pet").then().statusCode(200);
        System.out.println("created pet updated successfully:");


//                verify created new pet ---- Get call
        get("/pet/" +petID).then().statusCode(200)
                .and()
                .body("status", equalTo("available"));
        System.out.println("updated pet verified successfully:");


//        delete created pet
        delete("/pet/" +petID).then().statusCode(200);
        System.out.println("created pet deleted successfully:");


//        verify deleted pet
        get("/pet/" +petID).then().statusCode(404);
        System.out.println("deleted pet verified successfully:");


    }

    public Map<String,Object> getPetData(){
        Map<String,Object> categoryData = new HashMap<String,Object>();
        categoryData.put("id", 1);
        categoryData.put("name", "dog");
;
        Map<String,Object> petData = new HashMap<String,Object>();
        petData.put("name", "doggie");
        petData.put("status", "pending");
        petData.put("category", categoryData);
        return petData;
    }
}
