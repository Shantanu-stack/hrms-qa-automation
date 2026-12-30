package com.hrms.api;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class EmployeeApiTest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://dummyjson.com";
    }

    @Test(description = "Verify employee details API")
    public void shouldGetEmployeeDetails() {

        given()
            .when()
                .get("/users/1")
            .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("firstName", equalTo("Emily"))
                .body("email", notNullValue());
    }

    @Test(description = "Verify employee creation API")
    public void shouldCreateEmployee() {

        String requestBody =
                "{"
                + "\"firstName\":\"QA\","
                + "\"lastName\":\"Automation\","
                + "\"age\":25"
                + "}";

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
            .when()
                .post("/users/add")
            .then()
                .statusCode(201)
                .body("firstName", equalTo("QA"))
                .body("lastName", equalTo("Automation"))
                .body("id", notNullValue());
    }
}