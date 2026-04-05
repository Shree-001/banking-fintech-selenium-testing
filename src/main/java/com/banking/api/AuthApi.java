package com.banking.api;

import com.banking.api.models.AuthRequest;
import com.banking.api.models.AuthResponse;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class AuthApi {

    public static String generateToken(String username, String password) {
        AuthRequest authRequest = new AuthRequest(username, password);

        Response response = given()
                .spec(ApiBase.getRequestSpec())
                .body(authRequest)
                .when()
                .post("/auth")
                .then()
                .extract().response();

        if (response.getStatusCode() == 200 && response.getBody().asString().contains("token")) {
            return response.as(AuthResponse.class).getToken();
        } else {
            return response.getBody().asString();
        }
    }

    public static boolean isTokenValid(String token) {
        return token != null && !token.isEmpty() && !token.contains("Bad credentials");
    }
}
