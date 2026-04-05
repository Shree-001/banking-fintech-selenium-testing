package com.banking.tests.api;

import com.banking.api.AuthApi;
import com.banking.api.BookingApi;
import com.banking.api.models.BookingRequest;
import com.banking.api.models.BookingResponse;
import com.banking.base.BaseTest;
import com.banking.config.ConfigReader;
import com.banking.pages.DashboardPage;
import com.banking.pages.LoginPage;
import com.banking.pages.TransferPage;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class EndToEndTest extends BaseTest {
    
    @Test(groups = {"e2e"}, priority = 1)
    @Description("Full E2E: API token → UI Login → Transfer → API Verify")
    public void testFullBankingWorkflow() {
        // Step 1: Generate API token
        String token = stepGenerateApiToken();
        
        // Step 2-4: Open browser, Login to UI, Verify dashboard
        DashboardPage dashboardPage = stepUiLogin();
        
        // Step 5-7: Navigate to Transfer, Perform transfer, Assert success
        stepPerformTransfer(dashboardPage);
        
        // Step 8-9: Create booking via API with transfer amount details
        int bookingId = stepCreateBookingWithTransferDetails();
        
        // Step 10: Clean up - delete booking via API
        stepCleanUpBooking(bookingId, token);
    }

    @Step("Step 1: Generate API token via AuthApi")
    private String stepGenerateApiToken() {
        String token = AuthApi.generateToken(ConfigReader.get("api.username"), ConfigReader.get("api.password"));
        Assert.assertTrue(AuthApi.isTokenValid(token), "Token should be valid: " + token);
        return token;
    }

    @Step("Step 2-4: UI Login and Dashboard Verification")
    private DashboardPage stepUiLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(ConfigReader.get("ui.username"), ConfigReader.get("ui.password"));

        DashboardPage dashboardPage = new DashboardPage(getDriver());
        Assert.assertTrue(dashboardPage.isLoggedIn(), "Dashboard should be fully loaded");
        return dashboardPage;
    }

    @Step("Step 5-7: Perform UI Fund Transfer")
    private void stepPerformTransfer(DashboardPage dashboardPage) {
        dashboardPage.navigateToTransfer();
        TransferPage transferPage = new TransferPage(getDriver());
        transferPage.performTransfer("Checking", "Savings", "1000", "E2E Automated Transfer");
        Assert.assertTrue(transferPage.getSuccessMessage().contains("Complete") || transferPage.isTransferSuccessful(), "Transfer should be successful");
    }

    @Step("Step 8-9: Create API Booking with Transfer Details")
    private int stepCreateBookingWithTransferDetails() {
        BookingRequest.BookingDates dates = new BookingRequest.BookingDates("2026-10-01", "2026-10-15");
        BookingRequest request = new BookingRequest();
        request.setFirstname("E2E_User");
        request.setLastname("TransferBased");
        request.setTotalprice(1000); // Amount from transfer
        request.setDepositpaid(true);
        request.setBookingdates(dates);
        request.setAdditionalneeds("Transfer Completed Room");

        BookingResponse response = BookingApi.createBooking(request);
        Assert.assertNotNull(response, "Booking response should not be null");
        Assert.assertTrue(response.getBookingid() > 0, "Booking ID should be created");
        return response.getBookingid();
    }

    @Step("Step 10: Delete booking via API to clean up")
    private void stepCleanUpBooking(int bookingId, String token) {
        int statusCode = BookingApi.deleteBooking(bookingId, token);
        Assert.assertEquals(statusCode, 201, "Cleanup deletion should succeed with 201");
    }

    @Test(groups = {"smoke", "e2e"})
    public void testApiHealthCheck() {
        // JSONPlaceholder /posts is the correct health check endpoint
        long start = System.currentTimeMillis();
        Response response = given()
            .baseUri("https://jsonplaceholder.typicode.com")
            .when()
            .get("/posts")
            .then()
            .extract().response();

        long responseTime = System.currentTimeMillis() - start;
        Assert.assertEquals(response.getStatusCode(), 200,
            "Health check status should be 200");
        Assert.assertTrue(responseTime < 10000,
            "Response time should be under 10s, was: " + responseTime);
    }
}
