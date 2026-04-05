package com.banking.api;

import com.banking.api.models.BookingRequest;
import com.banking.api.models.BookingResponse;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.given;

public class BookingApi {

    public static BookingResponse createBooking(BookingRequest request) {
        return given()
                .spec(ApiBase.getRequestSpec())
                .body(request)
                .when()
                .post("/booking")
                .then()
                .spec(ApiBase.getResponseSpec())
                .extract()
                .as(BookingResponse.class);
    }

    public static BookingRequest getBookingById(int id) {
        return given()
                .spec(ApiBase.getRequestSpec())
                .pathParam("id", id)
                .when()
                .get("/booking/{id}")
                .then()
                .spec(ApiBase.getResponseSpec())
                .extract()
                .as(BookingRequest.class);
    }

    public static List<Integer> getAllBookingIds() {
        return given()
                .spec(ApiBase.getRequestSpec())
                .when()
                .get("/booking")
                .then()
                .spec(ApiBase.getResponseSpec())
                .extract()
                .path("bookingid");
    }

    public static BookingRequest updateBooking(int id, BookingRequest request, String token) {
        return given()
                .spec(ApiBase.getRequestSpec())
                .header("Cookie", "token=" + token)
                .pathParam("id", id)
                .body(request)
                .when()
                .put("/booking/{id}")
                .then()
                .spec(ApiBase.getResponseSpec())
                .extract()
                .as(BookingRequest.class);
    }

    public static int deleteBooking(int id, String token) {
        return given()
                .spec(ApiBase.getRequestSpec())
                .header("Cookie", "token=" + token)
                .pathParam("id", id)
                .when()
                .delete("/booking/{id}")
                .then()
                .extract()
                .statusCode();
    }

    public static List<Integer> searchBookingByName(String firstname, String lastname) {
        return given()
                .spec(ApiBase.getRequestSpec())
                .queryParam("firstname", firstname)
                .queryParam("lastname", lastname)
                .when()
                .get("/booking")
                .then()
                .spec(ApiBase.getResponseSpec())
                .extract()
                .path("bookingid");
    }
}
