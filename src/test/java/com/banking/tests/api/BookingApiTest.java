package com.banking.tests.api;

import com.banking.config.ConfigReader;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class BookingApiTest {

    @Test(groups = {"smoke", "api"}, priority = 1)
    @Description("Verify get all posts")
    public void testGetAllPosts() {
        Response response = given()
            .baseUri(ConfigReader.get("api.base.url"))
            .when()
            .get("/posts")
            .then()
            .statusCode(200)
            .extract().response();
            
        Assert.assertEquals(response.jsonPath().getList("$").size(), 100, "Should return 100 posts");
    }

    @Test(groups = {"smoke", "api"}, priority = 2)
    @Description("Verify get post by ID")
    public void testGetPostById() {
        given()
            .baseUri(ConfigReader.get("api.base.url"))
            .pathParam("id", 1)
            .when()
            .get("/posts/{id}")
            .then()
            .statusCode(200)
            .body("id", equalTo(1));
    }

    @Test(groups = {"smoke", "api"}, priority = 3)
    @Description("Verify create post")
    public void testCreatePost() {
        String requestBody = "{ \"title\": \"foo\", \"body\": \"bar\", \"userId\": 1 }";
        
        given()
            .baseUri(ConfigReader.get("api.base.url"))
            .contentType("application/json")
            .body(requestBody)
            .when()
            .post("/posts")
            .then()
            .statusCode(201);
    }

    @Test(groups = {"regression", "api"}, priority = 4)
    @Description("Verify update post")
    public void testUpdatePost() {
        String requestBody = "{ \"id\": 1, \"title\": \"foo_updated\", \"body\": \"bar\", \"userId\": 1 }";
        
        given()
            .baseUri(ConfigReader.get("api.base.url"))
            .contentType("application/json")
            .pathParam("id", 1)
            .body(requestBody)
            .when()
            .put("/posts/{id}")
            .then()
            .statusCode(200);
    }

    @Test(groups = {"regression", "api"}, priority = 5)
    @Description("Verify delete post")
    public void testDeletePost() {
        given()
            .baseUri(ConfigReader.get("api.base.url"))
            .pathParam("id", 1)
            .when()
            .delete("/posts/{id}")
            .then()
            .statusCode(200);
    }

    @Test(groups = {"regression", "api"}, priority = 6)
    @Description("Verify post has required fields")
    public void testPostHasRequiredFields() {
        given()
            .baseUri(ConfigReader.get("api.base.url"))
            .pathParam("id", 1)
            .when()
            .get("/posts/{id}")
            .then()
            .statusCode(200)
            .body("$", hasKey("userId"))
            .body("$", hasKey("id"))
            .body("$", hasKey("title"))
            .body("$", hasKey("body"));
    }

    @Test(groups = {"regression", "api"}, priority = 7)
    @Description("Verify filter posts by userId")
    public void testFilterPostsByUserId() {
        Response response = given()
            .baseUri(ConfigReader.get("api.base.url"))
            .queryParam("userId", 1)
            .when()
            .get("/posts")
            .then()
            .statusCode(200)
            .extract().response();
            
        int size = response.jsonPath().getList("$").size();
        for (int i = 0; i < size; i++) {
            Assert.assertEquals(response.jsonPath().getInt("[" + i + "].userId"), 1, "User ID should be 1");
        }
    }

    @Test(groups = {"regression", "api"}, priority = 8)
    @Description("Verify API response time for create")
    public void testApiResponseTimeForCreate() {
        String requestBody = "{ \"title\": \"foo\", \"body\": \"bar\", \"userId\": 1 }";
        
        Response response = given()
            .baseUri(ConfigReader.get("api.base.url"))
            .contentType("application/json")
            .body(requestBody)
            .when()
            .post("/posts")
            .then()
            .extract().response();

        long time = response.time();
        Assert.assertTrue(time < 10000, "Response time should be less than 10000ms, took: " + time);
    }
}
