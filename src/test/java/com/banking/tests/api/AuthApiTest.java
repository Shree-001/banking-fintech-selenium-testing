package com.banking.tests.api;

import com.banking.config.ConfigReader;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class AuthApiTest {

    @Test(groups = {"smoke", "api"})
    @Description("Verify API is reachable")
    public void testApiIsReachable() {
        given()
            .baseUri(ConfigReader.get("api.base.url"))
            .when()
            .get("/posts")
            .then()
            .statusCode(200);
    }

    @Test(groups = {"regression", "api"})
    @Description("Verify response content type is JSON")
    public void testResponseContentType() {
        Response response = given()
            .baseUri(ConfigReader.get("api.base.url"))
            .when()
            .get("/posts")
            .then()
            .extract().response();
            
        Assert.assertTrue(response.getContentType().contains("application/json"), "Content-Type should be JSON");
    }

    @Test(groups = {"regression", "api"})
    @Description("Verify response is not empty")
    public void testResponseNotEmpty() {
        Response response = given()
            .baseUri(ConfigReader.get("api.base.url"))
            .when()
            .get("/posts")
            .then()
            .extract().response();
            
        Assert.assertTrue(response.jsonPath().getList("$").size() > 0, "Response list should be greater than 0");
    }

    @Test(groups = {"regression", "api"})
    @Description("Verify response time is acceptable")
    public void testApiResponseTime() {
        Response response = given()
            .baseUri(ConfigReader.get("api.base.url"))
            .when()
            .get("/posts")
            .then()
            .extract().response();

        long responseTime = response.time();
        Assert.assertTrue(responseTime < 10000, "API response time should be less than 10000ms, took: " + responseTime);
    }
}
